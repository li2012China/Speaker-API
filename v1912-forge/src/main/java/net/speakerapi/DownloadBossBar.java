package net.speakerapi;

import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicLong;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBossEventPacket;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.world.BossEvent;

/**
 * 仅客户端可见的模型下载进度条（Bossbar）。
 *
 * <p>客户端没有「自己加一条 Bossbar」的公开 API —— Bossbar 的内容本来由服务端下发的
 * {@code ClientboundBossEventPacket} 驱动。这里复用同一条链路：自己构造 ADD /
 * UPDATE / REMOVE 包并交给客户端连接处理，效果和收到服务端包完全一致，但全程不出本机，
 * 因此只有自己能看见，其它玩家看不到。</p>
 *
 * <p>下载跑在 {@code TtsEngine} 的工作线程上，所以所有触碰 HUD 的操作都通过
 * {@link Minecraft#execute(Runnable)} 排回客户端主线程。</p>
 */
final class DownloadBossBar {

    /** 终态（完成/失败）停留多久再移除，避免一闪而过。 */
    private static final long HIDE_DELAY_MS = 2500L;

    private static final Object LOCK = new Object();
    private static ServerBossEvent bar;
    private static Timer hideTimer;
    /** 每次展示都递增，用来作废此前排队的延时移除。 */
    private static final AtomicLong GENERATION = new AtomicLong();

    private DownloadBossBar() {
    }

    static void show(String modelId, String phase, float progress) {
        Minecraft mc = Minecraft.getInstance();
        if (mc == null) {
            return;
        }
        mc.execute(() -> apply(mc, modelId, phase, progress));
    }

    /** 移除进度条；先停留 {@link #HIDE_DELAY_MS} 展示终态。 */
    static void hide() {
        Minecraft mc = Minecraft.getInstance();
        if (mc == null) {
            return;
        }
        long gen = GENERATION.get();
        Runnable remove = () -> mc.execute(() -> removeNow(mc, gen));
        synchronized (LOCK) {
            if (hideTimer == null) {
                hideTimer = new Timer("speakerapi-bossbar", true);
            }
            hideTimer.schedule(new TimerTask() {
                @Override
                public void run() {
                    remove.run();
                }
            }, HIDE_DELAY_MS);
        }
    }

    private static void apply(Minecraft mc, String modelId, String phase, float progress) {
        ClientPacketListener conn = mc.getConnection();
        if (conn == null) {
            return; // 主菜单 / 尚未进世界: 没有 HUD 可挂, 静默跳过
        }
        GENERATION.incrementAndGet();
        Component name = Component.literal("[SpeakerAPI] " + modelId + " — " + phase);
        synchronized (LOCK) {
            if (bar == null) {
                bar = new ServerBossEvent(name,
                        BossEvent.BossBarColor.BLUE, BossEvent.BossBarOverlay.PROGRESS);
                ClientboundBossEventPacket.createAddPacket(bar).handle(conn);
            } else {
                bar.setName(name);
                ClientboundBossEventPacket.createUpdateNamePacket(bar).handle(conn);
            }
            // 总大小未知时(<0)给一个中间值, 靠文字里的 MB 数体现进展。
            bar.setProgress(progress < 0f ? 0.5f : progress);
            ClientboundBossEventPacket.createUpdateProgressPacket(bar).handle(conn);
        }
    }

    private static void removeNow(Minecraft mc, long gen) {
        if (gen != GENERATION.get()) {
            return; // 期间又开始了新的展示, 别把新的删掉
        }
        ClientPacketListener conn = mc.getConnection();
        synchronized (LOCK) {
            if (bar == null) {
                return;
            }
            if (conn != null) {
                ClientboundBossEventPacket.createRemovePacket(bar.getId()).handle(conn);
            }
            bar = null;
        }
    }
}

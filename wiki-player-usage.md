# Player Usage

Speaker API reads in-game text aloud — chat, system messages, popups, and text sent by other mods — using a local, offline voice model. This page covers everything a player needs: the first-time model download, trying the voice out, adjusting how it sounds, and managing models.

## What gets read aloud
By default the mod speaks text from these sources:
- **Chat** — messages typed in chat. Lines starting with `/` (commands) are ignored.
- **System** — system messages such as join/leave, death messages, and other server notices.
- **Achievement** — advancement and achievement popups.
- **Status** — status and toast notifications.

Other mods can register their own sources through the API and have their text spoken too. Speech is generated locally on your computer; nothing is uploaded.

## First run: download the voice model
The voice model is not bundled in the jar (it would make the download enormous). It is fetched once, the first time the mod needs to speak.

1. Launch the game with the mod installed and join any world or server.
2. Run `/speakerapi test Hello, this is a test`.
3. The game prints `模型缺失, 已开始后台下载 (~334MB, 仅首次)` and downloads the model (about 334 MB, once). Progress is shown in the game log.
4. When it finishes, run the command again — the text is now spoken aloud.

The model is stored under your game's `config/speakerapi/` folder and is reused on every later launch, so you only download it once.

Tip: run `/speakerapi status` at any time to check whether the engine is ready and which model is loaded.

## Trying it out
- `/speakerapi test <text>` — speak the given text. If the model isn't loaded yet, this also starts the download.
- `/speakerapi stop` — stop everything currently speaking.

## Choosing a voice
List the built-in voices with `/speakerapi voices`. Each voice has an id such as `zh_female_natural` or `zh_male_natural`. Voices are Chinese-first and can read mixed Chinese/English text.

## Making speech come from a place (positional audio)
Speech can be tied to a position in the world, so it sounds like it comes from that direction and gets quieter with distance:

```
/speakerapi sayat <x> <y> <z> <text>
```

For example, `/speakerapi sayat 100 64 200 Welcome to the village` plays the line as if it were coming from the block at those coordinates. If the listener position isn't available, playback falls back to centered (still audible).

## Routing speech to a sound category
You can bind output to a Minecraft sound slider so you can mix it with the rest of your audio:

```
/speakerapi category <name>
```

Valid names: `master`, `music`, `records`, `weather`, `block`, `hostile`, `neutral`, `player`, `ambient`, `voice`.

## Replacing the system narrator (optional)
Speaker API can take over the system text-to-speech (Windows Narrator / SAPI), so other mods and the game itself speak through this mod instead:

```
/speakerapi systemtts on
/speakerapi systemtts off
```

## Managing models
- `/speakerapi status` — engine and model status (default model, loaded state, voices, active speech).
- `/speakerapi model <id>` — switch to a model and load it (downloads it first if missing).
- `/speakerapi download <id>` — download a model without switching to it.

The default, currently built-in model id is `kokoro-multilang`.

## Command reference
| Command | What it does |
| --- | --- |
| `/speakerapi` | Show usage. |
| `/speakerapi test <text>` | Speak the text (starts the model download if needed). |
| `/speakerapi stop` | Stop all speech. |
| `/speakerapi voices` | List available voices. |
| `/speakerapi status` | Show engine and model status in chat. |
| `/speakerapi sayat <x> <y> <z> <text>` | Speak as if from a world position. |
| `/speakerapi category <name>` | Bind output to a sound category. |
| `/speakerapi systemtts <on\|off>` | Replace the system narrator. |
| `/speakerapi model <id>` | Select and load a model. |
| `/speakerapi download <id>` | Download a model only. |

## Troubleshooting
- **Nothing is spoken, and chat says the model is loading.** The first download is about 334 MB; wait for it to finish (watch the log) and try again.
- **`未知模型` (unknown model).** The id you typed isn't in the registry; run `/speakerapi status` to see the available ids.
- **Speech is centered instead of positional.** Positional audio needs a valid client listener position — be in a world, with the game not paused.
- **You installed it on a server.** The mod is client-side only; remove it from the server and install it on your client.

## Supported versions
- Minecraft 1.19.2 — Forge (Java 17)
- Minecraft 1.20.1 — Forge (Java 17)
- Minecraft 1.21.1 — NeoForge (Java 21)

---

# 玩家使用说明（中文）

Speaker API 会把游戏里的文字读出来，包括聊天、系统消息、弹窗，以及其它模组发送的文本，语音由本地离线的语音模型合成。本页介绍玩家会用到的内容：首次下载模型、试听、调整发音方式，以及管理模型。

## 会朗读哪些文字
默认朗读以下几类来源：
- **聊天**：在聊天栏输入的内容。以 `/` 开头的指令不会被朗读。
- **系统**：加入/退出、死亡消息、服务器提示等系统消息。
- **成就**：进度与成就弹窗。
- **状态**：状态栏与提示通知。

其它模组也可以通过 API 注册自己的来源，让它们的文本被朗读。语音在本机生成，不会上传到网络。

## 首次使用：下载语音模型
语音模型没有打包在 jar 里（否则安装包会非常大），第一次需要朗读时才会下载一次。

1. 装好模组后启动游戏，进入任意世界或服务器。
2. 输入 `/speakerapi test 你好，这是一句测试`。
3. 游戏会提示「模型缺失, 已开始后台下载 (~334MB, 仅首次)」，开始下载约 334 MB 的模型（仅一次），进度显示在游戏日志里。
4. 下载完成后重新执行该指令，文字就会被读出来。

模型保存在游戏目录的 `config/speakerapi/` 下，之后每次启动都会复用，只需下载一次。

提示：随时输入 `/speakerapi status` 查看引擎是否就绪、当前加载的是哪个模型。

## 试听
- `/speakerapi test <文字>`：朗读指定文字；若模型尚未加载，同时会触发下载。
- `/speakerapi stop`：停止所有正在朗读的内容。

## 选择嗓音
用 `/speakerapi voices` 列出内置嗓音，每个嗓音有 id（如 `zh_female_natural`、`zh_male_natural`）。嗓音以中文朗读为主，也能读中英混排的文字。

## 让声音从某个位置发出（空间音频）
可以把语音绑定到世界里的某个位置，让声音听起来有方向，并随距离衰减：

```
/speakerapi sayat <x> <y> <z> <文字>
```

例如 `/speakerapi sayat 100 64 200 欢迎来到村庄`，听起来像是从坐标 100 64 200 处的方块传来。若听者位置不可用，则退回居中播放（仍能听到）。

## 绑定声音分类
把朗读输出绑定到 Minecraft 的音量滑块，方便和你其它的音频一起调节音量：

```
/speakerapi category <名称>
```

可用名称：`master`、`music`、`records`、`weather`、`block`、`hostile`、`neutral`、`player`、`ambient`、`voice`。

## 替换系统讲述人（可选）
Speaker API 可以接管系统文字转语音（Windows 讲述人 / SAPI），让其它模组与游戏本体都改由本模组发声：

```
/speakerapi systemtts on
/speakerapi systemtts off
```

## 管理模型
- `/speakerapi status`：引擎与模型状态（默认模型、加载情况、可用嗓音、正在朗读的内容）。
- `/speakerapi model <id>`：切换并加载指定模型（缺失会先下载）。
- `/speakerapi download <id>`：只下载指定模型，不切换。

当前内置的默认模型 id 是 `kokoro-multilang`。

## 指令一览
| 指令 | 作用 |
| --- | --- |
| `/speakerapi` | 显示用法。 |
| `/speakerapi test <文字>` | 朗读文字（必要时触发模型下载）。 |
| `/speakerapi stop` | 停止所有朗读。 |
| `/speakerapi voices` | 列出可用嗓音。 |
| `/speakerapi status` | 在聊天栏显示引擎与模型状态。 |
| `/speakerapi sayat <x> <y> <z> <文字>` | 让声音像是从世界中的某位置传来。 |
| `/speakerapi category <名称>` | 绑定到某个声音分类。 |
| `/speakerapi systemtts <on\|off>` | 替换系统讲述人。 |
| `/speakerapi model <id>` | 选择并加载模型。 |
| `/speakerapi download <id>` | 仅下载模型。 |

## 常见问题
- **没有任何声音，聊天栏提示模型正在加载**：首次下载约 334 MB，等待完成（看日志）后重试。
- **提示「未知模型」**：输入的 id 不在列表中，用 `/speakerapi status` 查看可用 id。
- **声音是居中的、没有方位**：空间音频需要有效的客户端听者位置（需进入世界，且游戏未暂停）。
- **装到了服务器上**：本模组只在客户端运行，请从服务器移除，装到客户端。

## 支持版本
- Minecraft 1.19.2 — Forge（Java 17）
- Minecraft 1.20.1 — Forge（Java 17）
- Minecraft 1.21.1 — NeoForge（Java 21）

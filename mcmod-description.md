Speaker API 是一个在本地运行的 Minecraft 文字转语音模组。它会把游戏里的文字读出来，包括聊天内容、系统提示、弹窗，以及其它模组提交过来的文本，声音从扬声器播放。整个朗读过程都在你自己的电脑上完成，不联网，也不会把任何文字发送出去。

模组使用 sherpa-onnx 与 Kokoro 语音模型（二者均为 Apache-2.0 协议）进行离线语音合成，以中文朗读为主，能处理中英文混排的文字，并内置了几种不同的嗓音。

其它模组可以通过 Speaker API 提供的接口注册自己的来源，再提交文本来获得语音反馈。模组还能替换系统讲述人（Windows 讲述人 / SAPI），让游戏本体和其它模组都改由本模组发声。另外，语音可以绑定到实体或方块上，使声音听起来像是从世界中的那个位置传来的。

本模组只在客户端运行，请安装到 Minecraft 客户端（Forge 或 NeoForge），不要装到服务器上。首次使用时会下载语音模型，体积大约 380 MB，也可以先执行指令 /speakerapi download kokoro-multilang 把模型提前下载好。

本模组支持以下版本：Minecraft 1.19.2（Forge）、1.20.1（Forge）和 1.21.1（NeoForge）。其中 Forge 版本需要 Java 17，NeoForge 版本需要 Java 21。

常用指令如下：
/speakerapi test：朗读一句示例文字（必要时会先加载模型）。
/speakerapi status：在聊天栏显示引擎与模型的状态。
/speakerapi model <id>：选择并加载指定模型。
/speakerapi download <id>：仅下载指定模型。
/speakerapi stop：停止当前所有朗读。
/speakerapi voices：列出可用嗓音。

本模组基于 sherpa-onnx 与 Kokoro（均为 Apache-2.0 协议）实现，作者为 li2012China。

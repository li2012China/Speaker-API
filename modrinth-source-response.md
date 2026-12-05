# Response to "Source Code Requested" (paste into the Modrinth report reply box)

> Copy everything below the `---` line into the reply box. It is written in
> English because the Modrinth moderation team works in English.

---

Hello Modrinth moderators,

Thank you for the review. I'm happy to provide full source and origin details.
Speaker API is completely open source, and every native binary it bundles is an
unmodified, official third-party release. Details below.

## 1. This project's own source code (public)

- Repository: https://github.com/li2012China/Speaker-API
- The repository is public and contains the **complete** source for all three
  published variants (Minecraft 1.19.2 Forge, 1.20.1 Forge, 1.21.1 NeoForge),
  including the Gradle build scripts, the `common` API/engine layer, and the
  per-version loaders.
- License: Apache-2.0 (`LICENSE` at the repository root).
- I keep the repository up to date with every file published on Modrinth.

## 2. Transparent, reproducible automated build

- The release jars are built from the above source by a public GitHub Actions
  workflow: `.github/workflows/build.yml`.
- Every push to `main` and every published release triggers a rebuild of all
  three jars, and the resulting artifacts (with their SHA-256 checksums) are
  attached to the workflow run. This lets you verify that the files uploaded to
  Modrinth are produced by the provided source code and match it byte-for-byte.
- Build inputs are pinned: the two sherpa-onnx jars are checked into `libs/` and
  are used verbatim; no other binary is fetched at build time.

## 3. Third-party native binaries (unmodified, known safe source)

All native code comes from the official **sherpa-onnx v1.13.8** release by the
k2-fsa organization (Apache-2.0), published 2026-09-10:

- `sherpa-onnx-jvm.jar`
  Origin: https://github.com/k2-fsa/sherpa-onnx/releases/download/v1.13.8/sherpa-onnx-jvm-1.13.8.jar
  SHA-256: `77b7b047fade4eadada96b568eb92615049aaf1dc317c7244e46c1ea38b9a63b`

- `sherpa-onnx-native-lib-win-x64.jar`
  (contains `onnxruntime.dll` [MIT] and `sherpa-onnx-jni.dll` [Apache-2.0])
  Origin: https://github.com/k2-fsa/sherpa-onnx/releases/download/v1.13.8/sherpa-onnx-native-lib-win-x64-1.13.8.jar
  SHA-256: `33fbdbd5410e9ba9bdda94aa164ec8f7825bb49246420d8ce9bdd88219d97039`

Both jars in `libs/` are byte-for-byte identical to the official release assets
(the SHA-256 hashes above match exactly); they are copied into the mod jar
unchanged at build time. The upstream source repository is
https://github.com/k2-fsa/sherpa-onnx (Apache-2.0), a well-known open-source
project. ONNX Runtime, bundled inside the native jar, is MIT-licensed.

A full per-component license and provenance breakdown is in
`THIRD_PARTY_NOTICES.md` at the repository root:
https://github.com/li2012China/Speaker-API/blob/main/THIRD_PARTY_NOTICES.md

## 4. Voice models (not bundled)

No voice-model weights are included in the jar. They are downloaded at runtime
from the official upstream, so there is no third-party model binary in the
uploaded file to declare.

Please let me know if you need anything else. Happy to grant the moderation team
private access to the repository if that is preferred.

Thank you,
li2012China

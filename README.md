# Zalith Turnip Adreno 710 v4.7 (driver plugin)

Zalith Launcher 2 icin Vulkan surucu (driver) plugin'i.

- Surucu: Mesa Turnip (freedreno) - `Mesa 27.0.0 Vulkan 1.4.368`
- Hedef GPU: Adreno 710 / 720 / 722 (Snapdragon 7s Gen 2 vb.)
- ABI: arm64-v8a, minSdk 26 (surucu minApi 28)
- Surucu yazari: vauzi (`driver-meta.json` icinde orijinal bilgiler korunmustur)

## Nasil taniniyor?
Zalith Launcher 2 surucu plugin'lerini FCL formatiyla tanir (`DriverPluginManager`):
`AndroidManifest.xml` icinde `fclPlugin=true` ve `driver=<gorunen ad>` meta-data'si,
kutuphane `lib/arm64-v8a/libvulkan_freedreno.so` olarak paketlenir ve
`nativeLibraryDir` yolu `DRIVER_PATH` olarak verilir (`extractNativeLibs=true` sart).

## Kurulum
1. Releases / Actions artifact'indan APK'yi indir ve kur.
2. Zalith Launcher 2 -> Ayarlar -> Renderer -> Vulkan Driver listesinden sec.

## Derleme
GitHub Actions otomatik derler (`.github/workflows/android.yml`) veya `./gradlew app:assembleRelease`.

Lisans: sablon GPLv3 (ZalithLauncher/RendererPlugin); Mesa surucusu MIT.

# VPN-Manager – Build Optimization

## Changes in this revision
- ABI split APKs for `arm64-v8a`, `armeabi-v7a`, `x86`, and `x86_64`; no universal APK is generated.
- Release builds enable R8 code shrinking and resource shrinking. Debug builds remain unminified for easier troubleshooting.
- Added conservative keep rules for app models/data, tunnel bridge classes, Gson metadata, and JNI native methods.
- GitHub Actions caches the pinned `libv2ray.aar` (`v26.9.9`) and downloads it only on a cache miss.
- AAR downloads now retry transient failures and validate the archive before Gradle runs.
- Gradle parallel task execution enabled; existing Gradle build cache remains enabled.

## Expected CI outputs
The workflow builds Debug and Release variants. Each variant emits one APK per supported ABI.
For most modern Android phones, choose the `arm64-v8a` APK. Older 32-bit devices use `armeabi-v7a`.

## Important
- `libv2ray.aar` is still required by the V2Ray/Xray integration; it was not removed.
- This optimizes build-time downloads and APK packaging. It does not guarantee faster VPN handshake time; that depends on the VPN server, network, and tunnel startup path.
- Verify all VPN modes (SSH, V2Ray, HTTP Proxy/Payload, reconnect, and bypass) on real devices before distributing a minified Release APK.

# Tun2Socks startup fix

## What the supplied log showed

SSH authentication and the local SOCKS5 listener succeeded, but
`TProxyStartService(config, tunFd)` returned `false`. The previous service code
then marked the VPN as connected even though no Tun2Socks bridge was running.
That state cannot route device traffic.

## Changes

- Build `hev-socks5-tunnel` using its documented Android NDK layout (`jni/` with
the upstream `Android.mk` and `Application.mk`) instead of generating a wrapper
Android.mk and symlink.
- Verify that the four expected ABI libraries were actually produced before
copying them into `app/src/main/jniLibs/` and proceeding to the APK build.
- If the native start call returns `false`, log the native running state and
configuration/TUN descriptor, stop the native service, and fail the VPN startup
instead of displaying a false successful connection.

## Validation status

The workflow YAML and source whitespace were checked locally. An Android APK
build and device-level VPN traffic test were not run in this environment.
After pushing this project, check the GitHub Actions build log for the four
`Verified <abi>` lines, install the generated APK, and test with a known-good SSH
profile. A successful test must show `Tun2Socks started — VPN is active` and pass
an actual connectivity check.

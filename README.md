# NuVotifier for Folia

This unofficial fork of [NuVotifier 2.7.3](https://github.com/NuVotifier/NuVotifier/tree/v2.7.3)
provides a server plugin for Folia and Canvas. The public release contains
the Bukkit entry point, API and protocol implementation. Keep the upstream
build on Velocity or BungeeCord.

## Install

1. Download the JAR from [Releases](https://github.com/minecraftexperienceserv/NuVotifier-Folia/releases).
2. Keep a backup of your current JAR and `plugins/Votifier/`. With the server
   stopped, replace the existing NuVotifier JAR. Keep only one Votifier JAR.
3. Start the server and check for `Enabling Votifier`. When the receiver port
   is enabled, also check for `Votifier enabled on socket`. A negative port
   selects forwarding-only operation.
4. Keep tokens and private keys confidential. Use protocol v2 for new setups.

The plugin name remains `Votifier`. Existing `config.yml`, tokens and RSA
keys are reused. The receiver emits `VotifierEvent`. Rewards require a
compatible listener. Only use `/testvote` in a disposable test environment,
as installed listeners may grant real rewards.

## Folia behaviour

Direct votes, forwarded votes and test votes use the global region scheduler.
The event remains synchronous. Listeners that modify a player or the world
must schedule those actions on the owning entity or region. Background tasks
use Folia's async scheduler. The `/nvreload` command schedules the reload on
the global tick thread. The fork also avoids printing newly generated tokens.

## Build and verification

Use JDK 25, Bash, GNU findutils and coreutils. Supply the library directory
of a previously started test server, including its API, Netty and Gson.
The build uses those libraries for compilation and loads them from the
server at runtime. It packages no server configuration, test fixture or keys.

```sh
bash folia/build.sh /path/to/test-server/libraries
```

The output is `build/NuVotifier-2.7.3-folia.1.jar`. Use the script above for
this fork. The historical Gradle project targets the old universal build.

Tested on Canvas 26.4.1 build 1073 with JDK 25. The [test listener](folia/test)
checks event dispatch on the global tick thread. The isolated test covered
the upgrade from upstream 2.7.3, a v2 vote, a console vote, configuration
reload, a second v2 vote and clean shutdown. Other server versions and
third-party reward listeners require separate verification.

## License

Modified from upstream commit `5466876f41cab2e9dbd6f37a7ac266ea6ba06b29`.
See [LICENSE](LICENSE) for GPL v3 and the original source headers for attribution.

# Isolated smoke test

Use an empty, disposable Folia or Canvas server with only the release JAR
and this test listener. Keep it separate from production data and rewards.
From the repository root, set `TEST_SERVER` to that server's directory.

```bash
set -eu
work=$(mktemp -d)
trap 'rm -rf -- "$work"' EXIT
cp="build/NuVotifier-2.7.3-folia.1.jar:$(find "$TEST_SERVER/libraries" -name '*.jar' | paste -sd:)"
javac -proc:none --release 21 -cp "$cp" -d "$work" folia/test/VoteProbe.java
jar cf "$TEST_SERVER/plugins/VoteProbe.jar" -C "$work" . -C folia/test plugin.yml
```

Use a dedicated test token and a loopback listener. Start the server. Send
a NuVotifier v2 vote for `FoliaProbe` using a local test sender. Run
`testvote FoliaProbe serviceName=ConsoleProbe` in the console, then `nvreload`.
After the socket reopens, send another v2 vote. Expect one `GLOBAL_VOTE_OK`
per vote, including `GLOBAL_VOTE_OK ConsoleProbe`. Stop normally and verify
that the plugin disabled and your configuration and key files are unchanged.

package com.vexsoftware.votifier;

import com.vexsoftware.votifier.platform.scheduler.ScheduledVotifierTask;
import com.vexsoftware.votifier.platform.scheduler.VotifierScheduler;
import org.bukkit.Bukkit;

import java.util.concurrent.TimeUnit;

/** Server-wide vote notifications have no owning world, region or player. */
final class BukkitScheduler implements VotifierScheduler {
    private final NuVotifierBukkit plugin;

    BukkitScheduler(NuVotifierBukkit plugin) {
        this.plugin = plugin;
    }

    @Override
    public ScheduledVotifierTask sync(Runnable runnable) {
        return Bukkit.getGlobalRegionScheduler().run(plugin, task -> runnable.run())::cancel;
    }

    @Override
    public ScheduledVotifierTask onPool(Runnable runnable) {
        return Bukkit.getAsyncScheduler().runNow(plugin, task -> runnable.run())::cancel;
    }

    @Override
    public ScheduledVotifierTask delayedSync(Runnable runnable, int delay, TimeUnit unit) {
        if (delay <= 0) return sync(runnable);
        long ticks = Math.ceilDiv(unit.toNanos(delay), 50_000_000L);
        return Bukkit.getGlobalRegionScheduler().runDelayed(plugin, task -> runnable.run(), ticks)::cancel;
    }

    @Override
    public ScheduledVotifierTask delayedOnPool(Runnable runnable, int delay, TimeUnit unit) {
        if (delay <= 0) return onPool(runnable);
        return Bukkit.getAsyncScheduler().runDelayed(plugin, task -> runnable.run(), delay, unit)::cancel;
    }

    @Override
    public ScheduledVotifierTask repeatOnPool(Runnable runnable, int delay, int repeat, TimeUnit unit) {
        return Bukkit.getAsyncScheduler().runAtFixedRate(plugin, task -> runnable.run(),
                Math.max(0, delay), repeat, unit)::cancel;
    }
}

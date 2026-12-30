package example;

import com.vexsoftware.votifier.model.VotifierEvent;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

/** Test fixture only. Does not grant rewards or access player data. */
public final class VoteProbe extends JavaPlugin implements Listener {
    @Override public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
    }

    @EventHandler public void verify(VotifierEvent event) {
        if (!"FoliaProbe".equals(event.getVote().getUsername())) return;
        if (!Bukkit.isGlobalTickThread() || event.isAsynchronous()) {
            throw new IllegalStateException("Expected a synchronous event on the global tick thread");
        }
        getLogger().info("GLOBAL_VOTE_OK " + event.getVote().getServiceName());
    }
}

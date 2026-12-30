package com.vexsoftware.votifier.model;

import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

/**
 * {@code VotifierEvent} is a custom Bukkit event class that is sent
 * synchronously on the global tick thread. Listeners that modify an entity
 * or a world must schedule that work on the appropriate entity or region.
 *
 * @author frelling
 */
public class VotifierEvent extends Event {
    /**
     * Event listener handler list.
     */
    private static final HandlerList handlers = new HandlerList();

    /**
     * Encapsulated vote record.
     */
    private Vote vote;

    /**
     * Constructs a vote event that encapsulated the given vote record.
     *
     * @param vote vote record
     */
    public VotifierEvent(final Vote vote) {
        this.vote = vote;
    }

    /**
     * Return the encapsulated vote record.
     *
     * @return vote record
     */
    public Vote getVote() {
        return vote;
    }

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }
}

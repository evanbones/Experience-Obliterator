package com.evandev.experience_obliterator;

import net.minecraft.world.entity.player.Player;

public final class ExperienceDropContext {
    private static final ThreadLocal<Player> CURRENT_KILLER = new ThreadLocal<>();

    private ExperienceDropContext() {
    }

    public static Player getCurrentKiller() {
        return CURRENT_KILLER.get();
    }

    public static Player pushKiller(Player killer) {
        Player previous = CURRENT_KILLER.get();
        CURRENT_KILLER.set(killer);
        return previous;
    }

    public static void popKiller(Player previous) {
        if (previous == null) {
            CURRENT_KILLER.remove();
        } else {
            CURRENT_KILLER.set(previous);
        }
    }
}

package com.evandev.experience_obliterator.mixin;

import com.evandev.experience_obliterator.ExperienceDropContext;
import com.evandev.experience_obliterator.config.ModConfig;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
//? if >=26.1 {
/*import net.minecraft.server.level.ServerLevel;
*///?}
//? if >=1.21 {
import net.minecraft.world.entity.Entity;
//?}
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

    //? if >=26.1 {
    /*@Shadow
    public abstract Player getLastHurtByPlayer();
    *///?} else {
    @Shadow
    protected Player lastHurtByPlayer;
    //?}

    //? if >=26.1 {
    /*@WrapMethod(method = "dropExperience")
    private void experience_obliterator$trackExperienceKiller(ServerLevel level, Entity killer, Operation<Void> original) {
        if (!ModConfig.get().immediateExperiencePickup) {
            original.call(level, killer);
            return;
        }

        Player player = this.getLastHurtByPlayer();
        if (player == null && killer instanceof Player killerPlayer) {
            player = killerPlayer;
        }
        if (player == null) {
            original.call(level, killer);
            return;
        }

        Player previous = ExperienceDropContext.pushKiller(player);
        try {
            original.call(level, killer);
        } finally {
            ExperienceDropContext.popKiller(previous);
        }
    }
    *///?} else if >=1.21 {
    @WrapMethod(method = "dropExperience")
    private void experience_obliterator$trackExperienceKiller(Entity killer, Operation<Void> original) {
        if (!ModConfig.get().immediateExperiencePickup) {
            original.call(killer);
            return;
        }

        Player player = this.lastHurtByPlayer;
        if (player == null && killer instanceof Player killerPlayer) {
            player = killerPlayer;
        }
        if (player == null) {
            original.call(killer);
            return;
        }

        Player previous = ExperienceDropContext.pushKiller(player);
        try {
            original.call(killer);
        } finally {
            ExperienceDropContext.popKiller(previous);
        }
    }
    //?} else {
    /*@WrapMethod(method = "dropExperience")
    private void experience_obliterator$trackExperienceKiller(Operation<Void> original) {
        if (!ModConfig.get().immediateExperiencePickup || this.lastHurtByPlayer == null) {
            original.call();
            return;
        }

        Player previous = ExperienceDropContext.pushKiller(this.lastHurtByPlayer);
        try {
            original.call();
        } finally {
            ExperienceDropContext.popKiller(previous);
        }
    }
    *///?}
}

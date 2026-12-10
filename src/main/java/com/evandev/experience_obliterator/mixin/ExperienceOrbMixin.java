package com.evandev.experience_obliterator.mixin;

import com.evandev.experience_obliterator.ExperienceDropContext;
import com.evandev.experience_obliterator.config.ModConfig;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ExperienceOrb.class)
public abstract class ExperienceOrbMixin extends Entity {

    @Shadow
    private Player followingPlayer;

    private ExperienceOrbMixin(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    //? if >=26.1 {
    /*@Shadow
    private void followNearbyPlayer() {
        throw new UnsupportedOperationException();
    }
    *///?} else {
    @Shadow
    protected abstract void scanForEntities();
    //?}

    @Shadow
    public abstract void playerTouch(Player player);

    @Inject(
            //? if >=26.1 {
            /*method = "<init>(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;I)V",
            *///?} else {
            method = "<init>(Lnet/minecraft/world/level/Level;DDDI)V",
            //?}
            at = @At("RETURN")
    )
    private void experience_obliterator$onTickBeforeMovement(CallbackInfo callback) {
        //? if >=26.1 {
        /*if (this.level().isClientSide() || !ModConfig.get().immediateExperiencePickup) {
        *///?} else {
        if (this.level().isClientSide || !ModConfig.get().immediateExperiencePickup) {
        //?}
            return;
        }

        this.xo = this.getX();
        this.yo = this.getY();
        this.zo = this.getZ();

        //? if >=26.1 {
        /*this.followNearbyPlayer();
        *///?} else {
        this.scanForEntities();
        //?}

        if (this.followingPlayer == null) {
            Player killer = ExperienceDropContext.getCurrentKiller();
            if (killer != null && killer.level() == this.level() && killer.isAlive() && !killer.isSpectator()) {
                this.followingPlayer = killer;
            }
        }

        if (this.followingPlayer != null && !(this.followingPlayer.isSpectator() || this.followingPlayer.isDeadOrDying())) {
            this.playerTouch(this.followingPlayer);
            this.followingPlayer.takeXpDelay = 0;
        }
    }
}
package io.github.andriyko69.retroknockback.mixin;

import io.github.andriyko69.retroknockback.RetroKnockbackConfig;
import io.github.andriyko69.retroknockback.util.BetaKnockbackState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityKnockbackMixin implements BetaKnockbackState {
    @Unique
    private int retroknockback$hitTimer;

    @Override
    public int retroknockback$getHitTimer() {
        return this.retroknockback$hitTimer;
    }

    @Override
    public void retroknockback$setHitTimer(int value) {
        this.retroknockback$hitTimer = value;
    }

    @Inject(method = "knockback(DDD)V", at = @At("HEAD"), cancellable = true)
    private void retroknockback$knockback(double strength, double x, double z, CallbackInfo ci) {
        LivingEntity self = (LivingEntity) (Object) this;

        self.hasImpulse = true;

        double resistance = self.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.KNOCKBACK_RESISTANCE);
        double scaledStrength = strength * (1.0D - resistance) * 0.5867D;

        if (scaledStrength <= 0.0D) {
            ci.cancel();
            return;
        }

        Vec3 velocity = self.getDeltaMovement();

        if (RetroKnockbackConfig.betaSimulate() && !retroknockback$skipBetaSimulation(self)) {
            double forwardMul = 0.85D;
            Vec3 push = new Vec3(x, 0.0D, z).normalize().scale(scaledStrength * forwardMul + RetroKnockbackConfig.forward());

            double newX = velocity.x / 2.0D - push.x;
            double newY = velocity.y;
            double newZ = velocity.z / 2.0D - push.z;

            if ((self.onGround() || self.isInWater()) && !self.onClimbable()) {
                newY = Math.min(0.2D, velocity.y / 2.0D + scaledStrength) + RetroKnockbackConfig.upward();
            }

            Vec3 newVelocity = new Vec3(newX, newY, newZ);
            self.setDeltaMovement(newVelocity);
            self.hurtMarked = true;
            self.move(MoverType.SELF, newVelocity); // instant application
            this.retroknockback$hitTimer = 3;

            ci.cancel();
            return;
        }

        double forwardMul = 0.99D;
        double upwardMul = 1.4D;
        Vec3 push = new Vec3(x, 0.0D, z).normalize().scale(scaledStrength * forwardMul);

        double newX = velocity.x / 2.0D - push.x;
        double newY = self.onGround()
                ? Math.min(0.4D, velocity.y / 2.0D + scaledStrength * upwardMul)
                : velocity.y;
        double newZ = velocity.z / 2.0D - push.z;

        Vec3 newVelocity = new Vec3(newX, newY, newZ);
        self.setDeltaMovement(newVelocity);
        self.move(MoverType.SELF, newVelocity);

        ci.cancel();
    }

    @Inject(method = "tick()V", at = @At("HEAD"))
    private void retroknockback$tick(CallbackInfo ci) {
        if (this.retroknockback$hitTimer <= 0) {
            return;
        }

        LivingEntity self = (LivingEntity) (Object) this;
        Vec3 velocity = self.getDeltaMovement();
        Vec3 newVelocity;

        if (this.retroknockback$hitTimer == 1) {
            newVelocity = new Vec3(velocity.x, velocity.y / 100.0D, velocity.z);
        } else {
            double y = Math.sin(velocity.y * RetroKnockbackConfig.sinMultiplier());
            newVelocity = new Vec3(velocity.x, y, velocity.z);
        }

        self.setDeltaMovement(newVelocity);
        self.move(MoverType.SELF, newVelocity); // use updated value
        this.retroknockback$hitTimer--;
    }

    @Unique
    private static boolean retroknockback$skipBetaSimulation(LivingEntity entity) {
        return entity instanceof Player || entity instanceof Slime || entity instanceof WaterAnimal;
    }
}
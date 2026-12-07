package dev.playeresp.mixin;

import dev.playeresp.PlayerEsp;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
abstract class MinecraftMixin {
    @Inject(method = "shouldEntityAppearGlowing(Lnet/minecraft/world/entity/Entity;)Z", at = @At("HEAD"), cancellable = true)
    private void playeresp$showPlayerOutline(Entity entity, CallbackInfoReturnable<Boolean> result) {
        Minecraft client = (Minecraft) (Object) this;
        if (PlayerEsp.isEnabled() && entity instanceof Player && entity != client.player) {
            result.setReturnValue(true);
        }
    }
}

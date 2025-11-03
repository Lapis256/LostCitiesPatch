package dev.lapis256.lost_cities_patch.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import mcjty.lostcities.setup.ForgeEventHandlers;
import net.minecraft.server.level.ServerLevel;
import net.minecraftforge.event.level.LevelEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(value = ForgeEventHandlers.class, remap = false)
public class MixinForgeEventHandlers {
    @Inject(method = "onCreateSpawnPoint", at = @At(value = "INVOKE", target = "Lmcjty/lostcities/worldgen/LostCityFeature;getDimensionInfo(Lnet/minecraft/world/level/WorldGenLevel;)Lmcjty/lostcities/worldgen/IDimensionInfo;"), cancellable = true)
    private void onCreateSpawnPoint(LevelEvent.CreateSpawnPosition event, CallbackInfo ci, @Local ServerLevel level) {
        if (level.isFlat()) {
            ci.cancel();
        }
    }
}

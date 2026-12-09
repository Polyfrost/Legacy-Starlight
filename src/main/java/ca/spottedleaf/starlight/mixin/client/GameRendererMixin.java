package ca.spottedleaf.starlight.mixin.client;

import ca.spottedleaf.starlight.common.world.ExtendedWorld;
import net.minecraft.client.Minecraft;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {

    @Shadow
    private Minecraft minecraft;

    @Inject(method = "renderWorld", at = @At("HEAD"))
    private void propagateLightBeforeRebuilds(final float tickDelta, final long nanoTime, final CallbackInfo ci) {
        if (this.minecraft.world != null) {
            ((ExtendedWorld)this.minecraft.world).getLightEngine().propagateClientChanges();
        }
    }
}

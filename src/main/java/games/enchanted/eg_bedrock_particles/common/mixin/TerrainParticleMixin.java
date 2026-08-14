package games.enchanted.eg_bedrock_particles.common.mixin;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.TerrainParticle;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TerrainParticle.class)
abstract class TerrainParticleMixin extends SingleQuadParticle {
    protected TerrainParticleMixin(ClientLevel level, double x, double y, double z, TextureAtlasSprite sprite) {
        super(level, x, y, z, sprite);
    }

    @ModifyConstant(
        method = "<init>(Lnet/minecraft/client/multiplayer/ClientLevel;DDDDDDLnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;)V",
        constant = @Constant(floatValue = 0.6f),
        expect = 3
    )
    private float eg_bedrock_particles$modifyDefaultTint(float constant) {
        return 0.95f;
    }

    @Inject(
        at = @At("TAIL"),
        method = "<init>(Lnet/minecraft/client/multiplayer/ClientLevel;DDDDDDLnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;)V"
    )
    private void eg_bedrock_particles$modifySize(ClientLevel level, double x, double y, double z, double xa, double ya, double za, BlockState blockState, BlockPos pos, CallbackInfo ci) {
        this.quadSize = this.random.nextFloat() * 0.04f + 0.04f;
        this.gravity -= 0.2f;
        this.xd *= 0.8;
        this.yd *= 0.8;
        this.zd *= 0.8;
    }
}

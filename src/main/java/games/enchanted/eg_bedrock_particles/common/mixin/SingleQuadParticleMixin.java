package games.enchanted.eg_bedrock_particles.common.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import games.enchanted.eg_bedrock_particles.common.BedrockFacingCameraModes;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SingleQuadParticle.class)
public abstract class SingleQuadParticleMixin extends Particle {
    protected SingleQuadParticleMixin(ClientLevel level, double x, double y, double z) {
        super(level, x, y, z);
    }

    @WrapOperation(
        method = "extract",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/particle/SingleQuadParticle$FacingCameraMode;setRotation(Lorg/joml/Quaternionf;Lnet/minecraft/client/Camera;F)V")
    )
    private void eg_bedrock_particles$pointParticlesTowardCamera(SingleQuadParticle.FacingCameraMode instance, Quaternionf target, Camera camera, float partialTickTime, Operation<Void> original) {
        double x = Mth.lerp(partialTickTime, this.xo, this.x);
        double y = Mth.lerp(partialTickTime, this.yo, this.y);
        double z = Mth.lerp(partialTickTime, this.zo, this.z);
        Vec3 lerpedPos = new Vec3(x, y, z);
        if(instance == SingleQuadParticle.FacingCameraMode.LOOKAT_XYZ) {
            BedrockFacingCameraModes.pointTowardCamera(target, camera, lerpedPos);
            return;
        } else if(instance == SingleQuadParticle.FacingCameraMode.LOOKAT_Y) {
            BedrockFacingCameraModes.pointTowardCameraOnlyX(target, camera, lerpedPos);
            return;
        }
        original.call(instance, target, camera, partialTickTime);
    }
}

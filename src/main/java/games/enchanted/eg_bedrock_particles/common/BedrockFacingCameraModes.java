package games.enchanted.eg_bedrock_particles.common;

import net.minecraft.client.Camera;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector2f;
import org.joml.Vector3f;

public class BedrockFacingCameraModes {
    public static void pointTowardCamera(Quaternionf quaternion, Camera camera, Vec3 particlePos) {
        Vector2f angles = getAnglesBetweenPoints(particlePos.toVector3f(), camera.position().toVector3f());
        setQuaternion(
            quaternion,
            angles.x,
            angles.y
        );
    }

    public static void pointTowardCameraOnlyX(Quaternionf quaternion, Camera camera, Vec3 particlePos) {
        Vector2f angles = getAnglesBetweenPoints(particlePos.toVector3f(), camera.position().toVector3f());
        setQuaternion(
            quaternion,
            0f,
            angles.y
        );
    }

    private static void setQuaternion(Quaternionf quaternion, float pitch, float yaw) {
        quaternion.set(eulerAnglesToQuaternion(
            pitch,
            yaw,
            0f
        ));
    }

    /**
     * Gets angles between two points
     *
     * @param a first point
     * @param b second point
     * @return the altitude and azimuth angle in radians
     */
    public static Vector2f getAnglesBetweenPoints(Vector3f a, Vector3f b) {
        float x = a.x() - b.x();
        float y = a.y() - b.y();
        float z = a.z() - b.z();
        float altitude = (float) Math.atan2(y, Math.sqrt(x*x + z*z));
        float azimuth = (float) Math.atan2(-x, -z);
        return new Vector2f(altitude, azimuth);
    }

    /**
     * Converts euler angles to a quaternion
     *
     * @param roll  the roll in radians
     * @param pitch the pitch in radians
     * @param yaw   the yaw in radians
     */
    public static Quaternionf eulerAnglesToQuaternion(float roll, float pitch, float yaw) {
        float cr = (float) Math.cos(roll * 0.5);
        float sr = (float) Math.sin(roll * 0.5);
        float cp = (float) Math.cos(pitch * 0.5);
        float sp = (float) Math.sin(pitch * 0.5);
        float cy = (float) Math.cos(yaw * 0.5);
        float sy = (float) Math.sin(yaw * 0.5);

        Quaternionf q = new Quaternionf();
        q.w = cr * cp * cy + sr * sp * sy;
        q.x = sr * cp * cy - cr * sp * sy;
        q.y = cr * sp * cy + sr * cp * sy;
        q.z = cr * cp * sy - sr * sp * cy;

        return q;
    }
}

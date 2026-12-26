package dz.chaoscraft;

import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.MathHelper;

/** Hand-built cuboid geometry; each boss gets a distinct silhouette. */
public class ChaosBossModel extends EntityModel<ChaosBossEntity> {
    private final ModelPart root, body, head, leftArm, rightArm, leftLeg, rightLeg, detail;

    public ChaosBossModel(ModelPart root) {
        this.root = root;
        body = root.getChild("body");
        head = body.getChild("head");
        leftArm = body.getChild("left_arm");
        rightArm = body.getChild("right_arm");
        leftLeg = body.getChild("left_leg");
        rightLeg = body.getChild("right_leg");
        detail = body.getChild("detail");
    }

    public static TexturedModelData createLayer(int kind) {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create().uv(0, 18).cuboid(-6, -10, -3, 12, 14, 6),
                ModelTransform.pivot(0, 12, 0));
        if (kind == 0) {
            body.addChild("head", ModelPartBuilder.create().uv(0, 0)
                    .cuboid(-4, -8, -4, 8, 8, 8)
                    .uv(32, 0).cuboid(-6, -13, -1, 3, 6, 3)
                    .uv(32, 0).cuboid(3, -13, -1, 3, 6, 3), ModelTransform.pivot(0, -10, 0));
            body.addChild("detail", ModelPartBuilder.create().uv(36, 18)
                    .cuboid(-1, -7, -4, 2, 9, 2), ModelTransform.NONE);
        } else if (kind == 1) {
            body.addChild("head", ModelPartBuilder.create().uv(0, 0)
                    .cuboid(-5, -8, -4, 10, 8, 8)
                    .uv(36, 0).cuboid(-7, -5, -2, 3, 5, 3)
                    .uv(36, 0).cuboid(4, -5, -2, 3, 5, 3), ModelTransform.pivot(0, -10, 0));
            body.addChild("detail", ModelPartBuilder.create().uv(36, 18)
                    .cuboid(-9, -9, -2, 3, 10, 4)
                    .cuboid(6, -9, -2, 3, 10, 4)
                    .cuboid(-4, -13, -1, 8, 4, 2), ModelTransform.NONE);
        } else {
            body.addChild("head", ModelPartBuilder.create().uv(0, 0)
                    .cuboid(-6, -8, -5, 12, 9, 9)
                    .uv(42, 0).cuboid(-8, -12, -2, 4, 6, 4)
                    .uv(42, 0).cuboid(4, -12, -2, 4, 6, 4), ModelTransform.pivot(0, -10, 0));
            body.addChild("detail", ModelPartBuilder.create().uv(36, 18)
                    .cuboid(-3, -5, 3, 6, 5, 8), ModelTransform.NONE);
        }
        body.addChild("left_arm", ModelPartBuilder.create().uv(0, 40)
                .cuboid(-2, -1, -2, 4, 12, 4), ModelTransform.pivot(7, -8, 0));
        body.addChild("right_arm", ModelPartBuilder.create().uv(16, 40)
                .cuboid(-2, -1, -2, 4, 12, 4), ModelTransform.pivot(-7, -8, 0));
        body.addChild("left_leg", ModelPartBuilder.create().uv(32, 40)
                .cuboid(-2, 0, -2, 4, 10, 4), ModelTransform.pivot(3, 4, 0));
        body.addChild("right_leg", ModelPartBuilder.create().uv(48, 40)
                .cuboid(-2, 0, -2, 4, 10, 4), ModelTransform.pivot(-3, 4, 0));
        return TexturedModelData.of(data, 64, 64);
    }

    @Override
    public void setAngles(ChaosBossEntity entity, float limbAngle, float limbDistance,
                          float animationProgress, float headYaw, float headPitch) {
        head.yaw = headYaw * 0.017453292F;
        head.pitch = headPitch * 0.017453292F;
        leftLeg.pitch = MathHelper.cos(limbAngle * 0.65F) * 1.0F * limbDistance;
        rightLeg.pitch = MathHelper.cos(limbAngle * 0.65F + MathHelper.PI) * limbDistance;
        leftArm.pitch = MathHelper.cos(limbAngle * 0.65F + MathHelper.PI) * 0.65F * limbDistance;
        rightArm.pitch = MathHelper.cos(limbAngle * 0.65F) * 0.65F * limbDistance;
        detail.yaw = MathHelper.sin(animationProgress * 0.06F) * 0.08F;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay,
                       int color) {
        root.render(matrices, vertices, light, overlay, color);
    }
}

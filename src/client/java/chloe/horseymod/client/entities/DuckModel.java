package chloe.horseymod.client.entities;

import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class DuckModel extends EntityModel<DuckRenderState> {
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart skull;
    private final ModelPart r_foot;
    private final ModelPart l_foot;
    private final ModelPart l_wing;
    private final ModelPart r_wing;
    private final KeyframeAnimation idleAnim;
    private final KeyframeAnimation walkingAnim;
    private final KeyframeAnimation swimmingAnim;
    private final KeyframeAnimation flappingAnim;

    public DuckModel(final ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.head = this.body.getChild("head");
        this.skull = this.head.getChild("skull");
        this.r_foot = this.body.getChild("r_foot");
        this.l_foot = this.body.getChild("l_foot");
        this.l_wing = this.body.getChild("l_wing");
        this.r_wing = this.body.getChild("r_wing");

        this.idleAnim = DuckAnimation.IDLE.bake(root);
        this.walkingAnim = DuckAnimation.WALK.bake(root);
        this.swimmingAnim = DuckAnimation.SWIM.bake(root);
        this.flappingAnim = DuckAnimation.FLAP.bake(root);
    }

    @Override
    public void setupAnim(DuckRenderState state) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.applyHeadRotation(state.yRot, state.xRot);
        this.walkingAnim.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, 2.5f, 5f);
        this.idleAnim.apply(state.idleAnimationState, state.ageInTicks, 1f);
    }

    private void applyHeadRotation(float headYaw, float headPitch) {
        headYaw = Mth.clamp(headYaw, -30f, 30f);
        headPitch = Mth.clamp(headPitch, -25f, 45);

        this.skull.yRot = headYaw * ((float)Math.PI / 180f);
        this.skull.xRot = headPitch *  ((float)Math.PI / 180f);
    }
}

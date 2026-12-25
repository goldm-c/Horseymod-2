package chloe.horseymod.client.entities;

import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class BabyDuckModel extends DuckModel {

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

    public BabyDuckModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.head = this.body.getChild("head");
        this.skull = this.head.getChild("skull");
        this.r_foot = this.body.getChild("r_foot");
        this.l_foot = this.body.getChild("l_foot");
        this.l_wing = this.body.getChild("l_wing");
        this.r_wing = this.body.getChild("r_wing");
        this.idleAnim = BabyDuckAnimation.IDLE.bake(root);
        this.walkingAnim = BabyDuckAnimation.WALK.bake(root);
        this.swimmingAnim = BabyDuckAnimation.SWIM.bake(root);
        this.flappingAnim = BabyDuckAnimation.FLAP.bake(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(2, 2).addBox(-3.0F, -1.0F, -1.0F, 5.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 20.0F, -1.0F));

        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(14, 24).addBox(-1.0F, 3.0F, 3.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, -3.0F, -3.0F));

        PartDefinition skull = head.addOrReplaceChild("skull", CubeListBuilder.create().texOffs(0, 24).addBox(-1.5F, -2.0F, -2.5F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(11, 15).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, 1.0F, 2.5F));

        PartDefinition r_foot = body.addOrReplaceChild("r_foot", CubeListBuilder.create().texOffs(26, 6).addBox(0.0F, 0.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 1.9F, 3.0F));

        PartDefinition cube_r1 = r_foot.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(26, 0).addBox(-1.0F, -2.0F, 1.0F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, -1.0F, 1.5708F, 0.0F, 0.0F));

        PartDefinition l_foot = body.addOrReplaceChild("l_foot", CubeListBuilder.create().texOffs(26, 8).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 1.9F, 3.0F));

        PartDefinition cube_r2 = l_foot.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(26, 3).addBox(-1.0F, -3.0F, -2.0F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));

        PartDefinition l_wing = body.addOrReplaceChild("l_wing", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition r_wing = body.addOrReplaceChild("r_wing", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }
}

package chloe.horseymod.client.entities;

import chloe.horseymod.Horseymod2;
import chloe.horseymod.entities.DuckEntity;
import net.minecraft.client.model.AdultAndBabyModelPair;
import net.minecraft.client.model.animal.armadillo.AdultArmadilloModel;
import net.minecraft.client.model.animal.armadillo.BabyArmadilloModel;
import net.minecraft.client.model.animal.chicken.AdultChickenModel;
import net.minecraft.client.model.animal.chicken.BabyChickenModel;
import net.minecraft.client.model.animal.chicken.ChickenModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.animal.chicken.ChickenVariant;

import java.util.Map;

public class DuckRenderer extends AgeableMobRenderer<DuckEntity, DuckRenderState, DuckModel> {

    public DuckRenderer(final EntityRendererProvider.Context context) {
        super(context, new AdultDuckModel(context.bakeLayer(ModModelLayerLocations.DUCK)), new BabyDuckModel(context.bakeLayer(ModModelLayerLocations.DUCK_BABY)), 0.35F);
    }

    @Override
    public Identifier getTextureLocation(DuckRenderState state) {
        return state.isBaby ? Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "textures/entity/duck/duck_baby.png") : Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "textures/entity/duck/duck.png");
    }

    @Override
    public DuckRenderState createRenderState() {
        return new DuckRenderState();
    }

    @Override
    public void extractRenderState(DuckEntity entity, DuckRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);

        state.idleAnimationState.copyFrom(entity.idleAnimState);
    }
}

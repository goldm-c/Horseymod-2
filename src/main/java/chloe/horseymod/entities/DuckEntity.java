package chloe.horseymod.entities;

import chloe.horseymod.ModSounds;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

public class DuckEntity extends Animal {
    public final AnimationState idleAnimState = new AnimationState();

    public DuckEntity(EntityType<? extends Animal> type, Level level) {
        super(type, level);
    }

    private void setupAnimStates() {

    }
    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) { this.setupAnimStates(); } //This method is called on the client only.
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 4)
                .add(Attributes.MOVEMENT_SPEED, 0.4)
                .add(Attributes.TEMPT_RANGE, 7)
                .add(Attributes.FOLLOW_RANGE, 12);
    }

    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this)); // Float in water. Change
        this.goalSelector.addGoal(1, new PanicGoal(this, 1.0));
        this.goalSelector.addGoal(1, new BreedGoal(this, 0.6));
        this.goalSelector.addGoal(3, new TemptGoal(this, 0.6, i -> i.is(ItemTags.CHICKEN_FOOD), false));
        this.goalSelector.addGoal(4, new FollowParentGoal(this, 0.6));
        //this.goalSelector.addGoal(4, new RandomSwimmingGoal(this, 1f, 1));
        this.goalSelector.addGoal(5, new TryFindWaterGoal(this));
        this.goalSelector.addGoal(6, new RandomStrollGoal(this, 0.5));
        //this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6f)); It's freaky
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
    }

    @Override
    public boolean isFood(ItemStack itemStack) {
        return itemStack.is(ItemTags.CHICKEN_FOOD);
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel level, AgeableMob partner) {
        DuckEntity duckling = ModEntities.DUCK.create(level, EntitySpawnReason.BREEDING);
        return duckling;
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        return ModSounds.DUCK_AMBIENT;
    }
    @Override
    protected @Nullable SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.DUCK_HURT;
    }
    @Override
    protected @Nullable SoundEvent getDeathSound() {
        return ModSounds.DUCK_DEATH;
    }
}

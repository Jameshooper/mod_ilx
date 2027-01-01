package net.mcreator.modilx.entity;

import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;

import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.modilx.procedures.SakuentitiiittiPlayerCollidesWithThisEntityProcedure;
import net.mcreator.modilx.init.ModIlxModItems;
import net.mcreator.modilx.init.ModIlxModEntities;
import net.mcreator.modilx.init.ModIlxModBlocks;

public class SakuentitiiittiEntity extends Animal {
	public SakuentitiiittiEntity(EntityType<SakuentitiiittiEntity> type, Level world) {
		super(type, world);
		xpReward = 0;
		setNoAi(false);
		setCustomName(Component.literal("saku"));
		setCustomNameVisible(true);
	}

	@Override
	protected void registerGoals() {
		super.registerGoals();
		this.goalSelector.addGoal(1, new TemptGoal(this, 4, (Ingredient.of(Items.COOKED_MUTTON)), false));
		this.goalSelector.addGoal(2, new TemptGoal(this, 4, (Ingredient.of(Items.MUTTON)), false));
		this.goalSelector.addGoal(3, new TemptGoal(this, 4, (Ingredient.of(Items.PORKCHOP)), false));
		this.goalSelector.addGoal(4, new TemptGoal(this, 4, (Ingredient.of(Items.COOKED_PORKCHOP)), false));
		this.goalSelector.addGoal(5, new TemptGoal(this, 4, (Ingredient.of(Items.BEEF)), false));
		this.goalSelector.addGoal(6, new TemptGoal(this, 4, (Ingredient.of(Items.COOKED_BEEF)), false));
		this.goalSelector.addGoal(7, new TemptGoal(this, 4, (Ingredient.of(Items.CHICKEN)), false));
		this.goalSelector.addGoal(8, new TemptGoal(this, 4, (Ingredient.of(Items.COOKED_CHICKEN)), false));
		this.goalSelector.addGoal(9, new LookAtPlayerGoal(this, Player.class, (float) 10));
		this.goalSelector.addGoal(10, new RemoveBlockGoal(ModIlxModBlocks.POOPBLOCK.get(), this, 1, (int) 3));
		this.goalSelector.addGoal(11, new RandomStrollGoal(this, 1));
		this.goalSelector.addGoal(12, new FloatGoal(this));
		this.goalSelector.addGoal(13, new RandomLookAroundGoal(this));
	}

	protected void dropCustomDeathLoot(ServerLevel serverLevel, DamageSource source, boolean recentlyHitIn) {
		super.dropCustomDeathLoot(serverLevel, source, recentlyHitIn);
		this.spawnAtLocation(serverLevel, new ItemStack(ModIlxModItems.SAKUNAAMA.get()));
	}

	@Override
	public SoundEvent getAmbientSound() {
		return BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:sakusound"));
	}

	@Override
	public SoundEvent getHurtSound(DamageSource ds) {
		return BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:sakuuusattuuu"));
	}

	@Override
	public SoundEvent getDeathSound() {
		return BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("entity.generic.death"));
	}

	@Override
	public boolean hurtServer(ServerLevel level, DamageSource damagesource, float amount) {
		if (damagesource.is(DamageTypes.IN_FIRE))
			return false;
		if (damagesource.getDirectEntity() instanceof AbstractArrow)
			return false;
		if (damagesource.is(DamageTypes.FALL))
			return false;
		if (damagesource.is(DamageTypes.DROWN))
			return false;
		if (damagesource.is(DamageTypes.TRIDENT))
			return false;
		if (damagesource.is(DamageTypes.DRAGON_BREATH))
			return false;
		return super.hurtServer(level, damagesource, amount);
	}

	@Override
	public void playerTouch(Player sourceentity) {
		super.playerTouch(sourceentity);
		SakuentitiiittiPlayerCollidesWithThisEntityProcedure.execute(this.level(), this.getX(), this.getY(), this.getZ());
	}

	@Override
	public AgeableMob getBreedOffspring(ServerLevel serverWorld, AgeableMob ageable) {
		return ModIlxModEntities.SAKUENTITIIITTI.get().create(serverWorld, EntitySpawnReason.BREEDING);
	}

	@Override
	public boolean isFood(ItemStack stack) {
		return Ingredient.of(Items.COOKED_MUTTON, Items.MUTTON, Items.COOKED_BEEF, Items.COOKED_BEEF, Items.PORKCHOP, Items.COOKED_BEEF).test(stack);
	}

	public static void init(RegisterSpawnPlacementsEvent event) {
		event.register(ModIlxModEntities.SAKUENTITIIITTI.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
				(entityType, world, reason, pos, random) -> world.getBlockState(pos.below()).is(BlockTags.ANIMALS_SPAWNABLE_ON) && (EntitySpawnReason.ignoresLightRequirements(reason) || world.getRawBrightness(pos, 0) > 8),
				RegisterSpawnPlacementsEvent.Operation.REPLACE);
	}

	public static AttributeSupplier.Builder createAttributes() {
		AttributeSupplier.Builder builder = Mob.createMobAttributes();
		builder = builder.add(Attributes.MOVEMENT_SPEED, 0.3);
		builder = builder.add(Attributes.MAX_HEALTH, 15);
		builder = builder.add(Attributes.ARMOR, 0);
		builder = builder.add(Attributes.ATTACK_DAMAGE, 3);
		builder = builder.add(Attributes.FOLLOW_RANGE, 16);
		builder = builder.add(Attributes.STEP_HEIGHT, 0.6);
		builder = builder.add(Attributes.TEMPT_RANGE, 10);
		return builder;
	}
}
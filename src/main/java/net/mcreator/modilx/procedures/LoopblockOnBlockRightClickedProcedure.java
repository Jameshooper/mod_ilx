package net.mcreator.modilx.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.init.ModIlxModItems;
import net.mcreator.modilx.init.ModIlxModBlocks;

import java.util.Comparator;

public class LoopblockOnBlockRightClickedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (((findEntityInWorldRange(world, ItemEntity.class, x, y, z, 10)) instanceof ItemEntity _itemEnt ? _itemEnt.getItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.PETTILIETTI.get()
				&& (world.getBlockState(BlockPos.containing(x, y + 1, z))).getBlock() == ModIlxModBlocks.WARPSPEED.get() && entity instanceof LivingEntity _livEnt5 && _livEnt5.hasEffect(ModIlxModMobEffects.UNOREVERSEPOTION)) {
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:toom_loud")), SoundSource.NEUTRAL, 1, 1);
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:toom_loud")), SoundSource.NEUTRAL, 1, 1, false);
				}
			}
			world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.UNOREVERSEBLOCK.get().defaultBlockState(), 3);
			world.setBlock(BlockPos.containing(x, y + 1, z), Blocks.AIR.defaultBlockState(), 3);
			if (world instanceof ServerLevel _level) {
				LightningBolt entityToSpawn = EntityTypes.LIGHTNING_BOLT.create(_level, EntitySpawnReason.TRIGGERED);
				entityToSpawn.snapTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
				entityToSpawn.setVisualOnly(true);
				_level.addFreshEntity(entityToSpawn);
			}
			if (!(findEntityInWorldRange(world, ItemEntity.class, x, y, z, 10)).level().isClientSide())
				(findEntityInWorldRange(world, ItemEntity.class, x, y, z, 10)).discard();
		}
		if ((world.getBlockState(BlockPos.containing(x, y + 3, z))).getBlock() == Blocks.SLIME_BLOCK && (world.getBlockState(BlockPos.containing(x, y + 2, z))).getBlock() == ModIlxModBlocks.WOWOWOW.get()
				&& (world.getBlockState(BlockPos.containing(x, y + 1, z))).getBlock() == ModIlxModBlocks.WOWOWOW.get()) {
			world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.GRYPRIUMBOCK.get().defaultBlockState(), 3);
			world.setBlock(BlockPos.containing(x, y + 1, z), Blocks.AIR.defaultBlockState(), 3);
			world.setBlock(BlockPos.containing(x, y + 2, z), Blocks.AIR.defaultBlockState(), 3);
			world.setBlock(BlockPos.containing(x, y + 3, z), Blocks.AIR.defaultBlockState(), 3);
			if (world instanceof ServerLevel _level) {
				LightningBolt entityToSpawn = EntityTypes.LIGHTNING_BOLT.create(_level, EntitySpawnReason.TRIGGERED);
				entityToSpawn.snapTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
				entityToSpawn.setVisualOnly(true);
				_level.addFreshEntity(entityToSpawn);
			}
		}
		if ((world.getBlockState(BlockPos.containing(x, y + 1, z))).getBlock() == Blocks.SLIME_BLOCK
				&& ((findEntityInWorldRange(world, ItemEntity.class, x, y, z, 10)) instanceof ItemEntity _itemEnt ? _itemEnt.getItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.RAHA_50000.get()) {
			if (world instanceof ServerLevel _level) {
				LightningBolt entityToSpawn = EntityTypes.LIGHTNING_BOLT.create(_level, EntitySpawnReason.TRIGGERED);
				entityToSpawn.snapTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
				entityToSpawn.setVisualOnly(true);
				_level.addFreshEntity(entityToSpawn);
			}
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:cave2_but_loud")), SoundSource.NEUTRAL, 1, 1);
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:cave2_but_loud")), SoundSource.NEUTRAL, 1, 1, false);
				}
			}
			world.setBlock(BlockPos.containing(x, y + 1, z), Blocks.AIR.defaultBlockState(), 3);
			world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
			if (!(findEntityInWorldRange(world, ItemEntity.class, x, y, z, 10)).level().isClientSide())
				(findEntityInWorldRange(world, ItemEntity.class, x, y, z, 10)).discard();
			if (world instanceof ServerLevel _level) {
				ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack(ModIlxModBlocks.BLOCKYBLOCK.get()));
				entityToSpawn.setPickUpDelay(40);
				_level.addFreshEntity(entityToSpawn);
			}
			if (world instanceof ServerLevel _level) {
				ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack(ModIlxModBlocks.BLOCKYBLOCK.get()));
				entityToSpawn.setPickUpDelay(40);
				_level.addFreshEntity(entityToSpawn);
			}
			if (world instanceof ServerLevel _level) {
				ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack(ModIlxModBlocks.BLOCKYBLOCK.get()));
				entityToSpawn.setPickUpDelay(40);
				_level.addFreshEntity(entityToSpawn);
			}
			if (world instanceof ServerLevel _level) {
				ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack(ModIlxModBlocks.BLOCKYBLOCK.get()));
				entityToSpawn.setPickUpDelay(40);
				_level.addFreshEntity(entityToSpawn);
			}
			if (world instanceof ServerLevel _level) {
				ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack(ModIlxModBlocks.BLOCKYBLOCK.get()));
				entityToSpawn.setPickUpDelay(40);
				_level.addFreshEntity(entityToSpawn);
			}
		}
		if ((world.getBlockState(BlockPos.containing(x, y + 1, z))).getBlock() == ModIlxModBlocks.DIGITALBLOCK.get()
				&& ((findEntityInWorldRange(world, ItemEntity.class, x, y, z, 10)) instanceof ItemEntity _itemEnt ? _itemEnt.getItem() : ItemStack.EMPTY).getItem() == Items.POTATO) {
			if (world instanceof ServerLevel _level) {
				LightningBolt entityToSpawn = EntityTypes.LIGHTNING_BOLT.create(_level, EntitySpawnReason.TRIGGERED);
				entityToSpawn.snapTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
				entityToSpawn.setVisualOnly(true);
				_level.addFreshEntity(entityToSpawn);
			}
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:cave2_but_loud")), SoundSource.NEUTRAL, 1, 1);
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:cave2_but_loud")), SoundSource.NEUTRAL, 1, 1, false);
				}
			}
			world.setBlock(BlockPos.containing(x, y + 1, z), Blocks.AIR.defaultBlockState(), 3);
			world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
			if (!(findEntityInWorldRange(world, ItemEntity.class, x, y, z, 10)).level().isClientSide())
				(findEntityInWorldRange(world, ItemEntity.class, x, y, z, 10)).discard();
			if (world instanceof ServerLevel _level) {
				ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack(ModIlxModItems.ULTRAPOTATO.get()));
				entityToSpawn.setPickUpDelay(40);
				_level.addFreshEntity(entityToSpawn);
			}
		}
		if (((findEntityInWorldRange(world, ItemEntity.class, x, y, z, 10)) instanceof ItemEntity _itemEnt ? _itemEnt.getItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.RAHA_1000000.get()
				&& (world.getBlockState(BlockPos.containing(x, y + 3, z))).getBlock() == ModIlxModBlocks.WOWOWOW.get() && (world.getBlockState(BlockPos.containing(x, y + 2, z))).getBlock() == ModIlxModBlocks.GRYPRIUMBOCK.get()
				&& (world.getBlockState(BlockPos.containing(x, y + 1, z))).getBlock() == ModIlxModBlocks.UNOREVERSEBLOCK.get()) {
			if (world instanceof ServerLevel _level) {
				LightningBolt entityToSpawn = EntityTypes.LIGHTNING_BOLT.create(_level, EntitySpawnReason.TRIGGERED);
				entityToSpawn.snapTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
				entityToSpawn.setVisualOnly(true);
				_level.addFreshEntity(entityToSpawn);
			}
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:big_explosion")), SoundSource.NEUTRAL, 20, (float) 0.8);
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:big_explosion")), SoundSource.NEUTRAL, 20, (float) 0.8, false);
				}
			}
			world.setBlock(BlockPos.containing(x, y + 3, z), Blocks.AIR.defaultBlockState(), 3);
			world.setBlock(BlockPos.containing(x, y + 2, z), Blocks.AIR.defaultBlockState(), 3);
			world.setBlock(BlockPos.containing(x, y + 1, z), Blocks.AIR.defaultBlockState(), 3);
			world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
			if (!(findEntityInWorldRange(world, ItemEntity.class, x, y, z, 10)).level().isClientSide())
				(findEntityInWorldRange(world, ItemEntity.class, x, y, z, 10)).discard();
			if (world instanceof ServerLevel _level) {
				ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack(ModIlxModItems.RAINBOWCROSAANT.get()));
				entityToSpawn.setPickUpDelay(40);
				_level.addFreshEntity(entityToSpawn);
			}
		}
	}

	private static Entity findEntityInWorldRange(LevelAccessor world, Class<? extends Entity> clazz, double x, double y, double z, double range) {
		return (Entity) world.getEntitiesOfClass(clazz, AABB.ofSize(new Vec3(x, y, z), range, range, range), e -> true).stream().sorted(Comparator.comparingDouble(e -> e.distanceToSqr(x, y, z))).findFirst().orElse(null);
	}
}
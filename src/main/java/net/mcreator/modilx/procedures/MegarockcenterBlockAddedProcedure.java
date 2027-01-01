package net.mcreator.modilx.procedures;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.server.ServerWorld;
import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.MobEntity;
import net.minecraft.entity.ILivingEntityData;
import net.minecraft.entity.Entity;
import net.minecraft.block.Blocks;

import net.mcreator.modilx.entity.MegarockentityEntity;
import net.mcreator.modilx.ModIlxMod;

import java.util.function.Function;
import java.util.Map;
import java.util.Comparator;

public class MegarockcenterBlockAddedProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure MegarockcenterBlockAdded!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure MegarockcenterBlockAdded!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure MegarockcenterBlockAdded!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure MegarockcenterBlockAdded!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		if (((Entity) world
				.getEntitiesWithinAABB(PlayerEntity.class,
						new AxisAlignedBB(x - (30 / 2d), y - (30 / 2d), z - (30 / 2d), x + (30 / 2d), y + (30 / 2d), z + (30 / 2d)), null)
				.stream().sorted(new Object() {
					Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
						return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
					}
				}.compareDistOf(x, y, z)).findFirst().orElse(null)) != null) {
			if (Math.random() < 0.2) {
				world.setBlockState(new BlockPos(x, y, z), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x + 1, y, z), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x - 1, y, z), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x, y, z + 1), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x, y, z - 1), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x + 1, y, z + 1), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x - 1, y, z + 1), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x + 1, y, z - 1), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x - 1, y, z - 1), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x, y + 1, z), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x + 1, y + 1, z), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x - 1, y + 1, z), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x, y + 1, z + 1), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x, y + 1, z - 1), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x + 1, y + 1, z + 1), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x - 1, y + 1, z + 1), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x + 1, y + 1, z - 1), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x - 1, y + 1, z - 1), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x, y - 1, z), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x + 1, y - 1, z), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x - 1, y - 1, z), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x, y - 1, z + 1), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x, y - 1, z - 1), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x + 1, y - 1, z + 1), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x - 1, y - 1, z + 1), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x + 1, y - 1, z - 1), Blocks.AIR.getDefaultState(), 3);
				world.setBlockState(new BlockPos(x - 1, y - 1, z - 1), Blocks.AIR.getDefaultState(), 3);
				if (world instanceof ServerWorld) {
					Entity entityToSpawn = new MegarockentityEntity.CustomEntity(MegarockentityEntity.entity, (World) world);
					entityToSpawn.setLocationAndAngles(x, y, z, (float) 0, (float) 0);
					entityToSpawn.setRenderYawOffset((float) 0);
					entityToSpawn.setRotationYawHead((float) 0);
					if (entityToSpawn instanceof MobEntity)
						((MobEntity) entityToSpawn).onInitialSpawn((ServerWorld) world, world.getDifficultyForLocation(entityToSpawn.getPosition()),
								SpawnReason.MOB_SUMMONED, (ILivingEntityData) null, (CompoundNBT) null);
					world.addEntity(entityToSpawn);
				}
			} else {
				if (world instanceof World && !world.isRemote()) {
					((World) world).playSound(null, new BlockPos(x, y, z),
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:gasgas_tiny")),
							SoundCategory.NEUTRAL, (float) 3, (float) 1);
				} else {
					((World) world).playSound(x, y, z,
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:gasgas_tiny")),
							SoundCategory.NEUTRAL, (float) 3, (float) 1, false);
				}
			}
		}
	}
}

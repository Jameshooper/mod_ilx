package net.mcreator.modilx.procedures;

import net.minecraft.world.IWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.potion.EffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.potion.CooldownPotionEffect;
import net.mcreator.modilx.block.MegarockcenterBlock;
import net.mcreator.modilx.block.MegarockblockBlock;
import net.mcreator.modilx.ModIlxMod;

import java.util.function.Function;
import java.util.Map;
import java.util.Comparator;
import java.util.Collection;

public class MegarockentitytickProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure Megarockentitytick!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure Megarockentitytick!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure Megarockentitytick!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure Megarockentitytick!");
			return;
		}
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure Megarockentitytick!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		Entity entity = (Entity) dependencies.get("entity");
		if (!(new Object() {
			boolean check(Entity _entity) {
				if (_entity instanceof LivingEntity) {
					Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
					for (EffectInstance effect : effects) {
						if (effect.getPotion() == CooldownPotionEffect.potion)
							return true;
					}
				}
				return false;
			}
		}.check(entity))) {
			if (((Entity) world
					.getEntitiesWithinAABB(PlayerEntity.class,
							new AxisAlignedBB(x - (5 / 2d), y - (5 / 2d), z - (5 / 2d), x + (5 / 2d), y + (5 / 2d), z + (5 / 2d)), null)
					.stream().sorted(new Object() {
						Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
							return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
						}
					}.compareDistOf(x, y, z)).findFirst().orElse(null)) != null) {
				if (Math.random() < 0.003) {
					world.setBlockState(new BlockPos(x, y, z), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x + 1, y, z), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x - 1, y, z), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x, y, z + 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x, y, z - 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x + 1, y, z + 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x - 1, y, z + 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x + 1, y, z - 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x - 1, y, z - 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x, y + 1, z), MegarockcenterBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x + 1, y + 1, z), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x - 1, y + 1, z), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x, y + 1, z + 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x, y + 1, z - 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x + 1, y + 1, z + 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x - 1, y + 1, z + 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x + 1, y + 1, z - 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x - 1, y + 1, z - 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x, y + 2, z), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x + 1, y + 2, z), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x - 1, y + 2, z), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x, y + 2, z + 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x, y + 2, z - 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x + 1, y + 2, z + 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x - 1, y + 2, z + 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x + 1, y + 2, z - 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x - 1, y + 2, z - 1), MegarockblockBlock.block.getDefaultState(), 3);
					if (!entity.world.isRemote())
						entity.remove();
				}
			} else if (((Entity) world
					.getEntitiesWithinAABB(LivingEntity.class,
							new AxisAlignedBB(x - (5 / 2d), y - (5 / 2d), z - (5 / 2d), x + (5 / 2d), y + (5 / 2d), z + (5 / 2d)), null)
					.stream().sorted(new Object() {
						Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
							return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
						}
					}.compareDistOf(x, y, z)).findFirst().orElse(null)) != null) {
				if (Math.random() < 0.005) {
					world.setBlockState(new BlockPos(x, y, z), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x + 1, y, z), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x - 1, y, z), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x, y, z + 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x, y, z - 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x + 1, y, z + 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x - 1, y, z + 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x + 1, y, z - 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x - 1, y, z - 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x, y + 1, z), MegarockcenterBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x + 1, y + 1, z), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x - 1, y + 1, z), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x, y + 1, z + 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x, y + 1, z - 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x + 1, y + 1, z + 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x - 1, y + 1, z + 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x + 1, y + 1, z - 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x - 1, y + 1, z - 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x, y + 2, z), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x + 1, y + 2, z), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x - 1, y + 2, z), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x, y + 2, z + 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x, y + 2, z - 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x + 1, y + 2, z + 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x - 1, y + 2, z + 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x + 1, y + 2, z - 1), MegarockblockBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x - 1, y + 2, z - 1), MegarockblockBlock.block.getDefaultState(), 3);
					if (!entity.world.isRemote())
						entity.remove();
				}
			}
		}
	}
}

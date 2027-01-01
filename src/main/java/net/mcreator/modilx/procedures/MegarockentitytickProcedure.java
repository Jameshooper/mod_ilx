package net.mcreator.modilx.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.init.ModIlxModBlocks;

public class MegarockentitytickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (!(entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(ModIlxModMobEffects.COOLDOWN))) {
			if (!world.getEntitiesOfClass(Player.class, new AABB(Vec3.ZERO, Vec3.ZERO).move(new Vec3(x, y, z)).inflate(5 / 2d), e -> true).isEmpty()) {
				if (Math.random() < 0.003) {
					world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x + 1, y, z), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x - 1, y, z), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x, y, z + 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x, y, z - 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x + 1, y, z + 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x - 1, y, z + 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x + 1, y, z - 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x - 1, y, z - 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x, y + 1, z), ModIlxModBlocks.MEGAROCKCENTER.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x + 1, y + 1, z), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x - 1, y + 1, z), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x, y + 1, z + 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x, y + 1, z - 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x + 1, y + 1, z + 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x - 1, y + 1, z + 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x + 1, y + 1, z - 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x - 1, y + 1, z - 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x, y + 2, z), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x + 1, y + 2, z), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x - 1, y + 2, z), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x, y + 2, z + 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x, y + 2, z - 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x + 1, y + 2, z + 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x - 1, y + 2, z + 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x + 1, y + 2, z - 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x - 1, y + 2, z - 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					if (!entity.level().isClientSide())
						entity.discard();
				}
			} else if (!world.getEntitiesOfClass(LivingEntity.class, new AABB(Vec3.ZERO, Vec3.ZERO).move(new Vec3(x, y, z)).inflate(5 / 2d), e -> true).isEmpty()) {
				if (Math.random() < 0.005) {
					world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x + 1, y, z), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x - 1, y, z), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x, y, z + 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x, y, z - 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x + 1, y, z + 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x - 1, y, z + 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x + 1, y, z - 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x - 1, y, z - 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x, y + 1, z), ModIlxModBlocks.MEGAROCKCENTER.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x + 1, y + 1, z), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x - 1, y + 1, z), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x, y + 1, z + 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x, y + 1, z - 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x + 1, y + 1, z + 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x - 1, y + 1, z + 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x + 1, y + 1, z - 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x - 1, y + 1, z - 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x, y + 2, z), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x + 1, y + 2, z), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x - 1, y + 2, z), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x, y + 2, z + 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x, y + 2, z - 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x + 1, y + 2, z + 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x - 1, y + 2, z + 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x + 1, y + 2, z - 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x - 1, y + 2, z - 1), ModIlxModBlocks.MEGAROCKBLOCK.get().defaultBlockState(), 3);
					if (!entity.level().isClientSide())
						entity.discard();
				}
			}
		}
	}
}
package net.mcreator.modilx.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.ModIlxMod;

public class ClaustrophobiaPotionStartedappliedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		ModIlxMod.queueServerWork(1, () -> {
			if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(ModIlxModMobEffects.CLAUSTROPHOBIA)) {
				if (world.isEmptyBlock(BlockPos.containing(x, y + 1, z))) {
					world.setBlock(BlockPos.containing(x, y + 1, z), Blocks.BEDROCK.defaultBlockState(), 3);
					ModIlxMod.queueServerWork(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.CLAUSTROPHOBIA) ? _livEnt.getEffect(ModIlxModMobEffects.CLAUSTROPHOBIA).getDuration() : 0, () -> {
						world.setBlock(BlockPos.containing(x, y + 1, z), Blocks.AIR.defaultBlockState(), 3);
					});
				}
				if (world.isEmptyBlock(BlockPos.containing(x, y - 1, z))) {
					world.setBlock(BlockPos.containing(x, y - 1, z), Blocks.BEDROCK.defaultBlockState(), 3);
					ModIlxMod.queueServerWork(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.CLAUSTROPHOBIA) ? _livEnt.getEffect(ModIlxModMobEffects.CLAUSTROPHOBIA).getDuration() : 0, () -> {
						world.setBlock(BlockPos.containing(x, y - 1, z), Blocks.AIR.defaultBlockState(), 3);
					});
				}
				if (world.isEmptyBlock(BlockPos.containing(x + 1, y, z))) {
					world.setBlock(BlockPos.containing(x + 1, y, z), Blocks.BEDROCK.defaultBlockState(), 3);
					ModIlxMod.queueServerWork(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.CLAUSTROPHOBIA) ? _livEnt.getEffect(ModIlxModMobEffects.CLAUSTROPHOBIA).getDuration() : 0, () -> {
						world.setBlock(BlockPos.containing(x + 1, y, z), Blocks.AIR.defaultBlockState(), 3);
					});
				}
				if (world.isEmptyBlock(BlockPos.containing(x - 1, y, z))) {
					world.setBlock(BlockPos.containing(x - 1, y, z), Blocks.BEDROCK.defaultBlockState(), 3);
					ModIlxMod.queueServerWork(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.CLAUSTROPHOBIA) ? _livEnt.getEffect(ModIlxModMobEffects.CLAUSTROPHOBIA).getDuration() : 0, () -> {
						world.setBlock(BlockPos.containing(x - 1, y, z), Blocks.AIR.defaultBlockState(), 3);
					});
				}
				if (world.isEmptyBlock(BlockPos.containing(x, y, z - 1))) {
					world.setBlock(BlockPos.containing(x, y, z - 1), Blocks.BEDROCK.defaultBlockState(), 3);
					ModIlxMod.queueServerWork(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.CLAUSTROPHOBIA) ? _livEnt.getEffect(ModIlxModMobEffects.CLAUSTROPHOBIA).getDuration() : 0, () -> {
						world.setBlock(BlockPos.containing(x, y, z - 1), Blocks.AIR.defaultBlockState(), 3);
					});
				}
				if (world.isEmptyBlock(BlockPos.containing(x, y, z + 1))) {
					world.setBlock(BlockPos.containing(x, y, z + 1), Blocks.BEDROCK.defaultBlockState(), 3);
					ModIlxMod.queueServerWork(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.CLAUSTROPHOBIA) ? _livEnt.getEffect(ModIlxModMobEffects.CLAUSTROPHOBIA).getDuration() : 0, () -> {
						world.setBlock(BlockPos.containing(x, y, z + 1), Blocks.AIR.defaultBlockState(), 3);
					});
				}
			}
		});
	}
}
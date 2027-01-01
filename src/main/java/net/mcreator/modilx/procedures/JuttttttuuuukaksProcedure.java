package net.mcreator.modilx.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModEntities;
import net.mcreator.modilx.init.ModIlxModBlocks;
import net.mcreator.modilx.ModIlxMod;

public class JuttttttuuuukaksProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Items.FLINT_AND_STEEL) {
			ModIlxMod.queueServerWork(5, () -> {
				world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
				ModIlxMod.queueServerWork(5, () -> {
					world.setBlock(BlockPos.containing(x, y, z), Blocks.REDSTONE_BLOCK.defaultBlockState(), 3);
					ModIlxMod.queueServerWork(5, () -> {
						world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
						ModIlxMod.queueServerWork(5, () -> {
							world.setBlock(BlockPos.containing(x, y, z), Blocks.REDSTONE_BLOCK.defaultBlockState(), 3);
							ModIlxMod.queueServerWork(5, () -> {
								world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
								ModIlxMod.queueServerWork(5, () -> {
									world.setBlock(BlockPos.containing(x, y, z), Blocks.REDSTONE_BLOCK.defaultBlockState(), 3);
									ModIlxMod.queueServerWork(5, () -> {
										world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
										ModIlxMod.queueServerWork(5, () -> {
											world.setBlock(BlockPos.containing(x, y, z), Blocks.REDSTONE_BLOCK.defaultBlockState(), 3);
											ModIlxMod.queueServerWork(5, () -> {
												world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
												if (world instanceof Level _level && !_level.isClientSide())
													_level.explode(null, x, y, z, 5, Level.ExplosionInteraction.TNT);
												ModIlxMod.queueServerWork(3, () -> {
													for (int _i1 = 0; _i1 < 10; _i1++) {
														if (world instanceof ServerLevel _level) {
															Entity entityToSpawn = ModIlxModEntities.RAKENTAJA.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
															if (entityToSpawn != null) {
																entityToSpawn.setDeltaMovement(0, 0.5, 0);
															}
														}
														if (world instanceof ServerLevel _level) {
															Entity entityToSpawn = ModIlxModEntities.RAKENTAJA.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
															if (entityToSpawn != null) {
																entityToSpawn.setDeltaMovement(0, 0.5, 0);
															}
														}
													}
												});
											});
										});
									});
								});
							});
						});
					});
				});
			});
		}
	}
}
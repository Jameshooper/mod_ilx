package net.mcreator.modilx.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModEntities;
import net.mcreator.modilx.init.ModIlxModBlocks;
import net.mcreator.modilx.ModIlxMod;

public class SlapbattlestntOnBlockRightClickedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Items.FLINT_AND_STEEL) {
			ModIlxMod.queueServerWork(20, () -> {
				world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
				ModIlxMod.queueServerWork(20, () -> {
					world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.SLAPBATTLESTNT.get().defaultBlockState(), 3);
					ModIlxMod.queueServerWork(20, () -> {
						world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
						ModIlxMod.queueServerWork(20, () -> {
							world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.SLAPBATTLESTNT.get().defaultBlockState(), 3);
							ModIlxMod.queueServerWork(20, () -> {
								world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
								ModIlxMod.queueServerWork(20, () -> {
									world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
									if (world instanceof Level _level) {
										if (!_level.isClientSide()) {
											_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:overkill")), SoundSource.NEUTRAL, 1, 1);
										} else {
											_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:overkill")), SoundSource.NEUTRAL, 1, 1, false);
										}
									}
									if (world instanceof Level _level) {
										if (!_level.isClientSide()) {
											_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:overkillscream")), SoundSource.NEUTRAL, 1, 1);
										} else {
											_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:overkillscream")), SoundSource.NEUTRAL, 1, 1, false);
										}
									}
									if (world instanceof ServerLevel _level) {
										Entity entityToSpawn = ModIlxModEntities.KILLS_50SQUAREENTITY.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
										if (entityToSpawn != null) {
										}
									}
									ModIlxMod.queueServerWork(10, () -> {
										for (int _i1 = 0; _i1 < 20; _i1++) {
											SpawnrandomentityProcedure.execute(world, x, y, z);
										}
										ModIlxMod.queueServerWork(40, () -> {
											SpawnrandomentityProcedure.execute(world, x, y, z);
											for (int _i1 = 0; _i1 < 20; _i1++) {
												SpawnrandomentityProcedure.execute(world, x, y, z);
											}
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
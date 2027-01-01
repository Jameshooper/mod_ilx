package net.mcreator.modilx.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModBlocks;
import net.mcreator.modilx.ModIlxMod;

public class MeggaProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Items.FLINT_AND_STEEL) {
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:nuke")), SoundSource.NEUTRAL, 7, 1);
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:nuke")), SoundSource.NEUTRAL, 7, 1, false);
				}
			}
			ModIlxMod.queueServerWork(10, () -> {
				world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
				ModIlxMod.queueServerWork(10, () -> {
					world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.MEGATNT.get().defaultBlockState(), 3);
					ModIlxMod.queueServerWork(10, () -> {
						world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
						ModIlxMod.queueServerWork(10, () -> {
							world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.MEGATNT.get().defaultBlockState(), 3);
							ModIlxMod.queueServerWork(10, () -> {
								world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
								ModIlxMod.queueServerWork(10, () -> {
									world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.MEGATNT.get().defaultBlockState(), 3);
									ModIlxMod.queueServerWork(10, () -> {
										world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
										ModIlxMod.queueServerWork(10, () -> {
											world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.MEGATNT.get().defaultBlockState(), 3);
											ModIlxMod.queueServerWork(10, () -> {
												world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
												ModIlxMod.queueServerWork(10, () -> {
													world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.MEGATNT.get().defaultBlockState(), 3);
													ModIlxMod.queueServerWork(10, () -> {
														world.setBlock(BlockPos.containing(x, y, z), Blocks.CAVE_AIR.defaultBlockState(), 3);
													});
													ModIlxMod.queueServerWork(1, () -> {
														for (int _i1 = 0; _i1 < 5; _i1++) {
															ModIlxMod.queueServerWork(10, () -> {
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, (x + Math.random() * 10), y, z, 30, Level.ExplosionInteraction.TNT);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, x, y, (z + Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, (x + Math.random() * 10), y, z, 30, Level.ExplosionInteraction.TNT);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, x, y, (z + Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, (x + Math.random() * 10), y, (z + Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, (x + Math.random() * 10), y, (z + Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, (x - Math.random() * 10), y, z, 30, Level.ExplosionInteraction.TNT);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, x, y, (z - Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, (x - Math.random() * 10), y, z, 30, Level.ExplosionInteraction.TNT);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, x, y, (z - Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, (x - Math.random() * 10), y, (z - Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, (x - Math.random() * 10), y, (z - Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
															});
															ModIlxMod.queueServerWork(10, () -> {
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, (x + Math.random() * 10), (y - Math.random() * 10), z, 30, Level.ExplosionInteraction.TNT);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, x, y, (z + Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, (x + Math.random() * 10), (y - Math.random() * 10), z, 30, Level.ExplosionInteraction.TNT);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, x, y, (z + Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, (x + Math.random() * 10), (y - Math.random() * 10), (z + Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, (x + Math.random() * 10), (y - Math.random() * 10), (z + Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, (x - Math.random() * 10), (y - Math.random() * 10), z, 30, Level.ExplosionInteraction.TNT);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, x, y, (z - Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, (x - Math.random() * 10), (y - Math.random() * 10), z, 30, Level.ExplosionInteraction.TNT);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, x, y, (z - Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, (x - Math.random() * 10), (y - Math.random() * 10), (z - Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, (x - Math.random() * 10), (y - Math.random() * 10), (z - Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
															});
														}
														ModIlxMod.queueServerWork(50, () -> {
															for (int _i1 = 0; _i1 < 5; _i1++) {
																ModIlxMod.queueServerWork(10, () -> {
																	if (world instanceof Level _level && !_level.isClientSide())
																		_level.explode(null, (x + Math.random() * 100), y, z, 30, Level.ExplosionInteraction.TNT);
																	if (world instanceof Level _level && !_level.isClientSide())
																		_level.explode(null, x, y, (z + Math.random() * 100), 30, Level.ExplosionInteraction.TNT);
																	if (world instanceof Level _level && !_level.isClientSide())
																		_level.explode(null, (x + Math.random() * 100), y, z, 30, Level.ExplosionInteraction.TNT);
																	if (world instanceof Level _level && !_level.isClientSide())
																		_level.explode(null, x, y, (z + Math.random() * 100), 30, Level.ExplosionInteraction.TNT);
																	if (world instanceof Level _level && !_level.isClientSide())
																		_level.explode(null, (x + Math.random() * 100), y, (z + Math.random() * 100), 30, Level.ExplosionInteraction.TNT);
																	if (world instanceof Level _level && !_level.isClientSide())
																		_level.explode(null, (x + Math.random() * 100), y, (z + Math.random() * 100), 30, Level.ExplosionInteraction.TNT);
																	if (world instanceof Level _level && !_level.isClientSide())
																		_level.explode(null, (x - Math.random() * 100), y, z, 30, Level.ExplosionInteraction.TNT);
																	if (world instanceof Level _level && !_level.isClientSide())
																		_level.explode(null, x, y, (z - Math.random() * 100), 30, Level.ExplosionInteraction.TNT);
																	if (world instanceof Level _level && !_level.isClientSide())
																		_level.explode(null, (x - Math.random() * 100), y, z, 30, Level.ExplosionInteraction.TNT);
																	if (world instanceof Level _level && !_level.isClientSide())
																		_level.explode(null, x, y, (z - Math.random() * 100), 30, Level.ExplosionInteraction.TNT);
																	if (world instanceof Level _level && !_level.isClientSide())
																		_level.explode(null, (x - Math.random() * 100), y, (z - Math.random() * 100), 30, Level.ExplosionInteraction.TNT);
																	if (world instanceof Level _level && !_level.isClientSide())
																		_level.explode(null, (x - Math.random() * 100), y, (z - Math.random() * 100), 30, Level.ExplosionInteraction.TNT);
																});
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
				});
			});
		}
	}
}
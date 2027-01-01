package net.mcreator.modilx.procedures;

import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModBlocks;
import net.mcreator.modilx.ModIlxMod;

public class SytkyytarviiProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Items.FLINT_AND_STEEL) {
			ModIlxMod.queueServerWork(5, () -> {
				world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
				ModIlxMod.queueServerWork(5, () -> {
					world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
					ModIlxMod.queueServerWork(5, () -> {
						world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
						ModIlxMod.queueServerWork(5, () -> {
							world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
							ModIlxMod.queueServerWork(5, () -> {
								world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
								ModIlxMod.queueServerWork(5, () -> {
									world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
									ModIlxMod.queueServerWork(5, () -> {
										world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
										ModIlxMod.queueServerWork(5, () -> {
											world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
											for (int _i1 = 0; _i1 < 20; _i1++) {
												ModIlxMod.queueServerWork(10, () -> {
													if (Math.random() < 0.1) {
														if (world instanceof ServerLevel _serverworld) {
															StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "iso_puu"));
															if (template != null) {
																template.placeInWorld(_serverworld, BlockPos.containing(x + Math.random() * 10, y + Math.random() * 10, z + Math.random() * 10),
																		BlockPos.containing(x + Math.random() * 10, y + Math.random() * 10, z + Math.random() * 10),
																		new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
															}
														}
														if (world instanceof ServerLevel _serverworld) {
															StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "iso_puu"));
															if (template != null) {
																template.placeInWorld(_serverworld, BlockPos.containing(x - Math.random() * 10, y - Math.random() * 10, z - Math.random() * 10),
																		BlockPos.containing(x - Math.random() * 10, y - Math.random() * 10, z - Math.random() * 10),
																		new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
															}
														}
													} else if (Math.random() < 0.2) {
														ModIlxMod.queueServerWork(5, () -> {
															if (world instanceof ServerLevel _serverworld) {
																StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "gd_palikka"));
																if (template != null) {
																	template.placeInWorld(_serverworld, BlockPos.containing(x + Math.random() * 10, y + Math.random() * 10, z + Math.random() * 10),
																			BlockPos.containing(x + Math.random() * 10, y + Math.random() * 10, z + Math.random() * 10),
																			new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
																}
															}
															if (world instanceof ServerLevel _serverworld) {
																StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "gd_palikka"));
																if (template != null) {
																	template.placeInWorld(_serverworld, BlockPos.containing(x - Math.random() * 10, y - Math.random() * 10, z - Math.random() * 10),
																			BlockPos.containing(x - Math.random() * 10, y - Math.random() * 10, z - Math.random() * 10),
																			new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
																}
															}
														});
													} else if (Math.random() < 0.3) {
														ModIlxMod.queueServerWork(5, () -> {
															if (world instanceof ServerLevel _serverworld) {
																StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "kaivos1"));
																if (template != null) {
																	template.placeInWorld(_serverworld, BlockPos.containing(x + Math.random() * 10, y + Math.random() * 10, z + Math.random() * 10),
																			BlockPos.containing(x + Math.random() * 10, y + Math.random() * 10, z + Math.random() * 10),
																			new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
																}
															}
															if (world instanceof ServerLevel _serverworld) {
																StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "kaivos1"));
																if (template != null) {
																	template.placeInWorld(_serverworld, BlockPos.containing(x - Math.random() * 10, y - Math.random() * 10, z - Math.random() * 10),
																			BlockPos.containing(x - Math.random() * 10, y - Math.random() * 10, z - Math.random() * 10),
																			new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
																}
															}
														});
													} else if (Math.random() < 0.4) {
														ModIlxMod.queueServerWork(5, () -> {
															if (world instanceof ServerLevel _serverworld) {
																StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "kiemura2"));
																if (template != null) {
																	template.placeInWorld(_serverworld, BlockPos.containing(x + Math.random() * 10, y + Math.random() * 10, z + Math.random() * 10),
																			BlockPos.containing(x + Math.random() * 10, y + Math.random() * 10, z + Math.random() * 10),
																			new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
																}
															}
															if (world instanceof ServerLevel _serverworld) {
																StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "kiemura2"));
																if (template != null) {
																	template.placeInWorld(_serverworld, BlockPos.containing(x - Math.random() * 10, y - Math.random() * 10, z - Math.random() * 10),
																			BlockPos.containing(x - Math.random() * 10, y - Math.random() * 10, z - Math.random() * 10),
																			new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
																}
															}
														});
													} else if (Math.random() < 0.5) {
														ModIlxMod.queueServerWork(5, () -> {
															if (world instanceof ServerLevel _serverworld) {
																StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "lava_large"));
																if (template != null) {
																	template.placeInWorld(_serverworld, BlockPos.containing(x + Math.random() * 10, y + Math.random() * 10, z + Math.random() * 10),
																			BlockPos.containing(x + Math.random() * 10, y + Math.random() * 10, z + Math.random() * 10),
																			new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
																}
															}
															if (world instanceof ServerLevel _serverworld) {
																StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "lava_large"));
																if (template != null) {
																	template.placeInWorld(_serverworld, BlockPos.containing(x - Math.random() * 10, y - Math.random() * 10, z - Math.random() * 10),
																			BlockPos.containing(x - Math.random() * 10, y - Math.random() * 10, z - Math.random() * 10),
																			new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
																}
															}
														});
													} else if (Math.random() < 0.6) {
														ModIlxMod.queueServerWork(5, () -> {
															if (world instanceof ServerLevel _serverworld) {
																StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "m"));
																if (template != null) {
																	template.placeInWorld(_serverworld, BlockPos.containing(x + Math.random() * 10, y + Math.random() * 10, z + Math.random() * 10),
																			BlockPos.containing(x + Math.random() * 10, y + Math.random() * 10, z + Math.random() * 10),
																			new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
																}
															}
															if (world instanceof ServerLevel _serverworld) {
																StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "m"));
																if (template != null) {
																	template.placeInWorld(_serverworld, BlockPos.containing(x - Math.random() * 10, y - Math.random() * 10, z - Math.random() * 10),
																			BlockPos.containing(x - Math.random() * 10, y - Math.random() * 10, z - Math.random() * 10),
																			new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
																}
															}
														});
													} else if (Math.random() < 0.7) {
														ModIlxMod.queueServerWork(5, () -> {
															if (world instanceof ServerLevel _serverworld) {
																StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "laatta"));
																if (template != null) {
																	template.placeInWorld(_serverworld, BlockPos.containing(x + Math.random() * 10, y + Math.random() * 10, z + Math.random() * 10),
																			BlockPos.containing(x + Math.random() * 10, y + Math.random() * 10, z + Math.random() * 10),
																			new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
																}
															}
															if (world instanceof ServerLevel _serverworld) {
																StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "laatta"));
																if (template != null) {
																	template.placeInWorld(_serverworld, BlockPos.containing(x - Math.random() * 10, y - Math.random() * 10, z - Math.random() * 10),
																			BlockPos.containing(x - Math.random() * 10, y - Math.random() * 10, z - Math.random() * 10),
																			new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
																}
															}
														});
													} else if (Math.random() < 0.8) {
														ModIlxMod.queueServerWork(5, () -> {
															if (world instanceof ServerLevel _serverworld) {
																StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "feikujee"));
																if (template != null) {
																	template.placeInWorld(_serverworld, BlockPos.containing(x + Math.random() * 10, y + Math.random() * 10, z + Math.random() * 10),
																			BlockPos.containing(x + Math.random() * 10, y + Math.random() * 10, z + Math.random() * 10),
																			new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
																}
															}
															if (world instanceof ServerLevel _serverworld) {
																StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "feikujee"));
																if (template != null) {
																	template.placeInWorld(_serverworld, BlockPos.containing(x - Math.random() * 10, y - Math.random() * 10, z - Math.random() * 10),
																			BlockPos.containing(x - Math.random() * 10, y - Math.random() * 10, z - Math.random() * 10),
																			new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
																}
															}
														});
													} else if (Math.random() < 0.9) {
														ModIlxMod.queueServerWork(5, () -> {
															if (world instanceof ServerLevel _serverworld) {
																StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "villagejutu"));
																if (template != null) {
																	template.placeInWorld(_serverworld, BlockPos.containing(x + Math.random() * 10, y + Math.random() * 10, z + Math.random() * 10),
																			BlockPos.containing(x + Math.random() * 10, y + Math.random() * 10, z + Math.random() * 10),
																			new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
																}
															}
															if (world instanceof ServerLevel _serverworld) {
																StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "villagejutu"));
																if (template != null) {
																	template.placeInWorld(_serverworld, BlockPos.containing(x - Math.random() * 10, y - Math.random() * 10, z - Math.random() * 10),
																			BlockPos.containing(x - Math.random() * 10, y - Math.random() * 10, z - Math.random() * 10),
																			new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
																}
															}
														});
													} else {
														ModIlxMod.queueServerWork(5, () -> {
															if (world instanceof ServerLevel _serverworld) {
																StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "silta2"));
																if (template != null) {
																	template.placeInWorld(_serverworld, BlockPos.containing(x + Math.random() * 10, y + Math.random() * 10, z + Math.random() * 10),
																			BlockPos.containing(x + Math.random() * 10, y + Math.random() * 10, z + Math.random() * 10),
																			new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
																}
															}
															if (world instanceof ServerLevel _serverworld) {
																StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "silta2"));
																if (template != null) {
																	template.placeInWorld(_serverworld, BlockPos.containing(x - Math.random() * 10, y - Math.random() * 10, z - Math.random() * 10),
																			BlockPos.containing(x - Math.random() * 10, y - Math.random() * 10, z - Math.random() * 10),
																			new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
																}
															}
														});
													}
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
		}
	}
}
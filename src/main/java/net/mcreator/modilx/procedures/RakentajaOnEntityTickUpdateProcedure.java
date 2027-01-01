package net.mcreator.modilx.procedures;

import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.BlockPos;

public class RakentajaOnEntityTickUpdateProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (Math.random() < 0.003) {
			if (Math.random() < 0.2) {
				if (Math.random() < 0.2) {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "m"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
									_serverworld.getRandom(), 3);
						}
					}
				} else if (Math.random() < 0.4) {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "m"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z), new StructurePlaceSettings().setRotation(Rotation.CLOCKWISE_90).setMirror(Mirror.NONE).setIgnoreEntities(false),
									_serverworld.getRandom(), 3);
						}
					}
				} else if (Math.random() < 0.6) {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "m"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z), new StructurePlaceSettings().setRotation(Rotation.CLOCKWISE_180).setMirror(Mirror.NONE).setIgnoreEntities(false),
									_serverworld.getRandom(), 3);
						}
					}
				} else if (Math.random() < 0.8) {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "m"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z),
									new StructurePlaceSettings().setRotation(Rotation.COUNTERCLOCKWISE_90).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
						}
					}
				} else {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "m"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.FRONT_BACK).setIgnoreEntities(false),
									_serverworld.getRandom(), 3);
						}
					}
				}
			} else if (Math.random() < 0.4) {
				if (Math.random() < 0.2) {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "m2"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
									_serverworld.getRandom(), 3);
						}
					}
				} else if (Math.random() < 0.4) {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "m2"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z), new StructurePlaceSettings().setRotation(Rotation.CLOCKWISE_90).setMirror(Mirror.NONE).setIgnoreEntities(false),
									_serverworld.getRandom(), 3);
						}
					}
				} else if (Math.random() < 0.6) {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "m2"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z), new StructurePlaceSettings().setRotation(Rotation.CLOCKWISE_180).setMirror(Mirror.NONE).setIgnoreEntities(false),
									_serverworld.getRandom(), 3);
						}
					}
				} else if (Math.random() < 0.8) {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "m2"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z),
									new StructurePlaceSettings().setRotation(Rotation.COUNTERCLOCKWISE_90).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
						}
					}
				} else {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "m2"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.FRONT_BACK).setIgnoreEntities(false),
									_serverworld.getRandom(), 3);
						}
					}
				}
			} else if (Math.random() < 0.6) {
				if (Math.random() < 0.2) {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "m3"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
									_serverworld.getRandom(), 3);
						}
					}
				} else if (Math.random() < 0.4) {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "m3"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z), new StructurePlaceSettings().setRotation(Rotation.CLOCKWISE_90).setMirror(Mirror.NONE).setIgnoreEntities(false),
									_serverworld.getRandom(), 3);
						}
					}
				} else if (Math.random() < 0.6) {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "m3"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z), new StructurePlaceSettings().setRotation(Rotation.CLOCKWISE_180).setMirror(Mirror.NONE).setIgnoreEntities(false),
									_serverworld.getRandom(), 3);
						}
					}
				} else if (Math.random() < 0.8) {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "m3"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z),
									new StructurePlaceSettings().setRotation(Rotation.COUNTERCLOCKWISE_90).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
						}
					}
				} else {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "m3"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.FRONT_BACK).setIgnoreEntities(false),
									_serverworld.getRandom(), 3);
						}
					}
				}
			} else if (Math.random() < 0.8) {
				if (Math.random() < 0.2) {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "talsku"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
									_serverworld.getRandom(), 3);
						}
					}
				} else if (Math.random() < 0.4) {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "talsku"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z), new StructurePlaceSettings().setRotation(Rotation.CLOCKWISE_90).setMirror(Mirror.NONE).setIgnoreEntities(false),
									_serverworld.getRandom(), 3);
						}
					}
				} else if (Math.random() < 0.6) {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "talsku"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z), new StructurePlaceSettings().setRotation(Rotation.CLOCKWISE_180).setMirror(Mirror.NONE).setIgnoreEntities(false),
									_serverworld.getRandom(), 3);
						}
					}
				} else if (Math.random() < 0.8) {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "talsku"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z),
									new StructurePlaceSettings().setRotation(Rotation.COUNTERCLOCKWISE_90).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
						}
					}
				} else {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "talsku"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.FRONT_BACK).setIgnoreEntities(false),
									_serverworld.getRandom(), 3);
						}
					}
				}
			} else {
				if (Math.random() < 0.2) {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "autoyie"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
									_serverworld.getRandom(), 3);
						}
					}
				} else if (Math.random() < 0.4) {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "autoyie"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z), new StructurePlaceSettings().setRotation(Rotation.CLOCKWISE_90).setMirror(Mirror.NONE).setIgnoreEntities(false),
									_serverworld.getRandom(), 3);
						}
					}
				} else if (Math.random() < 0.6) {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "autoyie"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z), new StructurePlaceSettings().setRotation(Rotation.CLOCKWISE_180).setMirror(Mirror.NONE).setIgnoreEntities(false),
									_serverworld.getRandom(), 3);
						}
					}
				} else if (Math.random() < 0.8) {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "autoyie"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z),
									new StructurePlaceSettings().setRotation(Rotation.COUNTERCLOCKWISE_90).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
						}
					}
				} else {
					if (world instanceof ServerLevel _serverworld) {
						StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "autoyie"));
						if (template != null) {
							template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y, z), BlockPos.containing(x + 1, y, z), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.FRONT_BACK).setIgnoreEntities(false),
									_serverworld.getRandom(), 3);
						}
					}
				}
			}
		}
	}
}
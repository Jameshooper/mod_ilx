package net.mcreator.modilx.procedures;

import net.minecraft.world.server.ServerWorld;
import net.minecraft.world.gen.feature.template.Template;
import net.minecraft.world.gen.feature.template.PlacementSettings;
import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.Rotation;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Mirror;

import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class RakentajaOnEntityTickUpdateProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure RakentajaOnEntityTickUpdate!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure RakentajaOnEntityTickUpdate!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure RakentajaOnEntityTickUpdate!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure RakentajaOnEntityTickUpdate!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		if (Math.random() < 0.003) {
			if (Math.random() < 0.2) {
				if (Math.random() < 0.2) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "m"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z),
									new PlacementSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.4) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "m"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z), new PlacementSettings()
									.setRotation(Rotation.CLOCKWISE_90).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.6) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "m"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z), new PlacementSettings()
									.setRotation(Rotation.CLOCKWISE_180).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.8) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "m"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z), new PlacementSettings()
									.setRotation(Rotation.COUNTERCLOCKWISE_90).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "m"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z), new PlacementSettings().setRotation(Rotation.NONE)
									.setMirror(Mirror.FRONT_BACK).setChunk(null).setIgnoreEntities(false), ((World) world).rand);
						}
					}
				}
			} else if (Math.random() < 0.4) {
				if (Math.random() < 0.2) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "m2"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z),
									new PlacementSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.4) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "m2"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z), new PlacementSettings()
									.setRotation(Rotation.CLOCKWISE_90).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.6) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "m2"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z), new PlacementSettings()
									.setRotation(Rotation.CLOCKWISE_180).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.8) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "m2"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z), new PlacementSettings()
									.setRotation(Rotation.COUNTERCLOCKWISE_90).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "m2"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z), new PlacementSettings().setRotation(Rotation.NONE)
									.setMirror(Mirror.FRONT_BACK).setChunk(null).setIgnoreEntities(false), ((World) world).rand);
						}
					}
				}
			} else if (Math.random() < 0.6) {
				if (Math.random() < 0.2) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "m3"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z),
									new PlacementSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.4) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "m3"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z), new PlacementSettings()
									.setRotation(Rotation.CLOCKWISE_90).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.6) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "m3"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z), new PlacementSettings()
									.setRotation(Rotation.CLOCKWISE_180).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.8) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "m3"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z), new PlacementSettings()
									.setRotation(Rotation.COUNTERCLOCKWISE_90).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "m3"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z), new PlacementSettings().setRotation(Rotation.NONE)
									.setMirror(Mirror.FRONT_BACK).setChunk(null).setIgnoreEntities(false), ((World) world).rand);
						}
					}
				}
			} else if (Math.random() < 0.8) {
				if (Math.random() < 0.2) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "talsku"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z),
									new PlacementSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.4) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "talsku"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z), new PlacementSettings()
									.setRotation(Rotation.CLOCKWISE_90).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.6) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "talsku"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z), new PlacementSettings()
									.setRotation(Rotation.CLOCKWISE_180).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.8) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "talsku"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z), new PlacementSettings()
									.setRotation(Rotation.COUNTERCLOCKWISE_90).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "talsku"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z), new PlacementSettings().setRotation(Rotation.NONE)
									.setMirror(Mirror.FRONT_BACK).setChunk(null).setIgnoreEntities(false), ((World) world).rand);
						}
					}
				}
			} else {
				if (Math.random() < 0.2) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "autoyie"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z),
									new PlacementSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.4) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "autoyie"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z), new PlacementSettings()
									.setRotation(Rotation.CLOCKWISE_90).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.6) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "autoyie"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z), new PlacementSettings()
									.setRotation(Rotation.CLOCKWISE_180).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.8) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "autoyie"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z), new PlacementSettings()
									.setRotation(Rotation.COUNTERCLOCKWISE_90).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "autoyie"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y, z), new PlacementSettings().setRotation(Rotation.NONE)
									.setMirror(Mirror.FRONT_BACK).setChunk(null).setIgnoreEntities(false), ((World) world).rand);
						}
					}
				}
			}
		}
	}
}

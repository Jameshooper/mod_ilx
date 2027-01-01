package net.mcreator.modilx.procedures;

import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.common.MinecraftForge;

import net.minecraft.world.server.ServerWorld;
import net.minecraft.world.gen.feature.template.Template;
import net.minecraft.world.gen.feature.template.PlacementSettings;
import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.RayTraceContext;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.Rotation;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Mirror;
import net.minecraft.entity.Entity;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;

import net.mcreator.modilx.block.LolaBlock;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class KaivostypiOnEntityTickUpdateProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure KaivostypiOnEntityTickUpdate!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure KaivostypiOnEntityTickUpdate!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure KaivostypiOnEntityTickUpdate!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure KaivostypiOnEntityTickUpdate!");
			return;
		}
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure KaivostypiOnEntityTickUpdate!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		Entity entity = (Entity) dependencies.get("entity");
		double generator_distance = 0;
		new Object() {
			private int ticks = 0;
			private float waitTicks;
			private IWorld world;

			public void start(IWorld world, int waitTicks) {
				this.waitTicks = waitTicks;
				MinecraftForge.EVENT_BUS.register(this);
				this.world = world;
			}

			@SubscribeEvent
			public void tick(TickEvent.ServerTickEvent event) {
				if (event.phase == TickEvent.Phase.END) {
					this.ticks += 1;
					if (this.ticks >= this.waitTicks)
						run();
				}
			}

			private void run() {
				if (entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
						entity.getEyePosition(1f).add(entity.getLook(1f).x * 1, entity.getLook(1f).y * 1, entity.getLook(1f).z * 1),
						RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getType() == RayTraceResult.Type.BLOCK) {
					if (Math.random() < 0.7) {
						if ((world
								.getBlockState(
										new BlockPos(
												entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
														entity.getEyePosition(1f)
																.add(entity.getLook(1f).x * 1, entity.getLook(1f).y * 1, entity.getLook(1f).z * 1),
														RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX(),
												y,
												entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
														entity.getEyePosition(1f).add(entity.getLook(1f).x * 1, entity.getLook(1f).y * 1,
																entity.getLook(1f).z * 1),
														RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())))
								.getBlock() == Blocks.STONE
								|| (world
										.getBlockState(
												new BlockPos(
														entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 1,
																				entity.getLook(1f).y * 1, entity.getLook(1f).z * 1),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getX(),
														y,
														entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 1,
																				entity.getLook(1f).y * 1, entity.getLook(1f).z * 1),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ())))
										.getBlock() == Blocks.GRANITE
								|| (world
										.getBlockState(
												new BlockPos(
														entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																entity.getEyePosition(1f).add(entity.getLook(1f).x * 1, entity.getLook(1f).y * 1,
																		entity.getLook(1f).z * 1),
																RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
																.getX(),
														y,
														entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 1,
																				entity.getLook(1f).y * 1, entity.getLook(1f).z * 1),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ())))
										.getBlock() == Blocks.DIORITE
								|| (world
										.getBlockState(
												new BlockPos(
														entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																entity.getEyePosition(1f).add(entity.getLook(1f).x * 1, entity.getLook(1f).y * 1,
																		entity.getLook(1f).z * 1),
																RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
																.getX(),
														y,
														entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 1,
																				entity.getLook(1f).y * 1, entity.getLook(1f).z * 1),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ())))
										.getBlock() == Blocks.ANDESITE
								|| (world
										.getBlockState(
												new BlockPos(
														entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																entity.getEyePosition(1f).add(entity.getLook(1f).x * 1, entity.getLook(1f).y * 1,
																		entity.getLook(1f).z * 1),
																RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
																.getX(),
														y,
														entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 1,
																				entity.getLook(1f).y * 1, entity.getLook(1f).z * 1),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ())))
										.getBlock() == LolaBlock.block) {
							world.setBlockState(new BlockPos(
									entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
											entity.getEyePosition(1f).add(entity.getLook(1f).x * 1, entity.getLook(1f).y * 1,
													entity.getLook(1f).z * 1),
											RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX(),
									y,
									entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
											entity.getEyePosition(1f).add(entity.getLook(1f).x * 1, entity.getLook(1f).y * 1,
													entity.getLook(1f).z * 1),
											RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ()),
									Blocks.CAVE_AIR.getDefaultState(), 3);
							world.setBlockState(
									new BlockPos(
											entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
													entity.getEyePosition(1f)
															.add(entity.getLook(1f).x * 1, entity.getLook(1f).y * 1, entity.getLook(1f).z * 1),
													RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX(),
											y - 1,
											entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
													entity.getEyePosition(1f).add(entity.getLook(1f).x * 1, entity.getLook(1f).y * 1,
															entity.getLook(1f).z * 1),
													RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ()),
									Blocks.CAVE_AIR.getDefaultState(), 3);
							world.playEvent(2001,
									new BlockPos(
											entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
													entity.getEyePosition(1f).add(entity.getLook(1f).x * 1, entity.getLook(1f).y * 1,
															entity.getLook(1f).z * 1),
													RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX(),
											y,
											entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
													entity.getEyePosition(1f).add(entity.getLook(1f).x * 1, entity.getLook(1f).y * 1,
															entity.getLook(1f).z * 1),
													RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ()),
									Block.getStateId(Blocks.STONE.getDefaultState()));
							world.playEvent(2001,
									new BlockPos(
											entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
													entity.getEyePosition(1f)
															.add(entity.getLook(1f).x * 1, entity.getLook(1f).y * 1, entity.getLook(1f).z * 1),
													RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX(),
											y - 1,
											entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
													entity.getEyePosition(1f).add(entity.getLook(1f).x * 1, entity.getLook(1f).y * 1,
															entity.getLook(1f).z * 1),
													RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ()),
									Block.getStateId(Blocks.STONE.getDefaultState()));
						}
					}
				}
				MinecraftForge.EVENT_BUS.unregister(this);
			}
		}.start(world, (int) 1);
		if (Math.random() < 0.002) {
			if (Math.random() < 0.2) {
				if (Math.random() < 0.2) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "kaivos1"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x - 2, y, z - 2),
									new PlacementSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.4) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "kaivos1"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x - 2, y, z - 2), new PlacementSettings()
									.setRotation(Rotation.CLOCKWISE_90).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.6) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "kaivos1"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x - 2, y, z - 2), new PlacementSettings()
									.setRotation(Rotation.CLOCKWISE_180).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.8) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "kaivos1"));
						if (template != null) {
							template.func_237144_a_(
									(ServerWorld) world, new BlockPos(x - 2, y, z - 2), new PlacementSettings()
											.setRotation(Rotation.COUNTERCLOCKWISE_90).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "kaivos1"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x - 2, y, z - 2), new PlacementSettings()
									.setRotation(Rotation.NONE).setMirror(Mirror.FRONT_BACK).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				}
			} else if (Math.random() < 0.4) {
				if (Math.random() < 0.2) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "kaivos2"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x - 2, y, z - 2),
									new PlacementSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.4) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "kaivos2"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x - 2, y, z - 2), new PlacementSettings()
									.setRotation(Rotation.CLOCKWISE_90).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.6) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "kaivos2"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x - 2, y, z - 2), new PlacementSettings()
									.setRotation(Rotation.CLOCKWISE_180).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.8) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "kaivos2"));
						if (template != null) {
							template.func_237144_a_(
									(ServerWorld) world, new BlockPos(x - 2, y, z - 2), new PlacementSettings()
											.setRotation(Rotation.COUNTERCLOCKWISE_90).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "kaivos2"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x - 2, y, z - 2), new PlacementSettings()
									.setRotation(Rotation.NONE).setMirror(Mirror.FRONT_BACK).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				}
			} else if (Math.random() < 0.6) {
				if (Math.random() < 0.2) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "kaivos3"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x - 2, y, z - 2),
									new PlacementSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.4) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "kaivos3"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x - 2, y, z - 2), new PlacementSettings()
									.setRotation(Rotation.CLOCKWISE_90).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.6) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "kaivos3"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x - 2, y, z - 2), new PlacementSettings()
									.setRotation(Rotation.CLOCKWISE_180).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.8) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "kaivos3"));
						if (template != null) {
							template.func_237144_a_(
									(ServerWorld) world, new BlockPos(x - 2, y, z - 2), new PlacementSettings()
											.setRotation(Rotation.COUNTERCLOCKWISE_90).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "kaivos3"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x - 2, y, z - 2), new PlacementSettings()
									.setRotation(Rotation.NONE).setMirror(Mirror.FRONT_BACK).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				}
			} else if (Math.random() < 0.8) {
				if (Math.random() < 0.2) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "kaivos4"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x - 2, y, z - 2),
									new PlacementSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.4) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "kaivos4"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x - 2, y, z - 2), new PlacementSettings()
									.setRotation(Rotation.CLOCKWISE_90).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.6) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "kaivos4"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x - 2, y, z - 2), new PlacementSettings()
									.setRotation(Rotation.CLOCKWISE_180).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else if (Math.random() < 0.8) {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "kaivos4"));
						if (template != null) {
							template.func_237144_a_(
									(ServerWorld) world, new BlockPos(x - 2, y, z - 2), new PlacementSettings()
											.setRotation(Rotation.COUNTERCLOCKWISE_90).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				} else {
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "kaivos4"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x - 2, y, z - 2), new PlacementSettings()
									.setRotation(Rotation.NONE).setMirror(Mirror.FRONT_BACK).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
				}
			} else {
				world.playEvent(2001, new BlockPos(x, y - 1, z), Block.getStateId(Blocks.STONE.getDefaultState()));
				world.playEvent(2001, new BlockPos(x, y - 2, z), Block.getStateId(Blocks.STONE.getDefaultState()));
				world.playEvent(2001, new BlockPos(x, y - 3, z), Block.getStateId(Blocks.STONE.getDefaultState()));
			}
		}
	}
}

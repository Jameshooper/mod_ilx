package net.mcreator.modilx.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.common.MinecraftForge;

import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.world.Explosion;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;
import net.minecraft.block.Blocks;

import net.mcreator.modilx.block.MegatntBlock;
import net.mcreator.modilx.block.LolaBlock;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class MeggaProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure Megga!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure Megga!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure Megga!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure Megga!");
			return;
		}
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure Megga!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		Entity entity = (Entity) dependencies.get("entity");
		if (((entity instanceof LivingEntity) ? ((LivingEntity) entity).getHeldItemMainhand() : ItemStack.EMPTY).getItem() == Items.FLINT_AND_STEEL) {
			if (world instanceof World && !world.isRemote()) {
				((World) world).playSound(null, new BlockPos(x, y, z),
						(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:nuke")),
						SoundCategory.NEUTRAL, (float) 7, (float) 1);
			} else {
				((World) world).playSound(x, y, z,
						(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:nuke")),
						SoundCategory.NEUTRAL, (float) 7, (float) 1, false);
			}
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
					world.setBlockState(new BlockPos(x, y, z), LolaBlock.block.getDefaultState(), 3);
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
							world.setBlockState(new BlockPos(x, y, z), MegatntBlock.block.getDefaultState(), 3);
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
									world.setBlockState(new BlockPos(x, y, z), LolaBlock.block.getDefaultState(), 3);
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
											world.setBlockState(new BlockPos(x, y, z), MegatntBlock.block.getDefaultState(), 3);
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
													world.setBlockState(new BlockPos(x, y, z), LolaBlock.block.getDefaultState(), 3);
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
															world.setBlockState(new BlockPos(x, y, z), MegatntBlock.block.getDefaultState(), 3);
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
																	world.setBlockState(new BlockPos(x, y, z), LolaBlock.block.getDefaultState(), 3);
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
																			world.setBlockState(new BlockPos(x, y, z),
																					MegatntBlock.block.getDefaultState(), 3);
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
																					world.setBlockState(new BlockPos(x, y, z),
																							LolaBlock.block.getDefaultState(), 3);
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
																							world.setBlockState(new BlockPos(x, y, z),
																									MegatntBlock.block.getDefaultState(), 3);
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
																									world.setBlockState(new BlockPos(x, y, z),
																											Blocks.CAVE_AIR.getDefaultState(), 3);
																									MinecraftForge.EVENT_BUS.unregister(this);
																								}
																							}.start(world, (int) 10);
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
																									for (int index0 = 0; index0 < (int) (5); index0++) {
																										new Object() {
																											private int ticks = 0;
																											private float waitTicks;
																											private IWorld world;

																											public void start(IWorld world,
																													int waitTicks) {
																												this.waitTicks = waitTicks;
																												MinecraftForge.EVENT_BUS
																														.register(this);
																												this.world = world;
																											}

																											@SubscribeEvent
																											public void tick(
																													TickEvent.ServerTickEvent event) {
																												if (event.phase == TickEvent.Phase.END) {
																													this.ticks += 1;
																													if (this.ticks >= this.waitTicks)
																														run();
																												}
																											}

																											private void run() {
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null,
																															(int) (x + Math.random()
																																	* 10),
																															(int) y, (int) z,
																															(float) 30,
																															Explosion.Mode.BREAK);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null, (int) x, (int) y,
																															(int) (z + Math.random()
																																	* 10),
																															(float) 30,
																															Explosion.Mode.BREAK);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null,
																															(int) (x + Math.random()
																																	* 10),
																															(int) y, (int) z,
																															(float) 30,
																															Explosion.Mode.BREAK);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null, (int) x, (int) y,
																															(int) (z + Math.random()
																																	* 10),
																															(float) 30,
																															Explosion.Mode.BREAK);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null,
																															(int) (x + Math.random()
																																	* 10),
																															(int) y,
																															(int) (z + Math.random()
																																	* 10),
																															(float) 30,
																															Explosion.Mode.BREAK);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null,
																															(int) (x + Math.random()
																																	* 10),
																															(int) y,
																															(int) (z + Math.random()
																																	* 10),
																															(float) 30,
																															Explosion.Mode.BREAK);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null,
																															(int) (x - Math.random()
																																	* 10),
																															(int) y, (int) z,
																															(float) 30,
																															Explosion.Mode.BREAK);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null, (int) x, (int) y,
																															(int) (z - Math.random()
																																	* 10),
																															(float) 30,
																															Explosion.Mode.BREAK);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null,
																															(int) (x - Math.random()
																																	* 10),
																															(int) y, (int) z,
																															(float) 30,
																															Explosion.Mode.BREAK);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null, (int) x, (int) y,
																															(int) (z - Math.random()
																																	* 10),
																															(float) 30,
																															Explosion.Mode.BREAK);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null,
																															(int) (x - Math.random()
																																	* 10),
																															(int) y,
																															(int) (z - Math.random()
																																	* 10),
																															(float) 30,
																															Explosion.Mode.BREAK);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null,
																															(int) (x - Math.random()
																																	* 10),
																															(int) y,
																															(int) (z - Math.random()
																																	* 10),
																															(float) 30,
																															Explosion.Mode.BREAK);
																												}
																												MinecraftForge.EVENT_BUS
																														.unregister(this);
																											}
																										}.start(world, (int) 10);
																										new Object() {
																											private int ticks = 0;
																											private float waitTicks;
																											private IWorld world;

																											public void start(IWorld world,
																													int waitTicks) {
																												this.waitTicks = waitTicks;
																												MinecraftForge.EVENT_BUS
																														.register(this);
																												this.world = world;
																											}

																											@SubscribeEvent
																											public void tick(
																													TickEvent.ServerTickEvent event) {
																												if (event.phase == TickEvent.Phase.END) {
																													this.ticks += 1;
																													if (this.ticks >= this.waitTicks)
																														run();
																												}
																											}

																											private void run() {
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null,
																															(int) (x + Math.random()
																																	* 10),
																															(int) (y - Math.random()
																																	* 10),
																															(int) z, (float) 30,
																															Explosion.Mode.BREAK);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null, (int) x, (int) y,
																															(int) (z + Math.random()
																																	* 10),
																															(float) 30,
																															Explosion.Mode.BREAK);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null,
																															(int) (x + Math.random()
																																	* 10),
																															(int) (y - Math.random()
																																	* 10),
																															(int) z, (float) 30,
																															Explosion.Mode.BREAK);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null, (int) x, (int) y,
																															(int) (z + Math.random()
																																	* 10),
																															(float) 30,
																															Explosion.Mode.BREAK);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null,
																															(int) (x + Math.random()
																																	* 10),
																															(int) (y - Math.random()
																																	* 10),
																															(int) (z + Math.random()
																																	* 10),
																															(float) 30,
																															Explosion.Mode.BREAK);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null,
																															(int) (x + Math.random()
																																	* 10),
																															(int) (y - Math.random()
																																	* 10),
																															(int) (z + Math.random()
																																	* 10),
																															(float) 30,
																															Explosion.Mode.BREAK);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null,
																															(int) (x - Math.random()
																																	* 10),
																															(int) (y - Math.random()
																																	* 10),
																															(int) z, (float) 30,
																															Explosion.Mode.BREAK);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null, (int) x, (int) y,
																															(int) (z - Math.random()
																																	* 10),
																															(float) 30,
																															Explosion.Mode.BREAK);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null,
																															(int) (x - Math.random()
																																	* 10),
																															(int) (y - Math.random()
																																	* 10),
																															(int) z, (float) 30,
																															Explosion.Mode.BREAK);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null, (int) x, (int) y,
																															(int) (z - Math.random()
																																	* 10),
																															(float) 30,
																															Explosion.Mode.BREAK);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null,
																															(int) (x - Math.random()
																																	* 10),
																															(int) (y - Math.random()
																																	* 10),
																															(int) (z - Math.random()
																																	* 10),
																															(float) 30,
																															Explosion.Mode.BREAK);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null,
																															(int) (x - Math.random()
																																	* 10),
																															(int) (y - Math.random()
																																	* 10),
																															(int) (z - Math.random()
																																	* 10),
																															(float) 30,
																															Explosion.Mode.BREAK);
																												}
																												MinecraftForge.EVENT_BUS
																														.unregister(this);
																											}
																										}.start(world, (int) 10);
																									}
																									new Object() {
																										private int ticks = 0;
																										private float waitTicks;
																										private IWorld world;

																										public void start(IWorld world,
																												int waitTicks) {
																											this.waitTicks = waitTicks;
																											MinecraftForge.EVENT_BUS.register(this);
																											this.world = world;
																										}

																										@SubscribeEvent
																										public void tick(
																												TickEvent.ServerTickEvent event) {
																											if (event.phase == TickEvent.Phase.END) {
																												this.ticks += 1;
																												if (this.ticks >= this.waitTicks)
																													run();
																											}
																										}

																										private void run() {
																											for (int index1 = 0; index1 < (int) (5); index1++) {
																												new Object() {
																													private int ticks = 0;
																													private float waitTicks;
																													private IWorld world;

																													public void start(IWorld world,
																															int waitTicks) {
																														this.waitTicks = waitTicks;
																														MinecraftForge.EVENT_BUS
																																.register(this);
																														this.world = world;
																													}

																													@SubscribeEvent
																													public void tick(
																															TickEvent.ServerTickEvent event) {
																														if (event.phase == TickEvent.Phase.END) {
																															this.ticks += 1;
																															if (this.ticks >= this.waitTicks)
																																run();
																														}
																													}

																													private void run() {
																														if (world instanceof World
																																&& !((World) world).isRemote) {
																															((World) world)
																																	.createExplosion(
																																			null,
																																			(int) (x + Math
																																					.random()
																																					* 100),
																																			(int) y,
																																			(int) z,
																																			(float) 30,
																																			Explosion.Mode.BREAK);
																														}
																														if (world instanceof World
																																&& !((World) world).isRemote) {
																															((World) world)
																																	.createExplosion(
																																			null,
																																			(int) x,
																																			(int) y,
																																			(int) (z + Math
																																					.random()
																																					* 100),
																																			(float) 30,
																																			Explosion.Mode.BREAK);
																														}
																														if (world instanceof World
																																&& !((World) world).isRemote) {
																															((World) world)
																																	.createExplosion(
																																			null,
																																			(int) (x + Math
																																					.random()
																																					* 100),
																																			(int) y,
																																			(int) z,
																																			(float) 30,
																																			Explosion.Mode.BREAK);
																														}
																														if (world instanceof World
																																&& !((World) world).isRemote) {
																															((World) world)
																																	.createExplosion(
																																			null,
																																			(int) x,
																																			(int) y,
																																			(int) (z + Math
																																					.random()
																																					* 100),
																																			(float) 30,
																																			Explosion.Mode.BREAK);
																														}
																														if (world instanceof World
																																&& !((World) world).isRemote) {
																															((World) world)
																																	.createExplosion(
																																			null,
																																			(int) (x + Math
																																					.random()
																																					* 100),
																																			(int) y,
																																			(int) (z + Math
																																					.random()
																																					* 100),
																																			(float) 30,
																																			Explosion.Mode.BREAK);
																														}
																														if (world instanceof World
																																&& !((World) world).isRemote) {
																															((World) world)
																																	.createExplosion(
																																			null,
																																			(int) (x + Math
																																					.random()
																																					* 100),
																																			(int) y,
																																			(int) (z + Math
																																					.random()
																																					* 100),
																																			(float) 30,
																																			Explosion.Mode.BREAK);
																														}
																														if (world instanceof World
																																&& !((World) world).isRemote) {
																															((World) world)
																																	.createExplosion(
																																			null,
																																			(int) (x - Math
																																					.random()
																																					* 100),
																																			(int) y,
																																			(int) z,
																																			(float) 30,
																																			Explosion.Mode.BREAK);
																														}
																														if (world instanceof World
																																&& !((World) world).isRemote) {
																															((World) world)
																																	.createExplosion(
																																			null,
																																			(int) x,
																																			(int) y,
																																			(int) (z - Math
																																					.random()
																																					* 100),
																																			(float) 30,
																																			Explosion.Mode.BREAK);
																														}
																														if (world instanceof World
																																&& !((World) world).isRemote) {
																															((World) world)
																																	.createExplosion(
																																			null,
																																			(int) (x - Math
																																					.random()
																																					* 100),
																																			(int) y,
																																			(int) z,
																																			(float) 30,
																																			Explosion.Mode.BREAK);
																														}
																														if (world instanceof World
																																&& !((World) world).isRemote) {
																															((World) world)
																																	.createExplosion(
																																			null,
																																			(int) x,
																																			(int) y,
																																			(int) (z - Math
																																					.random()
																																					* 100),
																																			(float) 30,
																																			Explosion.Mode.BREAK);
																														}
																														if (world instanceof World
																																&& !((World) world).isRemote) {
																															((World) world)
																																	.createExplosion(
																																			null,
																																			(int) (x - Math
																																					.random()
																																					* 100),
																																			(int) y,
																																			(int) (z - Math
																																					.random()
																																					* 100),
																																			(float) 30,
																																			Explosion.Mode.BREAK);
																														}
																														if (world instanceof World
																																&& !((World) world).isRemote) {
																															((World) world)
																																	.createExplosion(
																																			null,
																																			(int) (x - Math
																																					.random()
																																					* 100),
																																			(int) y,
																																			(int) (z - Math
																																					.random()
																																					* 100),
																																			(float) 30,
																																			Explosion.Mode.BREAK);
																														}
																														MinecraftForge.EVENT_BUS
																																.unregister(this);
																													}
																												}.start(world, (int) 10);
																											}
																											MinecraftForge.EVENT_BUS.unregister(this);
																										}
																									}.start(world, (int) 50);
																									MinecraftForge.EVENT_BUS.unregister(this);
																								}
																							}.start(world, (int) 1);
																							MinecraftForge.EVENT_BUS.unregister(this);
																						}
																					}.start(world, (int) 10);
																					MinecraftForge.EVENT_BUS.unregister(this);
																				}
																			}.start(world, (int) 10);
																			MinecraftForge.EVENT_BUS.unregister(this);
																		}
																	}.start(world, (int) 10);
																	MinecraftForge.EVENT_BUS.unregister(this);
																}
															}.start(world, (int) 10);
															MinecraftForge.EVENT_BUS.unregister(this);
														}
													}.start(world, (int) 10);
													MinecraftForge.EVENT_BUS.unregister(this);
												}
											}.start(world, (int) 10);
											MinecraftForge.EVENT_BUS.unregister(this);
										}
									}.start(world, (int) 10);
									MinecraftForge.EVENT_BUS.unregister(this);
								}
							}.start(world, (int) 10);
							MinecraftForge.EVENT_BUS.unregister(this);
						}
					}.start(world, (int) 10);
					MinecraftForge.EVENT_BUS.unregister(this);
				}
			}.start(world, (int) 10);
		}
	}
}

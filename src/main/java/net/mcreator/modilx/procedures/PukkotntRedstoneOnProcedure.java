package net.mcreator.modilx.procedures;

import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.common.MinecraftForge;

import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.world.Explosion;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Blocks;

import net.mcreator.modilx.block.LolaBlock;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class PukkotntRedstoneOnProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure PukkotntRedstoneOn!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure PukkotntRedstoneOn!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure PukkotntRedstoneOn!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure PukkotntRedstoneOn!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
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
				world.setBlockState(new BlockPos(x, y, z), Blocks.REDSTONE_BLOCK.getDefaultState(), 3);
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
								world.setBlockState(new BlockPos(x, y, z), Blocks.REDSTONE_BLOCK.getDefaultState(), 3);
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
												world.setBlockState(new BlockPos(x, y, z), Blocks.REDSTONE_BLOCK.getDefaultState(), 3);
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
																world.setBlockState(new BlockPos(x, y, z), Blocks.AIR.getDefaultState(), 3);
																if (world instanceof World && !((World) world).isRemote) {
																	((World) world).createExplosion(null, (int) x, (int) y, (int) z, (float) 80,
																			Explosion.Mode.DESTROY);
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
																		if (world instanceof World && !((World) world).isRemote) {
																			((World) world).createExplosion(null, (int) x, (int) (y - 5), (int) z,
																					(float) 70, Explosion.Mode.DESTROY);
																		}
																		if (world instanceof World && !((World) world).isRemote) {
																			((World) world).createExplosion(null, (int) x, (int) (y - 10), (int) z,
																					(float) 70, Explosion.Mode.DESTROY);
																		}
																		if (world instanceof World && !((World) world).isRemote) {
																			((World) world).createExplosion(null, (int) x, (int) (y - 15), (int) z,
																					(float) 70, Explosion.Mode.DESTROY);
																		}
																		if (world instanceof World && !((World) world).isRemote) {
																			((World) world).createExplosion(null, (int) x, (int) (y - 20), (int) z,
																					(float) 70, Explosion.Mode.DESTROY);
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
																				if (world instanceof World && !((World) world).isRemote) {
																					((World) world).createExplosion(null, (int) x, (int) (y - 25),
																							(int) z, (float) 60, Explosion.Mode.DESTROY);
																				}
																				if (world instanceof World && !((World) world).isRemote) {
																					((World) world).createExplosion(null, (int) x, (int) (y - 30),
																							(int) z, (float) 60, Explosion.Mode.DESTROY);
																				}
																				if (world instanceof World && !((World) world).isRemote) {
																					((World) world).createExplosion(null, (int) x, (int) (y - 35),
																							(int) z, (float) 50, Explosion.Mode.DESTROY);
																				}
																				if (world instanceof World && !((World) world).isRemote) {
																					((World) world).createExplosion(null, (int) x, (int) (y - 40),
																							(int) z, (float) 50, Explosion.Mode.DESTROY);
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
																						if (world instanceof World && !((World) world).isRemote) {
																							((World) world).createExplosion(null, (int) x,
																									(int) (y - 45), (int) z, (float) 40,
																									Explosion.Mode.DESTROY);
																						}
																						if (world instanceof World && !((World) world).isRemote) {
																							((World) world).createExplosion(null, (int) x,
																									(int) (y - 50), (int) z, (float) 40,
																									Explosion.Mode.DESTROY);
																						}
																						if (world instanceof World && !((World) world).isRemote) {
																							((World) world).createExplosion(null, (int) x,
																									(int) (y - 55), (int) z, (float) 30,
																									Explosion.Mode.DESTROY);
																						}
																						if (world instanceof World && !((World) world).isRemote) {
																							((World) world).createExplosion(null, (int) x,
																									(int) (y - 60), (int) z, (float) 30,
																									Explosion.Mode.DESTROY);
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
																								if (world instanceof World
																										&& !((World) world).isRemote) {
																									((World) world).createExplosion(null, (int) x,
																											(int) (y - 64), (int) z, (float) 30,
																											Explosion.Mode.DESTROY);
																								}
																								if (world instanceof World
																										&& !((World) world).isRemote) {
																									((World) world).createExplosion(null, (int) x,
																											(int) (y - 70), (int) z, (float) 30,
																											Explosion.Mode.DESTROY);
																								}
																								if (world instanceof World
																										&& !((World) world).isRemote) {
																									((World) world).createExplosion(null, (int) x,
																											(int) (y - 75), (int) z, (float) 20,
																											Explosion.Mode.DESTROY);
																								}
																								if (world instanceof World
																										&& !((World) world).isRemote) {
																									((World) world).createExplosion(null, (int) x,
																											(int) (y - 80), (int) z, (float) 20,
																											Explosion.Mode.DESTROY);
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
																											((World) world).createExplosion(null,
																													(int) x, (int) (y - 64), (int) z,
																													(float) 20,
																													Explosion.Mode.DESTROY);
																										}
																										if (world instanceof World
																												&& !((World) world).isRemote) {
																											((World) world).createExplosion(null,
																													(int) x, (int) (y - 70), (int) z,
																													(float) 10,
																													Explosion.Mode.DESTROY);
																										}
																										if (world instanceof World
																												&& !((World) world).isRemote) {
																											((World) world).createExplosion(null,
																													(int) x, (int) (y - 75), (int) z,
																													(float) 10,
																													Explosion.Mode.DESTROY);
																										}
																										if (world instanceof World
																												&& !((World) world).isRemote) {
																											((World) world).createExplosion(null,
																													(int) x, (int) (y - 80), (int) z,
																													(float) 8,
																													Explosion.Mode.DESTROY);
																										}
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
																															null, (int) x,
																															(int) (y - 90), (int) z,
																															(float) 20,
																															Explosion.Mode.DESTROY);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null, (int) x,
																															(int) (y - 95), (int) z,
																															(float) 10,
																															Explosion.Mode.DESTROY);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null, (int) x,
																															(int) (y - 100), (int) z,
																															(float) 10,
																															Explosion.Mode.DESTROY);
																												}
																												if (world instanceof World
																														&& !((World) world).isRemote) {
																													((World) world).createExplosion(
																															null, (int) x,
																															(int) (y - 105), (int) z,
																															(float) 8,
																															Explosion.Mode.DESTROY);
																												}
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
																																			(int) x,
																																			(int) (y - 110),
																																			(int) z,
																																			(float) 5,
																																			Explosion.Mode.DESTROY);
																														}
																														if (world instanceof World
																																&& !((World) world).isRemote) {
																															((World) world)
																																	.createExplosion(
																																			null,
																																			(int) x,
																																			(int) (y - 115),
																																			(int) z,
																																			(float) 3,
																																			Explosion.Mode.DESTROY);
																														}
																														if (world instanceof World
																																&& !((World) world).isRemote) {
																															((World) world)
																																	.createExplosion(
																																			null,
																																			(int) x,
																																			(int) (y - 120),
																																			(int) z,
																																			(float) 2,
																																			Explosion.Mode.DESTROY);
																														}
																														if (world instanceof World
																																&& !((World) world).isRemote) {
																															((World) world)
																																	.createExplosion(
																																			null,
																																			(int) x,
																																			(int) (y - 125),
																																			(int) z,
																																			(float) 1,
																																			Explosion.Mode.DESTROY);
																														}
																														MinecraftForge.EVENT_BUS
																																.unregister(this);
																													}
																												}.start(world, (int) 4);
																												MinecraftForge.EVENT_BUS
																														.unregister(this);
																											}
																										}.start(world, (int) 4);
																										MinecraftForge.EVENT_BUS.unregister(this);
																									}
																								}.start(world, (int) 4);
																								MinecraftForge.EVENT_BUS.unregister(this);
																							}
																						}.start(world, (int) 4);
																						MinecraftForge.EVENT_BUS.unregister(this);
																					}
																				}.start(world, (int) 4);
																				MinecraftForge.EVENT_BUS.unregister(this);
																			}
																		}.start(world, (int) 4);
																		MinecraftForge.EVENT_BUS.unregister(this);
																	}
																}.start(world, (int) 4);
																MinecraftForge.EVENT_BUS.unregister(this);
															}
														}.start(world, (int) 5);
														MinecraftForge.EVENT_BUS.unregister(this);
													}
												}.start(world, (int) 5);
												MinecraftForge.EVENT_BUS.unregister(this);
											}
										}.start(world, (int) 5);
										MinecraftForge.EVENT_BUS.unregister(this);
									}
								}.start(world, (int) 5);
								MinecraftForge.EVENT_BUS.unregister(this);
							}
						}.start(world, (int) 5);
						MinecraftForge.EVENT_BUS.unregister(this);
					}
				}.start(world, (int) 5);
				MinecraftForge.EVENT_BUS.unregister(this);
			}
		}.start(world, (int) 5);
	}
}

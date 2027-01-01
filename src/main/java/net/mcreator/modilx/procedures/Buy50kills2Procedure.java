package net.mcreator.modilx.procedures;

import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.common.MinecraftForge;

import net.minecraft.world.IWorld;
import net.minecraft.potion.EffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.potion.NewkillPotionEffect;
import net.mcreator.modilx.potion.Newkill2PotionEffect;
import net.mcreator.modilx.potion.HelmetPotionEffect;
import net.mcreator.modilx.item.KillstreakItem;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class Buy50kills2Procedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure Buy50kills2!");
			return;
		}
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure Buy50kills2!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		Entity entity = (Entity) dependencies.get("entity");
		if (entity instanceof PlayerEntity)
			((PlayerEntity) entity).closeScreen();
		if (((entity instanceof LivingEntity) ? ((LivingEntity) entity).getHeldItemMainhand() : ItemStack.EMPTY).getItem() == KillstreakItem.block) {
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
					if (entity instanceof LivingEntity)
						((LivingEntity) entity).addPotionEffect(new EffectInstance(NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
					if (entity instanceof LivingEntity)
						((LivingEntity) entity).addPotionEffect(new EffectInstance(Newkill2PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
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
							if (entity instanceof LivingEntity)
								((LivingEntity) entity)
										.addPotionEffect(new EffectInstance(NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
							if (entity instanceof LivingEntity)
								((LivingEntity) entity)
										.addPotionEffect(new EffectInstance(Newkill2PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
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
									if (entity instanceof LivingEntity)
										((LivingEntity) entity)
												.addPotionEffect(new EffectInstance(NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
									if (entity instanceof LivingEntity)
										((LivingEntity) entity)
												.addPotionEffect(new EffectInstance(Newkill2PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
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
											if (entity instanceof LivingEntity)
												((LivingEntity) entity).addPotionEffect(
														new EffectInstance(NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
											if (entity instanceof LivingEntity)
												((LivingEntity) entity).addPotionEffect(
														new EffectInstance(Newkill2PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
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
													if (entity instanceof LivingEntity)
														((LivingEntity) entity).addPotionEffect(
																new EffectInstance(NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
													if (entity instanceof LivingEntity)
														((LivingEntity) entity).addPotionEffect(
																new EffectInstance(Newkill2PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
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
															if (entity instanceof LivingEntity)
																((LivingEntity) entity).addPotionEffect(new EffectInstance(NewkillPotionEffect.potion,
																		(int) 1, (int) 1, (false), (false)));
															if (entity instanceof LivingEntity)
																((LivingEntity) entity).addPotionEffect(new EffectInstance(
																		Newkill2PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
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
																	if (entity instanceof LivingEntity)
																		((LivingEntity) entity).addPotionEffect(new EffectInstance(
																				NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
																	if (entity instanceof LivingEntity)
																		((LivingEntity) entity).addPotionEffect(new EffectInstance(
																				Newkill2PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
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
																			if (entity instanceof LivingEntity)
																				((LivingEntity) entity).addPotionEffect(
																						new EffectInstance(NewkillPotionEffect.potion, (int) 1,
																								(int) 1, (false), (false)));
																			if (entity instanceof LivingEntity)
																				((LivingEntity) entity).addPotionEffect(
																						new EffectInstance(Newkill2PotionEffect.potion, (int) 1,
																								(int) 1, (false), (false)));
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
																					if (entity instanceof LivingEntity)
																						((LivingEntity) entity).addPotionEffect(
																								new EffectInstance(NewkillPotionEffect.potion,
																										(int) 1, (int) 1, (false), (false)));
																					if (entity instanceof LivingEntity)
																						((LivingEntity) entity).addPotionEffect(
																								new EffectInstance(Newkill2PotionEffect.potion,
																										(int) 1, (int) 1, (false), (false)));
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
																							if (entity instanceof LivingEntity)
																								((LivingEntity) entity).addPotionEffect(
																										new EffectInstance(NewkillPotionEffect.potion,
																												(int) 1, (int) 1, (false), (false)));
																							if (entity instanceof LivingEntity)
																								((LivingEntity) entity)
																										.addPotionEffect(new EffectInstance(
																												Newkill2PotionEffect.potion, (int) 1,
																												(int) 1, (false), (false)));
																							MinecraftForge.EVENT_BUS.unregister(this);
																						}
																					}.start(world, (int) 3);
																					MinecraftForge.EVENT_BUS.unregister(this);
																				}
																			}.start(world, (int) 3);
																			MinecraftForge.EVENT_BUS.unregister(this);
																		}
																	}.start(world, (int) 3);
																	MinecraftForge.EVENT_BUS.unregister(this);
																}
															}.start(world, (int) 3);
															MinecraftForge.EVENT_BUS.unregister(this);
														}
													}.start(world, (int) 3);
													MinecraftForge.EVENT_BUS.unregister(this);
												}
											}.start(world, (int) 3);
											MinecraftForge.EVENT_BUS.unregister(this);
										}
									}.start(world, (int) 3);
									MinecraftForge.EVENT_BUS.unregister(this);
								}
							}.start(world, (int) 3);
							MinecraftForge.EVENT_BUS.unregister(this);
						}
					}.start(world, (int) 3);
					MinecraftForge.EVENT_BUS.unregister(this);
				}
			}.start(world, (int) 3);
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
							if (entity instanceof LivingEntity)
								((LivingEntity) entity)
										.addPotionEffect(new EffectInstance(NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
							if (entity instanceof LivingEntity)
								((LivingEntity) entity)
										.addPotionEffect(new EffectInstance(Newkill2PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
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
									if (entity instanceof LivingEntity)
										((LivingEntity) entity)
												.addPotionEffect(new EffectInstance(NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
									if (entity instanceof LivingEntity)
										((LivingEntity) entity)
												.addPotionEffect(new EffectInstance(Newkill2PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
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
											if (entity instanceof LivingEntity)
												((LivingEntity) entity).addPotionEffect(
														new EffectInstance(NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
											if (entity instanceof LivingEntity)
												((LivingEntity) entity).addPotionEffect(
														new EffectInstance(Newkill2PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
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
													if (entity instanceof LivingEntity)
														((LivingEntity) entity).addPotionEffect(
																new EffectInstance(NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
													if (entity instanceof LivingEntity)
														((LivingEntity) entity).addPotionEffect(
																new EffectInstance(Newkill2PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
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
															if (entity instanceof LivingEntity)
																((LivingEntity) entity).addPotionEffect(new EffectInstance(NewkillPotionEffect.potion,
																		(int) 1, (int) 1, (false), (false)));
															if (entity instanceof LivingEntity)
																((LivingEntity) entity).addPotionEffect(new EffectInstance(
																		Newkill2PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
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
																	if (entity instanceof LivingEntity)
																		((LivingEntity) entity).addPotionEffect(new EffectInstance(
																				NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
																	if (entity instanceof LivingEntity)
																		((LivingEntity) entity).addPotionEffect(new EffectInstance(
																				Newkill2PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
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
																			if (entity instanceof LivingEntity)
																				((LivingEntity) entity).addPotionEffect(
																						new EffectInstance(NewkillPotionEffect.potion, (int) 1,
																								(int) 1, (false), (false)));
																			if (entity instanceof LivingEntity)
																				((LivingEntity) entity).addPotionEffect(
																						new EffectInstance(Newkill2PotionEffect.potion, (int) 1,
																								(int) 1, (false), (false)));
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
																					if (entity instanceof LivingEntity)
																						((LivingEntity) entity).addPotionEffect(
																								new EffectInstance(NewkillPotionEffect.potion,
																										(int) 1, (int) 1, (false), (false)));
																					if (entity instanceof LivingEntity)
																						((LivingEntity) entity).addPotionEffect(
																								new EffectInstance(Newkill2PotionEffect.potion,
																										(int) 1, (int) 1, (false), (false)));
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
																							if (entity instanceof LivingEntity)
																								((LivingEntity) entity).addPotionEffect(
																										new EffectInstance(NewkillPotionEffect.potion,
																												(int) 1, (int) 1, (false), (false)));
																							if (entity instanceof LivingEntity)
																								((LivingEntity) entity)
																										.addPotionEffect(new EffectInstance(
																												Newkill2PotionEffect.potion, (int) 1,
																												(int) 1, (false), (false)));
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
																									if (entity instanceof LivingEntity)
																										((LivingEntity) entity)
																												.addPotionEffect(new EffectInstance(
																														NewkillPotionEffect.potion,
																														(int) 1, (int) 1, (false),
																														(false)));
																									if (entity instanceof LivingEntity)
																										((LivingEntity) entity)
																												.addPotionEffect(new EffectInstance(
																														Newkill2PotionEffect.potion,
																														(int) 1, (int) 1, (false),
																														(false)));
																									MinecraftForge.EVENT_BUS.unregister(this);
																								}
																							}.start(world, (int) 3);
																							MinecraftForge.EVENT_BUS.unregister(this);
																						}
																					}.start(world, (int) 3);
																					MinecraftForge.EVENT_BUS.unregister(this);
																				}
																			}.start(world, (int) 3);
																			MinecraftForge.EVENT_BUS.unregister(this);
																		}
																	}.start(world, (int) 3);
																	MinecraftForge.EVENT_BUS.unregister(this);
																}
															}.start(world, (int) 3);
															MinecraftForge.EVENT_BUS.unregister(this);
														}
													}.start(world, (int) 3);
													MinecraftForge.EVENT_BUS.unregister(this);
												}
											}.start(world, (int) 3);
											MinecraftForge.EVENT_BUS.unregister(this);
										}
									}.start(world, (int) 3);
									MinecraftForge.EVENT_BUS.unregister(this);
								}
							}.start(world, (int) 3);
							MinecraftForge.EVENT_BUS.unregister(this);
						}
					}.start(world, (int) 3);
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
									if (entity instanceof LivingEntity)
										((LivingEntity) entity)
												.addPotionEffect(new EffectInstance(NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
									if (entity instanceof LivingEntity)
										((LivingEntity) entity)
												.addPotionEffect(new EffectInstance(Newkill2PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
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
											if (entity instanceof LivingEntity)
												((LivingEntity) entity).addPotionEffect(
														new EffectInstance(NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
											if (entity instanceof LivingEntity)
												((LivingEntity) entity).addPotionEffect(
														new EffectInstance(Newkill2PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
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
													if (entity instanceof LivingEntity)
														((LivingEntity) entity).addPotionEffect(
																new EffectInstance(NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
													if (entity instanceof LivingEntity)
														((LivingEntity) entity).addPotionEffect(
																new EffectInstance(Newkill2PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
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
															if (entity instanceof LivingEntity)
																((LivingEntity) entity).addPotionEffect(new EffectInstance(NewkillPotionEffect.potion,
																		(int) 1, (int) 1, (false), (false)));
															if (entity instanceof LivingEntity)
																((LivingEntity) entity).addPotionEffect(new EffectInstance(
																		Newkill2PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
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
																	if (entity instanceof LivingEntity)
																		((LivingEntity) entity).addPotionEffect(new EffectInstance(
																				NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
																	if (entity instanceof LivingEntity)
																		((LivingEntity) entity).addPotionEffect(new EffectInstance(
																				Newkill2PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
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
																			if (entity instanceof LivingEntity)
																				((LivingEntity) entity).addPotionEffect(
																						new EffectInstance(NewkillPotionEffect.potion, (int) 1,
																								(int) 1, (false), (false)));
																			if (entity instanceof LivingEntity)
																				((LivingEntity) entity).addPotionEffect(
																						new EffectInstance(Newkill2PotionEffect.potion, (int) 1,
																								(int) 1, (false), (false)));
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
																					if (entity instanceof LivingEntity)
																						((LivingEntity) entity).addPotionEffect(
																								new EffectInstance(NewkillPotionEffect.potion,
																										(int) 1, (int) 1, (false), (false)));
																					if (entity instanceof LivingEntity)
																						((LivingEntity) entity).addPotionEffect(
																								new EffectInstance(Newkill2PotionEffect.potion,
																										(int) 1, (int) 1, (false), (false)));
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
																							if (entity instanceof LivingEntity)
																								((LivingEntity) entity).addPotionEffect(
																										new EffectInstance(NewkillPotionEffect.potion,
																												(int) 1, (int) 1, (false), (false)));
																							if (entity instanceof LivingEntity)
																								((LivingEntity) entity)
																										.addPotionEffect(new EffectInstance(
																												Newkill2PotionEffect.potion, (int) 1,
																												(int) 1, (false), (false)));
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
																									if (entity instanceof LivingEntity)
																										((LivingEntity) entity)
																												.addPotionEffect(new EffectInstance(
																														HelmetPotionEffect.potion,
																														(int) 1, (int) 1, (false),
																														(false)));
																									if (entity instanceof LivingEntity)
																										((LivingEntity) entity)
																												.addPotionEffect(new EffectInstance(
																														Newkill2PotionEffect.potion,
																														(int) 1, (int) 1, (false),
																														(false)));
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
																											if (entity instanceof LivingEntity)
																												((LivingEntity) entity)
																														.addPotionEffect(
																																new EffectInstance(
																																		NewkillPotionEffect.potion,
																																		(int) 1,
																																		(int) 1,
																																		(false),
																																		(false)));
																											if (entity instanceof LivingEntity)
																												((LivingEntity) entity)
																														.addPotionEffect(
																																new EffectInstance(
																																		Newkill2PotionEffect.potion,
																																		(int) 1,
																																		(int) 1,
																																		(false),
																																		(false)));
																											MinecraftForge.EVENT_BUS.unregister(this);
																										}
																									}.start(world, (int) 3);
																									MinecraftForge.EVENT_BUS.unregister(this);
																								}
																							}.start(world, (int) 3);
																							MinecraftForge.EVENT_BUS.unregister(this);
																						}
																					}.start(world, (int) 3);
																					MinecraftForge.EVENT_BUS.unregister(this);
																				}
																			}.start(world, (int) 3);
																			MinecraftForge.EVENT_BUS.unregister(this);
																		}
																	}.start(world, (int) 3);
																	MinecraftForge.EVENT_BUS.unregister(this);
																}
															}.start(world, (int) 3);
															MinecraftForge.EVENT_BUS.unregister(this);
														}
													}.start(world, (int) 3);
													MinecraftForge.EVENT_BUS.unregister(this);
												}
											}.start(world, (int) 3);
											MinecraftForge.EVENT_BUS.unregister(this);
										}
									}.start(world, (int) 3);
									MinecraftForge.EVENT_BUS.unregister(this);
								}
							}.start(world, (int) 3);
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
											if (entity instanceof LivingEntity)
												((LivingEntity) entity).addPotionEffect(
														new EffectInstance(NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
											if (entity instanceof LivingEntity)
												((LivingEntity) entity).addPotionEffect(
														new EffectInstance(Newkill2PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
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
													if (entity instanceof LivingEntity)
														((LivingEntity) entity).addPotionEffect(
																new EffectInstance(NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
													if (entity instanceof LivingEntity)
														((LivingEntity) entity).addPotionEffect(
																new EffectInstance(Newkill2PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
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
															if (entity instanceof LivingEntity)
																((LivingEntity) entity).addPotionEffect(new EffectInstance(NewkillPotionEffect.potion,
																		(int) 1, (int) 1, (false), (false)));
															if (entity instanceof LivingEntity)
																((LivingEntity) entity).addPotionEffect(new EffectInstance(
																		Newkill2PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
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
																	if (entity instanceof LivingEntity)
																		((LivingEntity) entity).addPotionEffect(new EffectInstance(
																				NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
																	if (entity instanceof LivingEntity)
																		((LivingEntity) entity).addPotionEffect(new EffectInstance(
																				Newkill2PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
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
																			if (entity instanceof LivingEntity)
																				((LivingEntity) entity).addPotionEffect(
																						new EffectInstance(NewkillPotionEffect.potion, (int) 1,
																								(int) 1, (false), (false)));
																			if (entity instanceof LivingEntity)
																				((LivingEntity) entity).addPotionEffect(
																						new EffectInstance(Newkill2PotionEffect.potion, (int) 1,
																								(int) 1, (false), (false)));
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
																					if (entity instanceof LivingEntity)
																						((LivingEntity) entity).addPotionEffect(
																								new EffectInstance(NewkillPotionEffect.potion,
																										(int) 1, (int) 1, (false), (false)));
																					if (entity instanceof LivingEntity)
																						((LivingEntity) entity).addPotionEffect(
																								new EffectInstance(Newkill2PotionEffect.potion,
																										(int) 1, (int) 1, (false), (false)));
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
																							if (entity instanceof LivingEntity)
																								((LivingEntity) entity).addPotionEffect(
																										new EffectInstance(NewkillPotionEffect.potion,
																												(int) 1, (int) 1, (false), (false)));
																							if (entity instanceof LivingEntity)
																								((LivingEntity) entity)
																										.addPotionEffect(new EffectInstance(
																												Newkill2PotionEffect.potion, (int) 1,
																												(int) 1, (false), (false)));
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
																									if (entity instanceof LivingEntity)
																										((LivingEntity) entity)
																												.addPotionEffect(new EffectInstance(
																														NewkillPotionEffect.potion,
																														(int) 1, (int) 1, (false),
																														(false)));
																									if (entity instanceof LivingEntity)
																										((LivingEntity) entity)
																												.addPotionEffect(new EffectInstance(
																														Newkill2PotionEffect.potion,
																														(int) 1, (int) 1, (false),
																														(false)));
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
																											if (entity instanceof LivingEntity)
																												((LivingEntity) entity)
																														.addPotionEffect(
																																new EffectInstance(
																																		HelmetPotionEffect.potion,
																																		(int) 1,
																																		(int) 1,
																																		(false),
																																		(false)));
																											if (entity instanceof LivingEntity)
																												((LivingEntity) entity)
																														.addPotionEffect(
																																new EffectInstance(
																																		Newkill2PotionEffect.potion,
																																		(int) 1,
																																		(int) 1,
																																		(false),
																																		(false)));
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
																													if (entity instanceof LivingEntity)
																														((LivingEntity) entity)
																																.addPotionEffect(
																																		new EffectInstance(
																																				NewkillPotionEffect.potion,
																																				(int) 1,
																																				(int) 1,
																																				(false),
																																				(false)));
																													if (entity instanceof LivingEntity)
																														((LivingEntity) entity)
																																.addPotionEffect(
																																		new EffectInstance(
																																				Newkill2PotionEffect.potion,
																																				(int) 1,
																																				(int) 1,
																																				(false),
																																				(false)));
																													MinecraftForge.EVENT_BUS
																															.unregister(this);
																												}
																											}.start(world, (int) 3);
																											MinecraftForge.EVENT_BUS.unregister(this);
																										}
																									}.start(world, (int) 3);
																									MinecraftForge.EVENT_BUS.unregister(this);
																								}
																							}.start(world, (int) 3);
																							MinecraftForge.EVENT_BUS.unregister(this);
																						}
																					}.start(world, (int) 3);
																					MinecraftForge.EVENT_BUS.unregister(this);
																				}
																			}.start(world, (int) 3);
																			MinecraftForge.EVENT_BUS.unregister(this);
																		}
																	}.start(world, (int) 3);
																	MinecraftForge.EVENT_BUS.unregister(this);
																}
															}.start(world, (int) 3);
															MinecraftForge.EVENT_BUS.unregister(this);
														}
													}.start(world, (int) 3);
													MinecraftForge.EVENT_BUS.unregister(this);
												}
											}.start(world, (int) 3);
											MinecraftForge.EVENT_BUS.unregister(this);
										}
									}.start(world, (int) 3);
									MinecraftForge.EVENT_BUS.unregister(this);
								}
							}.start(world, (int) 27);
							MinecraftForge.EVENT_BUS.unregister(this);
						}
					}.start(world, (int) 27);
					MinecraftForge.EVENT_BUS.unregister(this);
				}
			}.start(world, (int) 27);
		}
	}
}

package net.mcreator.modilx.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.common.MinecraftForge;

import net.minecraft.world.server.ServerWorld;
import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.world.GameType;
import net.minecraft.world.Explosion;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.Effects;
import net.minecraft.potion.EffectInstance;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.effect.LightningBoltEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.Entity;
import net.minecraft.client.network.play.NetworkPlayerInfo;
import net.minecraft.client.entity.player.AbstractClientPlayerEntity;
import net.minecraft.client.Minecraft;

import net.mcreator.modilx.potion.StopPotionEffect;
import net.mcreator.modilx.potion.InvincibilityPotionEffect;
import net.mcreator.modilx.potion.HelmetPotionEffect;
import net.mcreator.modilx.potion.CounterpotionPotionEffect;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;
import java.util.HashMap;
import java.util.Collection;

public class OncountProcedure {
	@Mod.EventBusSubscriber
	private static class GlobalTrigger {
		@SubscribeEvent
		public static void onEntityAttacked(LivingHurtEvent event) {
			if (event != null && event.getEntity() != null) {
				Entity entity = event.getEntity();
				Entity sourceentity = event.getSource().getTrueSource();
				double i = entity.getPosX();
				double j = entity.getPosY();
				double k = entity.getPosZ();
				double amount = event.getAmount();
				World world = entity.world;
				Map<String, Object> dependencies = new HashMap<>();
				dependencies.put("x", i);
				dependencies.put("y", j);
				dependencies.put("z", k);
				dependencies.put("amount", amount);
				dependencies.put("world", world);
				dependencies.put("entity", entity);
				dependencies.put("sourceentity", sourceentity);
				dependencies.put("event", event);
				executeProcedure(dependencies);
			}
		}
	}

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure Oncount!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure Oncount!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure Oncount!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure Oncount!");
			return;
		}
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure Oncount!");
			return;
		}
		if (dependencies.get("sourceentity") == null) {
			if (!dependencies.containsKey("sourceentity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency sourceentity for procedure Oncount!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		Entity entity = (Entity) dependencies.get("entity");
		Entity sourceentity = (Entity) dependencies.get("sourceentity");
		if (entity.isAlive() && sourceentity.isAlive()) {
			if (new Object() {
				boolean check(Entity _entity) {
					if (_entity instanceof LivingEntity) {
						Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
						for (EffectInstance effect : effects) {
							if (effect.getPotion() == CounterpotionPotionEffect.potion)
								return true;
						}
					}
					return false;
				}
			}.check(entity)) {
				if (!(new Object() {
					public boolean checkGamemode(Entity _ent) {
						if (_ent instanceof ServerPlayerEntity) {
							return ((ServerPlayerEntity) _ent).interactionManager.getGameType() == GameType.CREATIVE;
						} else if (_ent instanceof PlayerEntity && _ent.world.isRemote()) {
							NetworkPlayerInfo _npi = Minecraft.getInstance().getConnection()
									.getPlayerInfo(((AbstractClientPlayerEntity) _ent).getGameProfile().getId());
							return _npi != null && _npi.getGameType() == GameType.CREATIVE;
						}
						return false;
					}
				}.checkGamemode(sourceentity))) {
					if (entity instanceof LivingEntity) {
						((LivingEntity) entity).removePotionEffect(CounterpotionPotionEffect.potion);
					}
					if (Math.random() < 0.4) {
						if (world instanceof World && !world.isRemote()) {
							((World) world).playSound(null, new BlockPos(x, y, z),
									(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:cat_laugh")),
									SoundCategory.NEUTRAL, (float) 1, (float) 1);
						} else {
							((World) world).playSound(x, y, z,
									(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:cat_laugh")),
									SoundCategory.NEUTRAL, (float) 1, (float) 1, false);
						}
						if (entity instanceof PlayerEntity) {
							((PlayerEntity) entity).abilities.disableDamage = (true);
							((PlayerEntity) entity).sendPlayerAbilities();
						}
						if (sourceentity instanceof LivingEntity)
							((LivingEntity) sourceentity)
									.addPotionEffect(new EffectInstance(StopPotionEffect.potion, (int) 100, (int) 1, (false), (false)));
						if (entity instanceof LivingEntity)
							((LivingEntity) entity)
									.addPotionEffect(new EffectInstance(StopPotionEffect.potion, (int) 100, (int) 1, (false), (false)));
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
								if (sourceentity instanceof LivingEntity)
									((LivingEntity) sourceentity)
											.addPotionEffect(new EffectInstance(Effects.MINING_FATIGUE, (int) 300, (int) 1, (false), (false)));
								if (sourceentity instanceof LivingEntity)
									((LivingEntity) sourceentity)
											.addPotionEffect(new EffectInstance(Effects.NAUSEA, (int) 300, (int) 1, (false), (false)));
								if (sourceentity instanceof LivingEntity)
									((LivingEntity) sourceentity)
											.addPotionEffect(new EffectInstance(Effects.SLOWNESS, (int) 300, (int) 1, (false), (false)));
								if (sourceentity instanceof LivingEntity)
									((LivingEntity) sourceentity)
											.addPotionEffect(new EffectInstance(Effects.BLINDNESS, (int) 300, (int) 1, (false), (false)));
								if (sourceentity instanceof LivingEntity)
									((LivingEntity) sourceentity)
											.addPotionEffect(new EffectInstance(Effects.POISON, (int) 300, (int) 1, (false), (false)));
								if (world instanceof ServerWorld) {
									LightningBoltEntity _ent = EntityType.LIGHTNING_BOLT.create((World) world);
									_ent.moveForced(Vector3d.copyCenteredHorizontally(
											new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ())));
									_ent.setEffectOnly(false);
									((World) world).addEntity(_ent);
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
										if (world instanceof ServerWorld) {
											LightningBoltEntity _ent = EntityType.LIGHTNING_BOLT.create((World) world);
											_ent.moveForced(Vector3d.copyCenteredHorizontally(
													new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ())));
											_ent.setEffectOnly(false);
											((World) world).addEntity(_ent);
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
												if (world instanceof ServerWorld) {
													LightningBoltEntity _ent = EntityType.LIGHTNING_BOLT.create((World) world);
													_ent.moveForced(Vector3d.copyCenteredHorizontally(
															new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ())));
													_ent.setEffectOnly(false);
													((World) world).addEntity(_ent);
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
														if (world instanceof ServerWorld) {
															LightningBoltEntity _ent = EntityType.LIGHTNING_BOLT.create((World) world);
															_ent.moveForced(Vector3d.copyCenteredHorizontally(new BlockPos(sourceentity.getPosX(),
																	sourceentity.getPosY(), sourceentity.getPosZ())));
															_ent.setEffectOnly(false);
															((World) world).addEntity(_ent);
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
																if (world instanceof ServerWorld) {
																	LightningBoltEntity _ent = EntityType.LIGHTNING_BOLT.create((World) world);
																	_ent.moveForced(Vector3d.copyCenteredHorizontally(new BlockPos(
																			sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ())));
																	_ent.setEffectOnly(false);
																	((World) world).addEntity(_ent);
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
																		if (world instanceof ServerWorld) {
																			LightningBoltEntity _ent = EntityType.LIGHTNING_BOLT
																					.create((World) world);
																			_ent.moveForced(Vector3d
																					.copyCenteredHorizontally(new BlockPos(sourceentity.getPosX(),
																							sourceentity.getPosY(), sourceentity.getPosZ())));
																			_ent.setEffectOnly(false);
																			((World) world).addEntity(_ent);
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
																				if (world instanceof ServerWorld) {
																					LightningBoltEntity _ent = EntityType.LIGHTNING_BOLT
																							.create((World) world);
																					_ent.moveForced(Vector3d.copyCenteredHorizontally(
																							new BlockPos(sourceentity.getPosX(),
																									sourceentity.getPosY(), sourceentity.getPosZ())));
																					_ent.setEffectOnly(false);
																					((World) world).addEntity(_ent);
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
																						if (world instanceof ServerWorld) {
																							LightningBoltEntity _ent = EntityType.LIGHTNING_BOLT
																									.create((World) world);
																							_ent.moveForced(Vector3d.copyCenteredHorizontally(
																									new BlockPos(sourceentity.getPosX(),
																											sourceentity.getPosY(),
																											sourceentity.getPosZ())));
																							_ent.setEffectOnly(false);
																							((World) world).addEntity(_ent);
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
																								if (world instanceof ServerWorld) {
																									LightningBoltEntity _ent = EntityType.LIGHTNING_BOLT
																											.create((World) world);
																									_ent.moveForced(Vector3d.copyCenteredHorizontally(
																											new BlockPos(sourceentity.getPosX(),
																													sourceentity.getPosY(),
																													sourceentity.getPosZ())));
																									_ent.setEffectOnly(false);
																									((World) world).addEntity(_ent);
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
																										if (!(new Object() {
																											public boolean checkGamemode(
																													Entity _ent) {
																												if (_ent instanceof ServerPlayerEntity) {
																													return ((ServerPlayerEntity) _ent).interactionManager
																															.getGameType() == GameType.CREATIVE;
																												} else if (_ent instanceof PlayerEntity
																														&& _ent.world.isRemote()) {
																													NetworkPlayerInfo _npi = Minecraft
																															.getInstance()
																															.getConnection()
																															.getPlayerInfo(
																																	((AbstractClientPlayerEntity) _ent)
																																			.getGameProfile()
																																			.getId());
																													return _npi != null && _npi
																															.getGameType() == GameType.CREATIVE;
																												}
																												return false;
																											}
																										}.checkGamemode(entity))) {
																											if (entity instanceof PlayerEntity) {
																												((PlayerEntity) entity).abilities.disableDamage = (false);
																												((PlayerEntity) entity)
																														.sendPlayerAbilities();
																											}
																										}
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
												MinecraftForge.EVENT_BUS.unregister(this);
											}
										}.start(world, (int) 5);
										MinecraftForge.EVENT_BUS.unregister(this);
									}
								}.start(world, (int) 5);
								MinecraftForge.EVENT_BUS.unregister(this);
							}
						}.start(world, (int) 69);
					} else if (Math.random() < 0.7) {
						if (world instanceof World && !world.isRemote()) {
							((World) world).playSound(null, new BlockPos(x, y, z),
									(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:nopee")),
									SoundCategory.NEUTRAL, (float) 3, (float) 1);
						} else {
							((World) world).playSound(x, y, z,
									(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:nopee")),
									SoundCategory.NEUTRAL, (float) 3, (float) 1, false);
						}
						if (entity instanceof PlayerEntity) {
							((PlayerEntity) entity).abilities.disableDamage = (true);
							((PlayerEntity) entity).sendPlayerAbilities();
						}
						if (entity instanceof LivingEntity)
							((LivingEntity) entity).addPotionEffect(new EffectInstance(StopPotionEffect.potion, (int) 60, (int) 1, (false), (false)));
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
								if (world instanceof World && !world.isRemote()) {
									((World) world)
											.playSound(null, new BlockPos(x, y, z),
													(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
															.getValue(new ResourceLocation("mod_ilx:sonic")),
													SoundCategory.NEUTRAL, (float) 3, (float) 1);
								} else {
									((World) world).playSound(x, y, z,
											(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
													.getValue(new ResourceLocation("mod_ilx:sonic")),
											SoundCategory.NEUTRAL, (float) 3, (float) 1, false);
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
											((World) world).createExplosion(null, (int) (entity.getPosX()), (int) (entity.getPosY()),
													(int) (entity.getPosZ()), (float) 10, Explosion.Mode.NONE);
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
													((World) world).createExplosion(null, (int) (entity.getPosX()), (int) (entity.getPosY()),
															(int) (entity.getPosZ()), (float) 10, Explosion.Mode.NONE);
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
															((World) world).createExplosion(null, (int) (entity.getPosX()), (int) (entity.getPosY()),
																	(int) (entity.getPosZ()), (float) 10, Explosion.Mode.NONE);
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
																if (!(new Object() {
																	public boolean checkGamemode(Entity _ent) {
																		if (_ent instanceof ServerPlayerEntity) {
																			return ((ServerPlayerEntity) _ent).interactionManager
																					.getGameType() == GameType.CREATIVE;
																		} else if (_ent instanceof PlayerEntity && _ent.world.isRemote()) {
																			NetworkPlayerInfo _npi = Minecraft.getInstance().getConnection()
																					.getPlayerInfo(((AbstractClientPlayerEntity) _ent)
																							.getGameProfile().getId());
																			return _npi != null && _npi.getGameType() == GameType.CREATIVE;
																		}
																		return false;
																	}
																}.checkGamemode(entity))) {
																	if (entity instanceof PlayerEntity) {
																		((PlayerEntity) entity).abilities.disableDamage = (false);
																		((PlayerEntity) entity).sendPlayerAbilities();
																	}
																}
																MinecraftForge.EVENT_BUS.unregister(this);
															}
														}.start(world, (int) 20);
														MinecraftForge.EVENT_BUS.unregister(this);
													}
												}.start(world, (int) 20);
												MinecraftForge.EVENT_BUS.unregister(this);
											}
										}.start(world, (int) 20);
										MinecraftForge.EVENT_BUS.unregister(this);
									}
								}.start(world, (int) 20);
								MinecraftForge.EVENT_BUS.unregister(this);
							}
						}.start(world, (int) 35);
					} else {
						if (world instanceof ServerWorld) {
							LightningBoltEntity _ent = EntityType.LIGHTNING_BOLT.create((World) world);
							_ent.moveForced(Vector3d.copyCenteredHorizontally(new BlockPos(entity.getPosX(), entity.getPosY(), entity.getPosZ())));
							_ent.setEffectOnly(true);
							((World) world).addEntity(_ent);
						}
						if (sourceentity instanceof LivingEntity)
							((LivingEntity) sourceentity)
									.addPotionEffect(new EffectInstance(StopPotionEffect.potion, (int) 60, (int) 1, (false), (false)));
						if (sourceentity instanceof LivingEntity)
							((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.WEAKNESS, (int) 60, (int) 1, (false), (false)));
						if (sourceentity instanceof LivingEntity)
							((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.BLINDNESS, (int) 60, (int) 1, (false), (false)));
						if (sourceentity instanceof LivingEntity)
							((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.NAUSEA, (int) 60, (int) 5, (false), (false)));
						if (entity instanceof LivingEntity)
							((LivingEntity) entity)
									.addPotionEffect(new EffectInstance(InvincibilityPotionEffect.potion, (int) 200, (int) 1, (true), (false)));
						if (entity instanceof LivingEntity)
							((LivingEntity) entity)
									.addPotionEffect(new EffectInstance(HelmetPotionEffect.potion, (int) 200, (int) 14, (true), (false)));
						if (entity instanceof LivingEntity)
							((LivingEntity) entity).addPotionEffect(new EffectInstance(Effects.STRENGTH, (int) 200, (int) 5, (true), (false)));
						if (entity instanceof LivingEntity)
							((LivingEntity) entity).addPotionEffect(new EffectInstance(Effects.REGENERATION, (int) 200, (int) 5, (true), (false)));
						if (world instanceof World && !world.isRemote()) {
							((World) world).playSound(null, new BlockPos(x, y, z),
									(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:flashbang")),
									SoundCategory.NEUTRAL, (float) 1, (float) 1);
						} else {
							((World) world).playSound(x, y, z,
									(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:flashbang")),
									SoundCategory.NEUTRAL, (float) 1, (float) 1, false);
						}
					}
				}
			}
		}
	}
}

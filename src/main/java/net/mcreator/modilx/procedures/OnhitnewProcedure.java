package net.mcreator.modilx.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.common.MinecraftForge;

import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.potion.EffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.world.CanstealkillsGameRule;
import net.mcreator.modilx.potion.NewkillPotionEffect;
import net.mcreator.modilx.potion.Newkill7PotionEffect;
import net.mcreator.modilx.potion.Newkill6PotionEffect;
import net.mcreator.modilx.potion.KillspamPotionEffect;
import net.mcreator.modilx.potion.Killsget5PotionEffect;
import net.mcreator.modilx.potion.KillsPotionEffect;
import net.mcreator.modilx.potion.HittedPotionEffect;
import net.mcreator.modilx.item.KillstreakItem;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;
import java.util.HashMap;
import java.util.Collection;

public class OnhitnewProcedure {
	@Mod.EventBusSubscriber
	private static class GlobalTrigger {
		@SubscribeEvent
		public static void onEntityAttacked(LivingAttackEvent event) {
			if (event != null && event.getEntity() != null) {
				Entity entity = event.getEntity();
				Entity sourceentity = event.getSource().getTrueSource();
				Entity immediatesourceentity = event.getSource().getImmediateSource();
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
				dependencies.put("immediatesourceentity", immediatesourceentity);
				dependencies.put("event", event);
				executeProcedure(dependencies);
			}
		}
	}

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure Onhitnew!");
			return;
		}
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure Onhitnew!");
			return;
		}
		if (dependencies.get("sourceentity") == null) {
			if (!dependencies.containsKey("sourceentity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency sourceentity for procedure Onhitnew!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		Entity entity = (Entity) dependencies.get("entity");
		Entity sourceentity = (Entity) dependencies.get("sourceentity");
		if (((sourceentity instanceof LivingEntity) ? ((LivingEntity) sourceentity).getHeldItemMainhand() : ItemStack.EMPTY)
				.getItem() == KillstreakItem.block && !(new Object() {
					boolean check(Entity _entity) {
						if (_entity instanceof LivingEntity) {
							Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
							for (EffectInstance effect : effects) {
								if (effect.getPotion() == HittedPotionEffect.potion)
									return true;
							}
						}
						return false;
					}
				}.check(entity)) && entity.isAlive()) {
			if (entity instanceof LivingEntity)
				((LivingEntity) entity).addPotionEffect(new EffectInstance(HittedPotionEffect.potion, (int) 81, (int) 1, (false), (false)));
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
					if (((sourceentity instanceof LivingEntity) ? ((LivingEntity) sourceentity).getHeldItemMainhand() : ItemStack.EMPTY)
							.getItem() == KillstreakItem.block && new Object() {
								boolean check(Entity _entity) {
									if (_entity instanceof LivingEntity) {
										Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
										for (EffectInstance effect : effects) {
											if (effect.getPotion() == HittedPotionEffect.potion)
												return true;
										}
									}
									return false;
								}
							}.check(entity) && !entity.isAlive()) {
						if (sourceentity instanceof LivingEntity)
							((LivingEntity) sourceentity)
									.addPotionEffect(new EffectInstance(Killsget5PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
						if (sourceentity instanceof LivingEntity)
							((LivingEntity) sourceentity)
									.addPotionEffect(new EffectInstance(Newkill6PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
						if (sourceentity instanceof LivingEntity)
							((LivingEntity) sourceentity)
									.addPotionEffect(new EffectInstance(NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
						if (sourceentity instanceof LivingEntity)
							((LivingEntity) sourceentity)
									.addPotionEffect(new EffectInstance(Newkill7PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
						if (world.getWorldInfo().getGameRulesInstance().getBoolean(CanstealkillsGameRule.gamerule)) {
							if (((sourceentity instanceof LivingEntity) ? ((LivingEntity) sourceentity).getHeldItemMainhand() : ItemStack.EMPTY)
									.getItem() == KillstreakItem.block && 9 < new Object() {
										int check(Entity _entity) {
											if (_entity instanceof LivingEntity) {
												Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
												for (EffectInstance effect : effects) {
													if (effect.getPotion() == KillsPotionEffect.potion)
														return effect.getAmplifier();
												}
											}
											return 0;
										}
									}.check(entity)) {
								if (sourceentity instanceof LivingEntity)
									((LivingEntity) sourceentity)
											.addPotionEffect(new EffectInstance(KillspamPotionEffect.potion, (int) (new Object() {
												int check(Entity _entity) {
													if (_entity instanceof LivingEntity) {
														Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
														for (EffectInstance effect : effects) {
															if (effect.getPotion() == KillsPotionEffect.potion)
																return effect.getAmplifier();
														}
													}
													return 0;
												}
											}.check(entity)), (int) 1, (false), (false)));
							}
						}
					} else {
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
								if (((sourceentity instanceof LivingEntity) ? ((LivingEntity) sourceentity).getHeldItemMainhand() : ItemStack.EMPTY)
										.getItem() == KillstreakItem.block && new Object() {
											boolean check(Entity _entity) {
												if (_entity instanceof LivingEntity) {
													Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
													for (EffectInstance effect : effects) {
														if (effect.getPotion() == HittedPotionEffect.potion)
															return true;
													}
												}
												return false;
											}
										}.check(entity) && !entity.isAlive()) {
									if (sourceentity instanceof LivingEntity)
										((LivingEntity) sourceentity).addPotionEffect(
												new EffectInstance(Killsget5PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
									if (sourceentity instanceof LivingEntity)
										((LivingEntity) sourceentity)
												.addPotionEffect(new EffectInstance(Newkill6PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
									if (sourceentity instanceof LivingEntity)
										((LivingEntity) sourceentity)
												.addPotionEffect(new EffectInstance(NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
									if (sourceentity instanceof LivingEntity)
										((LivingEntity) sourceentity)
												.addPotionEffect(new EffectInstance(Newkill7PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
									if (world.getWorldInfo().getGameRulesInstance().getBoolean(CanstealkillsGameRule.gamerule)) {
										if (((sourceentity instanceof LivingEntity)
												? ((LivingEntity) sourceentity).getHeldItemMainhand()
												: ItemStack.EMPTY).getItem() == KillstreakItem.block && 9 < new Object() {
													int check(Entity _entity) {
														if (_entity instanceof LivingEntity) {
															Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
															for (EffectInstance effect : effects) {
																if (effect.getPotion() == KillsPotionEffect.potion)
																	return effect.getAmplifier();
															}
														}
														return 0;
													}
												}.check(entity)) {
											if (sourceentity instanceof LivingEntity)
												((LivingEntity) sourceentity)
														.addPotionEffect(new EffectInstance(KillspamPotionEffect.potion, (int) (new Object() {
															int check(Entity _entity) {
																if (_entity instanceof LivingEntity) {
																	Collection<EffectInstance> effects = ((LivingEntity) _entity)
																			.getActivePotionEffects();
																	for (EffectInstance effect : effects) {
																		if (effect.getPotion() == KillsPotionEffect.potion)
																			return effect.getAmplifier();
																	}
																}
																return 0;
															}
														}.check(entity)), (int) 1, (false), (false)));
										}
									}
								} else {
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
											if (((sourceentity instanceof LivingEntity)
													? ((LivingEntity) sourceentity).getHeldItemMainhand()
													: ItemStack.EMPTY).getItem() == KillstreakItem.block && new Object() {
														boolean check(Entity _entity) {
															if (_entity instanceof LivingEntity) {
																Collection<EffectInstance> effects = ((LivingEntity) _entity)
																		.getActivePotionEffects();
																for (EffectInstance effect : effects) {
																	if (effect.getPotion() == HittedPotionEffect.potion)
																		return true;
																}
															}
															return false;
														}
													}.check(entity) && !entity.isAlive()) {
												if (sourceentity instanceof LivingEntity)
													((LivingEntity) sourceentity).addPotionEffect(
															new EffectInstance(Killsget5PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
												if (sourceentity instanceof LivingEntity)
													((LivingEntity) sourceentity).addPotionEffect(
															new EffectInstance(Newkill6PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
												if (sourceentity instanceof LivingEntity)
													((LivingEntity) sourceentity).addPotionEffect(
															new EffectInstance(NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
												if (sourceentity instanceof LivingEntity)
													((LivingEntity) sourceentity).addPotionEffect(
															new EffectInstance(Newkill7PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
												if (world.getWorldInfo().getGameRulesInstance().getBoolean(CanstealkillsGameRule.gamerule)) {
													if (((sourceentity instanceof LivingEntity)
															? ((LivingEntity) sourceentity).getHeldItemMainhand()
															: ItemStack.EMPTY).getItem() == KillstreakItem.block && 9 < new Object() {
																int check(Entity _entity) {
																	if (_entity instanceof LivingEntity) {
																		Collection<EffectInstance> effects = ((LivingEntity) _entity)
																				.getActivePotionEffects();
																		for (EffectInstance effect : effects) {
																			if (effect.getPotion() == KillsPotionEffect.potion)
																				return effect.getAmplifier();
																		}
																	}
																	return 0;
																}
															}.check(entity)) {
														if (sourceentity instanceof LivingEntity)
															((LivingEntity) sourceentity).addPotionEffect(
																	new EffectInstance(KillspamPotionEffect.potion, (int) (new Object() {
																		int check(Entity _entity) {
																			if (_entity instanceof LivingEntity) {
																				Collection<EffectInstance> effects = ((LivingEntity) _entity)
																						.getActivePotionEffects();
																				for (EffectInstance effect : effects) {
																					if (effect.getPotion() == KillsPotionEffect.potion)
																						return effect.getAmplifier();
																				}
																			}
																			return 0;
																		}
																	}.check(entity)), (int) 1, (false), (false)));
													}
												}
											} else {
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
														if (((sourceentity instanceof LivingEntity)
																? ((LivingEntity) sourceentity).getHeldItemMainhand()
																: ItemStack.EMPTY).getItem() == KillstreakItem.block && new Object() {
																	boolean check(Entity _entity) {
																		if (_entity instanceof LivingEntity) {
																			Collection<EffectInstance> effects = ((LivingEntity) _entity)
																					.getActivePotionEffects();
																			for (EffectInstance effect : effects) {
																				if (effect.getPotion() == HittedPotionEffect.potion)
																					return true;
																			}
																		}
																		return false;
																	}
																}.check(entity) && !entity.isAlive()) {
															if (sourceentity instanceof LivingEntity)
																((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(
																		Killsget5PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
															if (sourceentity instanceof LivingEntity)
																((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(
																		Newkill6PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
															if (sourceentity instanceof LivingEntity)
																((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(
																		NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
															if (sourceentity instanceof LivingEntity)
																((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(
																		Newkill7PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
															if (world.getWorldInfo().getGameRulesInstance()
																	.getBoolean(CanstealkillsGameRule.gamerule)) {
																if (((sourceentity instanceof LivingEntity)
																		? ((LivingEntity) sourceentity).getHeldItemMainhand()
																		: ItemStack.EMPTY).getItem() == KillstreakItem.block && 9 < new Object() {
																			int check(Entity _entity) {
																				if (_entity instanceof LivingEntity) {
																					Collection<EffectInstance> effects = ((LivingEntity) _entity)
																							.getActivePotionEffects();
																					for (EffectInstance effect : effects) {
																						if (effect.getPotion() == KillsPotionEffect.potion)
																							return effect.getAmplifier();
																					}
																				}
																				return 0;
																			}
																		}.check(entity)) {
																	if (sourceentity instanceof LivingEntity)
																		((LivingEntity) sourceentity).addPotionEffect(
																				new EffectInstance(KillspamPotionEffect.potion, (int) (new Object() {
																					int check(Entity _entity) {
																						if (_entity instanceof LivingEntity) {
																							Collection<EffectInstance> effects = ((LivingEntity) _entity)
																									.getActivePotionEffects();
																							for (EffectInstance effect : effects) {
																								if (effect.getPotion() == KillsPotionEffect.potion)
																									return effect.getAmplifier();
																							}
																						}
																						return 0;
																					}
																				}.check(entity)), (int) 1, (false), (false)));
																}
															}
														} else {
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
																	if (((sourceentity instanceof LivingEntity)
																			? ((LivingEntity) sourceentity).getHeldItemMainhand()
																			: ItemStack.EMPTY).getItem() == KillstreakItem.block && new Object() {
																				boolean check(Entity _entity) {
																					if (_entity instanceof LivingEntity) {
																						Collection<EffectInstance> effects = ((LivingEntity) _entity)
																								.getActivePotionEffects();
																						for (EffectInstance effect : effects) {
																							if (effect.getPotion() == HittedPotionEffect.potion)
																								return true;
																						}
																					}
																					return false;
																				}
																			}.check(entity) && !entity.isAlive()) {
																		if (sourceentity instanceof LivingEntity)
																			((LivingEntity) sourceentity)
																					.addPotionEffect(new EffectInstance(Killsget5PotionEffect.potion,
																							(int) 1, (int) 1, (false), (false)));
																		if (sourceentity instanceof LivingEntity)
																			((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(
																					Newkill6PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
																		if (sourceentity instanceof LivingEntity)
																			((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(
																					NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
																		if (sourceentity instanceof LivingEntity)
																			((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(
																					Newkill7PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
																		if (world.getWorldInfo().getGameRulesInstance()
																				.getBoolean(CanstealkillsGameRule.gamerule)) {
																			if (((sourceentity instanceof LivingEntity)
																					? ((LivingEntity) sourceentity).getHeldItemMainhand()
																					: ItemStack.EMPTY).getItem() == KillstreakItem.block
																					&& 9 < new Object() {
																						int check(Entity _entity) {
																							if (_entity instanceof LivingEntity) {
																								Collection<EffectInstance> effects = ((LivingEntity) _entity)
																										.getActivePotionEffects();
																								for (EffectInstance effect : effects) {
																									if (effect
																											.getPotion() == KillsPotionEffect.potion)
																										return effect.getAmplifier();
																								}
																							}
																							return 0;
																						}
																					}.check(entity)) {
																				if (sourceentity instanceof LivingEntity)
																					((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(
																							KillspamPotionEffect.potion, (int) (new Object() {
																								int check(Entity _entity) {
																									if (_entity instanceof LivingEntity) {
																										Collection<EffectInstance> effects = ((LivingEntity) _entity)
																												.getActivePotionEffects();
																										for (EffectInstance effect : effects) {
																											if (effect
																													.getPotion() == KillsPotionEffect.potion)
																												return effect.getAmplifier();
																										}
																									}
																									return 0;
																								}
																							}.check(entity)), (int) 1, (false), (false)));
																			}
																		}
																	} else {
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
																				if (((sourceentity instanceof LivingEntity)
																						? ((LivingEntity) sourceentity).getHeldItemMainhand()
																						: ItemStack.EMPTY).getItem() == KillstreakItem.block
																						&& new Object() {
																							boolean check(Entity _entity) {
																								if (_entity instanceof LivingEntity) {
																									Collection<EffectInstance> effects = ((LivingEntity) _entity)
																											.getActivePotionEffects();
																									for (EffectInstance effect : effects) {
																										if (effect
																												.getPotion() == HittedPotionEffect.potion)
																											return true;
																									}
																								}
																								return false;
																							}
																						}.check(entity) && !entity.isAlive()) {
																					if (sourceentity instanceof LivingEntity)
																						((LivingEntity) sourceentity).addPotionEffect(
																								new EffectInstance(Killsget5PotionEffect.potion,
																										(int) 1, (int) 1, (false), (false)));
																					if (sourceentity instanceof LivingEntity)
																						((LivingEntity) sourceentity).addPotionEffect(
																								new EffectInstance(Newkill6PotionEffect.potion,
																										(int) 1, (int) 1, (false), (false)));
																					if (sourceentity instanceof LivingEntity)
																						((LivingEntity) sourceentity).addPotionEffect(
																								new EffectInstance(NewkillPotionEffect.potion,
																										(int) 1, (int) 1, (false), (false)));
																					if (sourceentity instanceof LivingEntity)
																						((LivingEntity) sourceentity).addPotionEffect(
																								new EffectInstance(Newkill7PotionEffect.potion,
																										(int) 1, (int) 1, (false), (false)));
																					if (world.getWorldInfo().getGameRulesInstance()
																							.getBoolean(CanstealkillsGameRule.gamerule)) {
																						if (((sourceentity instanceof LivingEntity)
																								? ((LivingEntity) sourceentity).getHeldItemMainhand()
																								: ItemStack.EMPTY).getItem() == KillstreakItem.block
																								&& 9 < new Object() {
																									int check(Entity _entity) {
																										if (_entity instanceof LivingEntity) {
																											Collection<EffectInstance> effects = ((LivingEntity) _entity)
																													.getActivePotionEffects();
																											for (EffectInstance effect : effects) {
																												if (effect
																														.getPotion() == KillsPotionEffect.potion)
																													return effect.getAmplifier();
																											}
																										}
																										return 0;
																									}
																								}.check(entity)) {
																							if (sourceentity instanceof LivingEntity)
																								((LivingEntity) sourceentity)
																										.addPotionEffect(new EffectInstance(
																												KillspamPotionEffect.potion,
																												(int) (new Object() {
																													int check(Entity _entity) {
																														if (_entity instanceof LivingEntity) {
																															Collection<EffectInstance> effects = ((LivingEntity) _entity)
																																	.getActivePotionEffects();
																															for (EffectInstance effect : effects) {
																																if (effect
																																		.getPotion() == KillsPotionEffect.potion)
																																	return effect
																																			.getAmplifier();
																															}
																														}
																														return 0;
																													}
																												}.check(entity)), (int) 1, (false),
																												(false)));
																						}
																					}
																				} else {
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
																							if (((sourceentity instanceof LivingEntity)
																									? ((LivingEntity) sourceentity)
																											.getHeldItemMainhand()
																									: ItemStack.EMPTY)
																									.getItem() == KillstreakItem.block
																									&& new Object() {
																										boolean check(Entity _entity) {
																											if (_entity instanceof LivingEntity) {
																												Collection<EffectInstance> effects = ((LivingEntity) _entity)
																														.getActivePotionEffects();
																												for (EffectInstance effect : effects) {
																													if (effect
																															.getPotion() == HittedPotionEffect.potion)
																														return true;
																												}
																											}
																											return false;
																										}
																									}.check(entity) && !entity.isAlive()) {
																								if (sourceentity instanceof LivingEntity)
																									((LivingEntity) sourceentity)
																											.addPotionEffect(new EffectInstance(
																													Killsget5PotionEffect.potion,
																													(int) 1, (int) 1, (false),
																													(false)));
																								if (sourceentity instanceof LivingEntity)
																									((LivingEntity) sourceentity)
																											.addPotionEffect(new EffectInstance(
																													Newkill6PotionEffect.potion,
																													(int) 1, (int) 1, (false),
																													(false)));
																								if (sourceentity instanceof LivingEntity)
																									((LivingEntity) sourceentity)
																											.addPotionEffect(new EffectInstance(
																													NewkillPotionEffect.potion,
																													(int) 1, (int) 1, (false),
																													(false)));
																								if (sourceentity instanceof LivingEntity)
																									((LivingEntity) sourceentity)
																											.addPotionEffect(new EffectInstance(
																													Newkill7PotionEffect.potion,
																													(int) 1, (int) 1, (false),
																													(false)));
																								if (world.getWorldInfo().getGameRulesInstance()
																										.getBoolean(CanstealkillsGameRule.gamerule)) {
																									if (((sourceentity instanceof LivingEntity)
																											? ((LivingEntity) sourceentity)
																													.getHeldItemMainhand()
																											: ItemStack.EMPTY)
																											.getItem() == KillstreakItem.block
																											&& 9 < new Object() {
																												int check(Entity _entity) {
																													if (_entity instanceof LivingEntity) {
																														Collection<EffectInstance> effects = ((LivingEntity) _entity)
																																.getActivePotionEffects();
																														for (EffectInstance effect : effects) {
																															if (effect
																																	.getPotion() == KillsPotionEffect.potion)
																																return effect
																																		.getAmplifier();
																														}
																													}
																													return 0;
																												}
																											}.check(entity)) {
																										if (sourceentity instanceof LivingEntity)
																											((LivingEntity) sourceentity)
																													.addPotionEffect(
																															new EffectInstance(
																																	KillspamPotionEffect.potion,
																																	(int) (new Object() {
																																		int check(
																																				Entity _entity) {
																																			if (_entity instanceof LivingEntity) {
																																				Collection<EffectInstance> effects = ((LivingEntity) _entity)
																																						.getActivePotionEffects();
																																				for (EffectInstance effect : effects) {
																																					if (effect
																																							.getPotion() == KillsPotionEffect.potion)
																																						return effect
																																								.getAmplifier();
																																				}
																																			}
																																			return 0;
																																		}
																																	}.check(entity)),
																																	(int) 1, (false),
																																	(false)));
																									}
																								}
																							} else {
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
																										if (((sourceentity instanceof LivingEntity)
																												? ((LivingEntity) sourceentity)
																														.getHeldItemMainhand()
																												: ItemStack.EMPTY)
																												.getItem() == KillstreakItem.block
																												&& new Object() {
																													boolean check(Entity _entity) {
																														if (_entity instanceof LivingEntity) {
																															Collection<EffectInstance> effects = ((LivingEntity) _entity)
																																	.getActivePotionEffects();
																															for (EffectInstance effect : effects) {
																																if (effect
																																		.getPotion() == HittedPotionEffect.potion)
																																	return true;
																															}
																														}
																														return false;
																													}
																												}.check(entity)
																												&& !entity.isAlive()) {
																											if (sourceentity instanceof LivingEntity)
																												((LivingEntity) sourceentity)
																														.addPotionEffect(
																																new EffectInstance(
																																		Killsget5PotionEffect.potion,
																																		(int) 1,
																																		(int) 1,
																																		(false),
																																		(false)));
																											if (sourceentity instanceof LivingEntity)
																												((LivingEntity) sourceentity)
																														.addPotionEffect(
																																new EffectInstance(
																																		Newkill6PotionEffect.potion,
																																		(int) 1,
																																		(int) 1,
																																		(false),
																																		(false)));
																											if (sourceentity instanceof LivingEntity)
																												((LivingEntity) sourceentity)
																														.addPotionEffect(
																																new EffectInstance(
																																		NewkillPotionEffect.potion,
																																		(int) 1,
																																		(int) 1,
																																		(false),
																																		(false)));
																											if (sourceentity instanceof LivingEntity)
																												((LivingEntity) sourceentity)
																														.addPotionEffect(
																																new EffectInstance(
																																		Newkill7PotionEffect.potion,
																																		(int) 1,
																																		(int) 1,
																																		(false),
																																		(false)));
																											if (world.getWorldInfo()
																													.getGameRulesInstance()
																													.getBoolean(
																															CanstealkillsGameRule.gamerule)) {
																												if (((sourceentity instanceof LivingEntity)
																														? ((LivingEntity) sourceentity)
																																.getHeldItemMainhand()
																														: ItemStack.EMPTY)
																														.getItem() == KillstreakItem.block
																														&& 9 < new Object() {
																															int check(
																																	Entity _entity) {
																																if (_entity instanceof LivingEntity) {
																																	Collection<EffectInstance> effects = ((LivingEntity) _entity)
																																			.getActivePotionEffects();
																																	for (EffectInstance effect : effects) {
																																		if (effect
																																				.getPotion() == KillsPotionEffect.potion)
																																			return effect
																																					.getAmplifier();
																																	}
																																}
																																return 0;
																															}
																														}.check(entity)) {
																													if (sourceentity instanceof LivingEntity)
																														((LivingEntity) sourceentity)
																																.addPotionEffect(
																																		new EffectInstance(
																																				KillspamPotionEffect.potion,
																																				(int) (new Object() {
																																					int check(
																																							Entity _entity) {
																																						if (_entity instanceof LivingEntity) {
																																							Collection<EffectInstance> effects = ((LivingEntity) _entity)
																																									.getActivePotionEffects();
																																							for (EffectInstance effect : effects) {
																																								if (effect
																																										.getPotion() == KillsPotionEffect.potion)
																																									return effect
																																											.getAmplifier();
																																							}
																																						}
																																						return 0;
																																					}
																																				}.check(entity)),
																																				(int) 1,
																																				(false),
																																				(false)));
																												}
																											}
																										}
																										MinecraftForge.EVENT_BUS.unregister(this);
																									}
																								}.start(world, (int) 10);
																							}
																							MinecraftForge.EVENT_BUS.unregister(this);
																						}
																					}.start(world, (int) 10);
																				}
																				MinecraftForge.EVENT_BUS.unregister(this);
																			}
																		}.start(world, (int) 10);
																	}
																	MinecraftForge.EVENT_BUS.unregister(this);
																}
															}.start(world, (int) 10);
														}
														MinecraftForge.EVENT_BUS.unregister(this);
													}
												}.start(world, (int) 10);
											}
											MinecraftForge.EVENT_BUS.unregister(this);
										}
									}.start(world, (int) 10);
								}
								MinecraftForge.EVENT_BUS.unregister(this);
							}
						}.start(world, (int) 10);
					}
					MinecraftForge.EVENT_BUS.unregister(this);
				}
			}.start(world, (int) 10);
		}
	}
}

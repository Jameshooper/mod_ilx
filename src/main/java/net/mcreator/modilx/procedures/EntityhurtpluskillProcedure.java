package net.mcreator.modilx.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.common.MinecraftForge;

import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.util.registry.Registry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.EffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.potion.SrkillsPotionEffect;
import net.mcreator.modilx.potion.Hitted2PotionEffect;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;
import java.util.HashMap;
import java.util.Collection;

public class EntityhurtpluskillProcedure {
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
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure Entityhurtpluskill!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure Entityhurtpluskill!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure Entityhurtpluskill!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure Entityhurtpluskill!");
			return;
		}
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure Entityhurtpluskill!");
			return;
		}
		if (dependencies.get("sourceentity") == null) {
			if (!dependencies.containsKey("sourceentity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency sourceentity for procedure Entityhurtpluskill!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		Entity entity = (Entity) dependencies.get("entity");
		Entity sourceentity = (Entity) dependencies.get("sourceentity");
		if (world.func_241828_r().getRegistry(Registry.BIOME_KEY).getKey(world.getBiome(new BlockPos(x, y, z))) != null
				&& world.func_241828_r().getRegistry(Registry.BIOME_KEY).getKey(world.getBiome(new BlockPos(x, y, z)))
						.equals(new ResourceLocation("mod_ilx:slaproyalebiome"))) {
			if (!(new Object() {
				boolean check(Entity _entity) {
					if (_entity instanceof LivingEntity) {
						Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
						for (EffectInstance effect : effects) {
							if (effect.getPotion() == Hitted2PotionEffect.potion)
								return true;
						}
					}
					return false;
				}
			}.check(entity))) {
				if (sourceentity instanceof PlayerEntity) {
					if (entity instanceof LivingEntity)
						((LivingEntity) entity).addPotionEffect(new EffectInstance(Hitted2PotionEffect.potion, (int) 60, (int) 1, (false), (false)));
				}
				if (!entity.isAlive()) {
					if (new Object() {
						boolean check(Entity _entity) {
							if (_entity instanceof LivingEntity) {
								Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
								for (EffectInstance effect : effects) {
									if (effect.getPotion() == SrkillsPotionEffect.potion)
										return true;
								}
							}
							return false;
						}
					}.check(sourceentity)) {
						if (sourceentity instanceof LivingEntity)
							((LivingEntity) sourceentity)
									.addPotionEffect(new EffectInstance(SrkillsPotionEffect.potion, (int) 999999, (int) (new Object() {
										int check(Entity _entity) {
											if (_entity instanceof LivingEntity) {
												Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
												for (EffectInstance effect : effects) {
													if (effect.getPotion() == SrkillsPotionEffect.potion)
														return effect.getAmplifier();
												}
											}
											return 0;
										}
									}.check(sourceentity) + 1), (false), (false)));
					} else {
						if (sourceentity instanceof LivingEntity)
							((LivingEntity) sourceentity)
									.addPotionEffect(new EffectInstance(SrkillsPotionEffect.potion, (int) 999999, (int) 1, (false), (false)));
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
							if (!entity.isAlive()) {
								if (new Object() {
									boolean check(Entity _entity) {
										if (_entity instanceof LivingEntity) {
											Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
											for (EffectInstance effect : effects) {
												if (effect.getPotion() == SrkillsPotionEffect.potion)
													return true;
											}
										}
										return false;
									}
								}.check(sourceentity)) {
									if (sourceentity instanceof LivingEntity)
										((LivingEntity) sourceentity)
												.addPotionEffect(new EffectInstance(SrkillsPotionEffect.potion, (int) 999999, (int) (new Object() {
													int check(Entity _entity) {
														if (_entity instanceof LivingEntity) {
															Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
															for (EffectInstance effect : effects) {
																if (effect.getPotion() == SrkillsPotionEffect.potion)
																	return effect.getAmplifier();
															}
														}
														return 0;
													}
												}.check(sourceentity) + 1), (false), (false)));
								} else {
									if (sourceentity instanceof LivingEntity)
										((LivingEntity) sourceentity).addPotionEffect(
												new EffectInstance(SrkillsPotionEffect.potion, (int) 999999, (int) 1, (false), (false)));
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
										if (!entity.isAlive()) {
											if (new Object() {
												boolean check(Entity _entity) {
													if (_entity instanceof LivingEntity) {
														Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
														for (EffectInstance effect : effects) {
															if (effect.getPotion() == SrkillsPotionEffect.potion)
																return true;
														}
													}
													return false;
												}
											}.check(sourceentity)) {
												if (sourceentity instanceof LivingEntity)
													((LivingEntity) sourceentity).addPotionEffect(
															new EffectInstance(SrkillsPotionEffect.potion, (int) 999999, (int) (new Object() {
																int check(Entity _entity) {
																	if (_entity instanceof LivingEntity) {
																		Collection<EffectInstance> effects = ((LivingEntity) _entity)
																				.getActivePotionEffects();
																		for (EffectInstance effect : effects) {
																			if (effect.getPotion() == SrkillsPotionEffect.potion)
																				return effect.getAmplifier();
																		}
																	}
																	return 0;
																}
															}.check(sourceentity) + 1), (false), (false)));
											} else {
												if (sourceentity instanceof LivingEntity)
													((LivingEntity) sourceentity).addPotionEffect(
															new EffectInstance(SrkillsPotionEffect.potion, (int) 999999, (int) 1, (false), (false)));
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
													if (!entity.isAlive()) {
														if (new Object() {
															boolean check(Entity _entity) {
																if (_entity instanceof LivingEntity) {
																	Collection<EffectInstance> effects = ((LivingEntity) _entity)
																			.getActivePotionEffects();
																	for (EffectInstance effect : effects) {
																		if (effect.getPotion() == SrkillsPotionEffect.potion)
																			return true;
																	}
																}
																return false;
															}
														}.check(sourceentity)) {
															if (sourceentity instanceof LivingEntity)
																((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(
																		SrkillsPotionEffect.potion, (int) 999999, (int) (new Object() {
																			int check(Entity _entity) {
																				if (_entity instanceof LivingEntity) {
																					Collection<EffectInstance> effects = ((LivingEntity) _entity)
																							.getActivePotionEffects();
																					for (EffectInstance effect : effects) {
																						if (effect.getPotion() == SrkillsPotionEffect.potion)
																							return effect.getAmplifier();
																					}
																				}
																				return 0;
																			}
																		}.check(sourceentity) + 1), (false), (false)));
														} else {
															if (sourceentity instanceof LivingEntity)
																((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(
																		SrkillsPotionEffect.potion, (int) 999999, (int) 1, (false), (false)));
														}
													}
													MinecraftForge.EVENT_BUS.unregister(this);
												}
											}.start(world, (int) 20);
										}
										MinecraftForge.EVENT_BUS.unregister(this);
									}
								}.start(world, (int) 20);
							}
							MinecraftForge.EVENT_BUS.unregister(this);
						}
					}.start(world, (int) 20);
				}
			}
		}
	}
}

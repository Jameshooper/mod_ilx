package net.mcreator.modilx.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.common.MinecraftForge;

import net.minecraft.world.server.ServerWorld;
import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.Effects;
import net.minecraft.potion.EffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantment;

import net.mcreator.modilx.potion.KillsPotionEffect;
import net.mcreator.modilx.particle.EfefefectredParticle;
import net.mcreator.modilx.item.KillstreakItem;
import net.mcreator.modilx.ModIlxMod;

import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Map;
import java.util.List;
import java.util.Comparator;
import java.util.Collection;

public class KillsgetEntityIsHurtProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure KillsgetEntityIsHurt!");
			return;
		}
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure KillsgetEntityIsHurt!");
			return;
		}
		if (dependencies.get("sourceentity") == null) {
			if (!dependencies.containsKey("sourceentity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency sourceentity for procedure KillsgetEntityIsHurt!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		Entity entity = (Entity) dependencies.get("entity");
		Entity sourceentity = (Entity) dependencies.get("sourceentity");
		if (entity.getPersistentData().getDouble("valuekill") == 0) {
			for (int index0 = 0; index0 < (int) (100); index0++) {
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
								.getItem() == KillstreakItem.block) {
							if (true) {
								if (new Object() {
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
								}.check(sourceentity) == 5) {
									if (world instanceof World && !world.isRemote()) {
										((World) world).playSound(null,
												new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:killls5")),
												SoundCategory.NEUTRAL, (float) 9, (float) 1);
									} else {
										((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:killls5")),
												SoundCategory.NEUTRAL, (float) 9, (float) 1, false);
									}
								}
								if (new Object() {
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
								}.check(sourceentity) == 10) {
									if (world instanceof World && !world.isRemote()) {
										((World) world).playSound(null,
												new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:kill_streak_10")),
												SoundCategory.NEUTRAL, (float) 9, (float) 1);
									} else {
										((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:kill_streak_10")),
												SoundCategory.NEUTRAL, (float) 9, (float) 1, false);
									}
								}
								if (new Object() {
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
								}.check(sourceentity) == 25) {
									if (world instanceof World && !world.isRemote()) {
										((World) world).playSound(null,
												new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:kill_streak_25")),
												SoundCategory.NEUTRAL, (float) 12, (float) 1);
									} else {
										((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:kill_streak_25")),
												SoundCategory.NEUTRAL, (float) 12, (float) 1, false);
									}
									if (sourceentity instanceof LivingEntity) {
										((LivingEntity) sourceentity).removePotionEffect(Effects.SPEED);
									}
									if (sourceentity instanceof LivingEntity)
										((LivingEntity) sourceentity)
												.addPotionEffect(new EffectInstance(Effects.SLOWNESS, (int) 200, (int) 2, (false), (false)));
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
												((LivingEntity) sourceentity).addPotionEffect(
														new EffectInstance(Effects.SPEED, (int) 999999999, (int) 10, (false), (false)));
											MinecraftForge.EVENT_BUS.unregister(this);
										}
									}.start(world, (int) 200);
								}
								if (new Object() {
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
								}.check(sourceentity) == 50) {
									if (world instanceof World && !world.isRemote()) {
										((World) world).playSound(null,
												new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:kill_streak_50")),
												SoundCategory.NEUTRAL, (float) 16, (float) 1);
									} else {
										((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:kill_streak_50")),
												SoundCategory.NEUTRAL, (float) 16, (float) 1, false);
									}
									if (world instanceof World && !world.isRemote()) {
										((World) world).playSound(null,
												new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:big_explosion")),
												SoundCategory.NEUTRAL, (float) 16, (float) 1);
									} else {
										((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:big_explosion")),
												SoundCategory.NEUTRAL, (float) 16, (float) 1, false);
									}
									if (sourceentity instanceof LivingEntity) {
										((LivingEntity) sourceentity).removePotionEffect(Effects.SPEED);
									}
									if (sourceentity instanceof LivingEntity)
										((LivingEntity) sourceentity)
												.addPotionEffect(new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 20, (false), (false)));
									if (sourceentity instanceof LivingEntity)
										((LivingEntity) sourceentity).addPotionEffect(
												new EffectInstance(Effects.HEALTH_BOOST, (int) 999999999, (int) 6, (false), (false)));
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
												((LivingEntity) sourceentity).addPotionEffect(
														new EffectInstance(Effects.SPEED, (int) 999999999, (int) 9, (false), (false)));
											MinecraftForge.EVENT_BUS.unregister(this);
										}
									}.start(world, (int) 1);
									{
										List<Entity> _entfound = world.getEntitiesWithinAABB(Entity.class,
												new AxisAlignedBB((sourceentity.getPosX()) - (100 / 2d), (sourceentity.getPosY()) - (100 / 2d),
														(sourceentity.getPosZ()) - (100 / 2d), (sourceentity.getPosX()) + (100 / 2d),
														(sourceentity.getPosY()) + (100 / 2d), (sourceentity.getPosZ()) + (100 / 2d)),
												null).stream().sorted(new Object() {
													Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
														return Comparator
																.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
													}
												}.compareDistOf((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ())))
												.collect(Collectors.toList());
										for (Entity entityiterator : _entfound) {
											if (!(sourceentity == entityiterator)) {
												if (entityiterator instanceof LivingEntity)
													((LivingEntity) entityiterator)
															.addPotionEffect(new EffectInstance(Effects.WEAKNESS, (int) 2000, (int) 7));
												if (entityiterator instanceof LivingEntity)
													((LivingEntity) entityiterator)
															.addPotionEffect(new EffectInstance(Effects.BLINDNESS, (int) 500, (int) 4));
												if (entityiterator instanceof LivingEntity)
													((LivingEntity) entityiterator)
															.addPotionEffect(new EffectInstance(Effects.POISON, (int) 500, (int) 1));
												if (entityiterator instanceof LivingEntity)
													((LivingEntity) entityiterator)
															.addPotionEffect(new EffectInstance(Effects.SLOWNESS, (int) 600, (int) 3));
											}
										}
									}
								}
								if (new Object() {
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
								}.check(sourceentity) == 75) {
									if (world instanceof World && !world.isRemote()) {
										((World) world).playSound(null,
												new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:kill_streak_75")),
												SoundCategory.NEUTRAL, (float) 20, (float) 1);
									} else {
										((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:kill_streak_75")),
												SoundCategory.NEUTRAL, (float) 20, (float) 1, false);
									}
									if (sourceentity instanceof PlayerEntity && !sourceentity.world.isRemote()) {
										((PlayerEntity) sourceentity).sendStatusMessage(new StringTextComponent("new ability unlocked"), (false));
									}
									if (sourceentity instanceof LivingEntity) {
										((LivingEntity) sourceentity).removePotionEffect(Effects.SPEED);
									}
									if (sourceentity instanceof LivingEntity) {
										((LivingEntity) sourceentity).removePotionEffect(Effects.STRENGTH);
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
											if (sourceentity instanceof LivingEntity)
												((LivingEntity) sourceentity).addPotionEffect(
														new EffectInstance(Effects.SPEED, (int) 999999999, (int) 3, (false), (false)));
											if (sourceentity instanceof LivingEntity)
												((LivingEntity) sourceentity).addPotionEffect(
														new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 2, (false), (false)));
											MinecraftForge.EVENT_BUS.unregister(this);
										}
									}.start(world, (int) 1);
								}
								if (new Object() {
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
								}.check(sourceentity) == 100) {
									if (world instanceof World && !world.isRemote()) {
										((World) world).playSound(null,
												new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:kill_streak_100")),
												SoundCategory.NEUTRAL, (float) 25, (float) 1);
									} else {
										((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:kill_streak_100")),
												SoundCategory.NEUTRAL, (float) 25, (float) 1, false);
									}
									if (sourceentity instanceof LivingEntity)
										((LivingEntity) sourceentity).addPotionEffect(
												new EffectInstance(Effects.REGENERATION, (int) 999999999, (int) 1, (false), (false)));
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
												((LivingEntity) sourceentity).addPotionEffect(
														new EffectInstance(Effects.SPEED, (int) 999999999, (int) 25, (false), (false)));
											if (sourceentity instanceof LivingEntity)
												((LivingEntity) sourceentity).addPotionEffect(
														new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 34, (false), (false)));
											MinecraftForge.EVENT_BUS.unregister(this);
										}
									}.start(world, (int) 640);
								}
								if (new Object() {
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
								}.check(sourceentity) == 250) {
									if (world instanceof World && !world.isRemote()) {
										((World) world).playSound(null,
												new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:aud20230310")),
												SoundCategory.NEUTRAL, (float) 25, (float) 1);
									} else {
										((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:aud20230310")),
												SoundCategory.NEUTRAL, (float) 25, (float) 1, false);
									}
									if (sourceentity instanceof LivingEntity)
										((LivingEntity) sourceentity)
												.addPotionEffect(new EffectInstance(Effects.SATURATION, (int) 999999999, (int) 1, (false), (false)));
								}
							}
							if (((sourceentity instanceof LivingEntity) ? ((LivingEntity) sourceentity).getHeldItemMainhand() : ItemStack.EMPTY)
									.getItem() == KillstreakItem.block) {
								if (world instanceof World && !world.isRemote()) {
									((World) world).playSound(null,
											new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
											(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
													.getValue(new ResourceLocation("mod_ilx:killstreak_kill")),
											SoundCategory.NEUTRAL, (float) 4, (float) 1);
								} else {
									((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
											(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
													.getValue(new ResourceLocation("mod_ilx:killstreak_kill")),
											SoundCategory.NEUTRAL, (float) 4, (float) 1, false);
								}
								if (world instanceof ServerWorld) {
									((ServerWorld) world).spawnParticle(EfefefectredParticle.particle, (sourceentity.getPosX()),
											(sourceentity.getPosY()), (sourceentity.getPosZ()), (int) 50, 1.2, 1.2, 1.2, 0.8);
								}
								if (sourceentity instanceof LivingEntity)
									((LivingEntity) sourceentity)
											.addPotionEffect(new EffectInstance(Effects.BLINDNESS, (int) 20, (int) 1, (false), (false)));
								if (sourceentity instanceof LivingEntity)
									((LivingEntity) sourceentity)
											.addPotionEffect(new EffectInstance(Effects.NIGHT_VISION, (int) 20, (int) 1, (false), (false)));
								if (!(new Object() {
									boolean check(Entity _entity) {
										if (_entity instanceof LivingEntity) {
											Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
											for (EffectInstance effect : effects) {
												if (effect.getPotion() == KillsPotionEffect.potion)
													return true;
											}
										}
										return false;
									}
								}.check(sourceentity))) {
									if (sourceentity instanceof LivingEntity)
										((LivingEntity) sourceentity)
												.addPotionEffect(new EffectInstance(KillsPotionEffect.potion, (int) 999999999, (int) 1));
									if (sourceentity instanceof PlayerEntity && !sourceentity.world.isRemote()) {
										((PlayerEntity) sourceentity)
												.sendStatusMessage(new StringTextComponent((new java.text.DecimalFormat("##.##").format(new Object() {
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
												}.check(sourceentity)))), (true));
									}
									if (world instanceof World && !world.isRemote()) {
										((World) world).playSound(null,
												new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:tacobell")),
												SoundCategory.NEUTRAL, (float) 9, (float) 1);
									} else {
										((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:tacobell")),
												SoundCategory.NEUTRAL, (float) 9, (float) 1, false);
									}
									sourceentity.setCustomName(new StringTextComponent((new java.text.DecimalFormat("##.##").format(new Object() {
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
									}.check(sourceentity)))));
								} else {
									if (sourceentity instanceof LivingEntity)
										((LivingEntity) sourceentity)
												.addPotionEffect(new EffectInstance(KillsPotionEffect.potion, (int) 999999999, (int) (new Object() {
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
												}.check(sourceentity) + 1)));
									if (sourceentity instanceof PlayerEntity && !sourceentity.world.isRemote()) {
										((PlayerEntity) sourceentity)
												.sendStatusMessage(new StringTextComponent((new java.text.DecimalFormat("##.##").format(new Object() {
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
												}.check(sourceentity)))), (true));
									}
									if (world instanceof World && !world.isRemote()) {
										((World) world).playSound(null,
												new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:tacobell")),
												SoundCategory.NEUTRAL, (float) 9, (float) 1);
									} else {
										((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:tacobell")),
												SoundCategory.NEUTRAL, (float) 9, (float) 1, false);
									}
									sourceentity.setCustomName(new StringTextComponent((new java.text.DecimalFormat("##.##").format(new Object() {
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
									}.check(sourceentity)))));
								}
								if (new Object() {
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
								}.check(sourceentity) > 10) {
									if (Math.random() < 0.33) {
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity)
													.addPotionEffect(new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) (new Object() {
														int check(Entity _entity) {
															if (_entity instanceof LivingEntity) {
																Collection<EffectInstance> effects = ((LivingEntity) _entity)
																		.getActivePotionEffects();
																for (EffectInstance effect : effects) {
																	if (effect.getPotion() == Effects.STRENGTH)
																		return effect.getAmplifier();
																}
															}
															return 0;
														}
													}.check(sourceentity) + 1), (false), (false)));
									}
								}
								if (new Object() {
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
								}.check(sourceentity) > 25 && new Object() {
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
								}.check(sourceentity) < 50 || new Object() {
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
								}.check(sourceentity) > 75) {
									if (Math.random() < 0.3) {
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity)
													.addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) (new Object() {
														int check(Entity _entity) {
															if (_entity instanceof LivingEntity) {
																Collection<EffectInstance> effects = ((LivingEntity) _entity)
																		.getActivePotionEffects();
																for (EffectInstance effect : effects) {
																	if (effect.getPotion() == Effects.SPEED)
																		return effect.getAmplifier();
																}
															}
															return 0;
														}
													}.check(sourceentity) + 1), (false), (false)));
									}
								}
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
									if (new Object() {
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
									}.check(sourceentity) == 1) {
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity).addPotionEffect(
													new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 1, (false), (false)));
									}
									if (new Object() {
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
									}.check(sourceentity) == 2) {
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity).addPotionEffect(
													new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 2, (false), (false)));
									}
									if (new Object() {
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
									}.check(sourceentity) == 4) {
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity)
													.addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 1, (false), (false)));
									}
									if (new Object() {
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
									}.check(sourceentity) == 5) {
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity)
													.addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 2, (false), (false)));
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity).addPotionEffect(
													new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 3, (false), (false)));
									}
									if (new Object() {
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
									}.check(sourceentity) == 7) {
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity).addPotionEffect(
													new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 4, (false), (false)));
									}
									if (new Object() {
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
									}.check(sourceentity) == 9) {
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity)
													.addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 3, (false), (false)));
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity).addPotionEffect(
													new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 5, (false), (false)));
									}
									if (new Object() {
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
									}.check(sourceentity) == 10) {
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity)
													.addPotionEffect(new EffectInstance(Effects.GLOWING, (int) 999999999, (int) 1, (false), (false)));
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity)
													.addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 5, (false), (false)));
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity).addPotionEffect(
													new EffectInstance(Effects.HEALTH_BOOST, (int) 999999999, (int) 1, (false), (false)));
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity).addPotionEffect(
													new EffectInstance(Effects.FIRE_RESISTANCE, (int) 999999999, (int) 1, (false), (false)));
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity).addPotionEffect(
													new EffectInstance(Effects.HEALTH_BOOST, (int) 999999999, (int) 2, (false), (false)));
										(((sourceentity instanceof LivingEntity)
												? ((LivingEntity) sourceentity).getHeldItemMainhand()
												: ItemStack.EMPTY)).addEnchantment(Enchantments.KNOCKBACK, (int) 3);
										(((sourceentity instanceof LivingEntity)
												? ((LivingEntity) sourceentity).getHeldItemMainhand()
												: ItemStack.EMPTY)).addEnchantment(Enchantments.FIRE_ASPECT, (int) 1);
									}
									if (new Object() {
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
									}.check(sourceentity) == 18) {
										(((sourceentity instanceof LivingEntity)
												? ((LivingEntity) sourceentity).getHeldItemMainhand()
												: ItemStack.EMPTY)).addEnchantment(Enchantments.KNOCKBACK, (int) 12);
									}
									if (new Object() {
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
									}.check(sourceentity) == 25) {
										{
											Map<Enchantment, Integer> _enchantments = EnchantmentHelper
													.getEnchantments(((sourceentity instanceof LivingEntity)
															? ((LivingEntity) sourceentity).getHeldItemMainhand()
															: ItemStack.EMPTY));
											if (_enchantments.containsKey(Enchantments.FIRE_ASPECT)) {
												_enchantments.remove(Enchantments.FIRE_ASPECT);
												EnchantmentHelper.setEnchantments(_enchantments,
														((sourceentity instanceof LivingEntity)
																? ((LivingEntity) sourceentity).getHeldItemMainhand()
																: ItemStack.EMPTY));
											}
										}
									}
									if (new Object() {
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
									}.check(sourceentity) == 34) {
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity).addPotionEffect(
													new EffectInstance(Effects.HEALTH_BOOST, (int) 999999999, (int) 4, (false), (false)));
									}
									if (new Object() {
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
									}.check(sourceentity) == 50) {
										(((sourceentity instanceof LivingEntity)
												? ((LivingEntity) sourceentity).getHeldItemMainhand()
												: ItemStack.EMPTY)).addEnchantment(Enchantments.KNOCKBACK, (int) 32);
									}
									MinecraftForge.EVENT_BUS.unregister(this);
								}
							}.start(world, (int) 1);
						}
						MinecraftForge.EVENT_BUS.unregister(this);
					}
				}.start(world, (int) 1);
			}
		} else {
			for (int index1 = 0; index1 < (int) (entity.getPersistentData().getDouble("valuekill")); index1++) {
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
								.getItem() == KillstreakItem.block) {
							if (true) {
								if (new Object() {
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
								}.check(sourceentity) == 5) {
									if (world instanceof World && !world.isRemote()) {
										((World) world).playSound(null,
												new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:killls5")),
												SoundCategory.NEUTRAL, (float) 9, (float) 1);
									} else {
										((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:killls5")),
												SoundCategory.NEUTRAL, (float) 9, (float) 1, false);
									}
								}
								if (new Object() {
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
								}.check(sourceentity) == 10) {
									if (world instanceof World && !world.isRemote()) {
										((World) world).playSound(null,
												new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:kill_streak_10")),
												SoundCategory.NEUTRAL, (float) 9, (float) 1);
									} else {
										((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:kill_streak_10")),
												SoundCategory.NEUTRAL, (float) 9, (float) 1, false);
									}
								}
								if (new Object() {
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
								}.check(sourceentity) == 25) {
									if (world instanceof World && !world.isRemote()) {
										((World) world).playSound(null,
												new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:kill_streak_25")),
												SoundCategory.NEUTRAL, (float) 12, (float) 1);
									} else {
										((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:kill_streak_25")),
												SoundCategory.NEUTRAL, (float) 12, (float) 1, false);
									}
									if (sourceentity instanceof LivingEntity) {
										((LivingEntity) sourceentity).removePotionEffect(Effects.SPEED);
									}
									if (sourceentity instanceof LivingEntity)
										((LivingEntity) sourceentity)
												.addPotionEffect(new EffectInstance(Effects.SLOWNESS, (int) 200, (int) 2, (false), (false)));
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
												((LivingEntity) sourceentity).addPotionEffect(
														new EffectInstance(Effects.SPEED, (int) 999999999, (int) 10, (false), (false)));
											MinecraftForge.EVENT_BUS.unregister(this);
										}
									}.start(world, (int) 200);
								}
								if (new Object() {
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
								}.check(sourceentity) == 50) {
									if (world instanceof World && !world.isRemote()) {
										((World) world).playSound(null,
												new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:kill_streak_50")),
												SoundCategory.NEUTRAL, (float) 16, (float) 1);
									} else {
										((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:kill_streak_50")),
												SoundCategory.NEUTRAL, (float) 16, (float) 1, false);
									}
									if (world instanceof World && !world.isRemote()) {
										((World) world).playSound(null,
												new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:big_explosion")),
												SoundCategory.NEUTRAL, (float) 16, (float) 1);
									} else {
										((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:big_explosion")),
												SoundCategory.NEUTRAL, (float) 16, (float) 1, false);
									}
									if (sourceentity instanceof LivingEntity) {
										((LivingEntity) sourceentity).removePotionEffect(Effects.SPEED);
									}
									if (sourceentity instanceof LivingEntity)
										((LivingEntity) sourceentity)
												.addPotionEffect(new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 20, (false), (false)));
									if (sourceentity instanceof LivingEntity)
										((LivingEntity) sourceentity).addPotionEffect(
												new EffectInstance(Effects.HEALTH_BOOST, (int) 999999999, (int) 6, (false), (false)));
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
												((LivingEntity) sourceentity).addPotionEffect(
														new EffectInstance(Effects.SPEED, (int) 999999999, (int) 9, (false), (false)));
											MinecraftForge.EVENT_BUS.unregister(this);
										}
									}.start(world, (int) 1);
									{
										List<Entity> _entfound = world.getEntitiesWithinAABB(Entity.class,
												new AxisAlignedBB((sourceentity.getPosX()) - (100 / 2d), (sourceentity.getPosY()) - (100 / 2d),
														(sourceentity.getPosZ()) - (100 / 2d), (sourceentity.getPosX()) + (100 / 2d),
														(sourceentity.getPosY()) + (100 / 2d), (sourceentity.getPosZ()) + (100 / 2d)),
												null).stream().sorted(new Object() {
													Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
														return Comparator
																.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
													}
												}.compareDistOf((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ())))
												.collect(Collectors.toList());
										for (Entity entityiterator : _entfound) {
											if (!(sourceentity == entityiterator)) {
												if (entityiterator instanceof LivingEntity)
													((LivingEntity) entityiterator)
															.addPotionEffect(new EffectInstance(Effects.WEAKNESS, (int) 2000, (int) 7));
												if (entityiterator instanceof LivingEntity)
													((LivingEntity) entityiterator)
															.addPotionEffect(new EffectInstance(Effects.BLINDNESS, (int) 500, (int) 4));
												if (entityiterator instanceof LivingEntity)
													((LivingEntity) entityiterator)
															.addPotionEffect(new EffectInstance(Effects.POISON, (int) 500, (int) 1));
												if (entityiterator instanceof LivingEntity)
													((LivingEntity) entityiterator)
															.addPotionEffect(new EffectInstance(Effects.SLOWNESS, (int) 600, (int) 3));
											}
										}
									}
								}
								if (new Object() {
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
								}.check(sourceentity) == 75) {
									if (world instanceof World && !world.isRemote()) {
										((World) world).playSound(null,
												new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:kill_streak_75")),
												SoundCategory.NEUTRAL, (float) 20, (float) 1);
									} else {
										((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:kill_streak_75")),
												SoundCategory.NEUTRAL, (float) 20, (float) 1, false);
									}
									if (sourceentity instanceof PlayerEntity && !sourceentity.world.isRemote()) {
										((PlayerEntity) sourceentity).sendStatusMessage(new StringTextComponent("new ability unlocked"), (false));
									}
									if (sourceentity instanceof LivingEntity) {
										((LivingEntity) sourceentity).removePotionEffect(Effects.SPEED);
									}
									if (sourceentity instanceof LivingEntity) {
										((LivingEntity) sourceentity).removePotionEffect(Effects.STRENGTH);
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
											if (sourceentity instanceof LivingEntity)
												((LivingEntity) sourceentity).addPotionEffect(
														new EffectInstance(Effects.SPEED, (int) 999999999, (int) 3, (false), (false)));
											if (sourceentity instanceof LivingEntity)
												((LivingEntity) sourceentity).addPotionEffect(
														new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 2, (false), (false)));
											MinecraftForge.EVENT_BUS.unregister(this);
										}
									}.start(world, (int) 1);
								}
								if (new Object() {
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
								}.check(sourceentity) == 100) {
									if (world instanceof World && !world.isRemote()) {
										((World) world).playSound(null,
												new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:kill_streak_100")),
												SoundCategory.NEUTRAL, (float) 25, (float) 1);
									} else {
										((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:kill_streak_100")),
												SoundCategory.NEUTRAL, (float) 25, (float) 1, false);
									}
									if (sourceentity instanceof LivingEntity)
										((LivingEntity) sourceentity).addPotionEffect(
												new EffectInstance(Effects.REGENERATION, (int) 999999999, (int) 1, (false), (false)));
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
												((LivingEntity) sourceentity).addPotionEffect(
														new EffectInstance(Effects.SPEED, (int) 999999999, (int) 25, (false), (false)));
											if (sourceentity instanceof LivingEntity)
												((LivingEntity) sourceentity).addPotionEffect(
														new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 34, (false), (false)));
											MinecraftForge.EVENT_BUS.unregister(this);
										}
									}.start(world, (int) 640);
								}
								if (new Object() {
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
								}.check(sourceentity) == 250) {
									if (world instanceof World && !world.isRemote()) {
										((World) world).playSound(null,
												new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:aud20230310")),
												SoundCategory.NEUTRAL, (float) 25, (float) 1);
									} else {
										((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:aud20230310")),
												SoundCategory.NEUTRAL, (float) 25, (float) 1, false);
									}
									if (sourceentity instanceof LivingEntity)
										((LivingEntity) sourceentity)
												.addPotionEffect(new EffectInstance(Effects.SATURATION, (int) 999999999, (int) 1, (false), (false)));
								}
							}
							if (((sourceentity instanceof LivingEntity) ? ((LivingEntity) sourceentity).getHeldItemMainhand() : ItemStack.EMPTY)
									.getItem() == KillstreakItem.block) {
								if (world instanceof World && !world.isRemote()) {
									((World) world).playSound(null,
											new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
											(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
													.getValue(new ResourceLocation("mod_ilx:killstreak_kill")),
											SoundCategory.NEUTRAL, (float) 4, (float) 1);
								} else {
									((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
											(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
													.getValue(new ResourceLocation("mod_ilx:killstreak_kill")),
											SoundCategory.NEUTRAL, (float) 4, (float) 1, false);
								}
								if (world instanceof ServerWorld) {
									((ServerWorld) world).spawnParticle(EfefefectredParticle.particle, (sourceentity.getPosX()),
											(sourceentity.getPosY()), (sourceentity.getPosZ()), (int) 50, 1.2, 1.2, 1.2, 0.8);
								}
								if (sourceentity instanceof LivingEntity)
									((LivingEntity) sourceentity)
											.addPotionEffect(new EffectInstance(Effects.BLINDNESS, (int) 20, (int) 1, (false), (false)));
								if (sourceentity instanceof LivingEntity)
									((LivingEntity) sourceentity)
											.addPotionEffect(new EffectInstance(Effects.NIGHT_VISION, (int) 20, (int) 1, (false), (false)));
								if (!(new Object() {
									boolean check(Entity _entity) {
										if (_entity instanceof LivingEntity) {
											Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
											for (EffectInstance effect : effects) {
												if (effect.getPotion() == KillsPotionEffect.potion)
													return true;
											}
										}
										return false;
									}
								}.check(sourceentity))) {
									if (sourceentity instanceof LivingEntity)
										((LivingEntity) sourceentity)
												.addPotionEffect(new EffectInstance(KillsPotionEffect.potion, (int) 999999999, (int) 1));
									if (sourceentity instanceof PlayerEntity && !sourceentity.world.isRemote()) {
										((PlayerEntity) sourceentity)
												.sendStatusMessage(new StringTextComponent((new java.text.DecimalFormat("##.##").format(new Object() {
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
												}.check(sourceentity)))), (true));
									}
									if (world instanceof World && !world.isRemote()) {
										((World) world).playSound(null,
												new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:tacobell")),
												SoundCategory.NEUTRAL, (float) 9, (float) 1);
									} else {
										((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:tacobell")),
												SoundCategory.NEUTRAL, (float) 9, (float) 1, false);
									}
									sourceentity.setCustomName(new StringTextComponent((new java.text.DecimalFormat("##.##").format(new Object() {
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
									}.check(sourceentity)))));
								} else {
									if (sourceentity instanceof LivingEntity)
										((LivingEntity) sourceentity)
												.addPotionEffect(new EffectInstance(KillsPotionEffect.potion, (int) 999999999, (int) (new Object() {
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
												}.check(sourceentity) + 1)));
									if (sourceentity instanceof PlayerEntity && !sourceentity.world.isRemote()) {
										((PlayerEntity) sourceentity)
												.sendStatusMessage(new StringTextComponent((new java.text.DecimalFormat("##.##").format(new Object() {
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
												}.check(sourceentity)))), (true));
									}
									if (world instanceof World && !world.isRemote()) {
										((World) world).playSound(null,
												new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:tacobell")),
												SoundCategory.NEUTRAL, (float) 9, (float) 1);
									} else {
										((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
														.getValue(new ResourceLocation("mod_ilx:tacobell")),
												SoundCategory.NEUTRAL, (float) 9, (float) 1, false);
									}
									sourceentity.setCustomName(new StringTextComponent((new java.text.DecimalFormat("##.##").format(new Object() {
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
									}.check(sourceentity)))));
								}
								if (new Object() {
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
								}.check(sourceentity) > 10) {
									if (Math.random() < 0.33) {
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity)
													.addPotionEffect(new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) (new Object() {
														int check(Entity _entity) {
															if (_entity instanceof LivingEntity) {
																Collection<EffectInstance> effects = ((LivingEntity) _entity)
																		.getActivePotionEffects();
																for (EffectInstance effect : effects) {
																	if (effect.getPotion() == Effects.STRENGTH)
																		return effect.getAmplifier();
																}
															}
															return 0;
														}
													}.check(sourceentity) + 1), (false), (false)));
									}
								}
								if (new Object() {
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
								}.check(sourceentity) > 25 && new Object() {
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
								}.check(sourceentity) < 50 || new Object() {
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
								}.check(sourceentity) > 75) {
									if (Math.random() < 0.3) {
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity)
													.addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) (new Object() {
														int check(Entity _entity) {
															if (_entity instanceof LivingEntity) {
																Collection<EffectInstance> effects = ((LivingEntity) _entity)
																		.getActivePotionEffects();
																for (EffectInstance effect : effects) {
																	if (effect.getPotion() == Effects.SPEED)
																		return effect.getAmplifier();
																}
															}
															return 0;
														}
													}.check(sourceentity) + 1), (false), (false)));
									}
								}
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
									if (new Object() {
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
									}.check(sourceentity) == 1) {
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity).addPotionEffect(
													new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 1, (false), (false)));
									}
									if (new Object() {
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
									}.check(sourceentity) == 2) {
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity).addPotionEffect(
													new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 2, (false), (false)));
									}
									if (new Object() {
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
									}.check(sourceentity) == 4) {
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity)
													.addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 1, (false), (false)));
									}
									if (new Object() {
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
									}.check(sourceentity) == 5) {
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity)
													.addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 2, (false), (false)));
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity).addPotionEffect(
													new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 3, (false), (false)));
									}
									if (new Object() {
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
									}.check(sourceentity) == 7) {
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity).addPotionEffect(
													new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 4, (false), (false)));
									}
									if (new Object() {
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
									}.check(sourceentity) == 9) {
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity)
													.addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 3, (false), (false)));
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity).addPotionEffect(
													new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 5, (false), (false)));
									}
									if (new Object() {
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
									}.check(sourceentity) == 10) {
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity)
													.addPotionEffect(new EffectInstance(Effects.GLOWING, (int) 999999999, (int) 1, (false), (false)));
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity)
													.addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 5, (false), (false)));
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity).addPotionEffect(
													new EffectInstance(Effects.HEALTH_BOOST, (int) 999999999, (int) 1, (false), (false)));
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity).addPotionEffect(
													new EffectInstance(Effects.FIRE_RESISTANCE, (int) 999999999, (int) 1, (false), (false)));
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity).addPotionEffect(
													new EffectInstance(Effects.HEALTH_BOOST, (int) 999999999, (int) 2, (false), (false)));
										(((sourceentity instanceof LivingEntity)
												? ((LivingEntity) sourceentity).getHeldItemMainhand()
												: ItemStack.EMPTY)).addEnchantment(Enchantments.KNOCKBACK, (int) 3);
										(((sourceentity instanceof LivingEntity)
												? ((LivingEntity) sourceentity).getHeldItemMainhand()
												: ItemStack.EMPTY)).addEnchantment(Enchantments.FIRE_ASPECT, (int) 1);
									}
									if (new Object() {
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
									}.check(sourceentity) == 18) {
										(((sourceentity instanceof LivingEntity)
												? ((LivingEntity) sourceentity).getHeldItemMainhand()
												: ItemStack.EMPTY)).addEnchantment(Enchantments.KNOCKBACK, (int) 12);
									}
									if (new Object() {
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
									}.check(sourceentity) == 25) {
										{
											Map<Enchantment, Integer> _enchantments = EnchantmentHelper
													.getEnchantments(((sourceentity instanceof LivingEntity)
															? ((LivingEntity) sourceentity).getHeldItemMainhand()
															: ItemStack.EMPTY));
											if (_enchantments.containsKey(Enchantments.FIRE_ASPECT)) {
												_enchantments.remove(Enchantments.FIRE_ASPECT);
												EnchantmentHelper.setEnchantments(_enchantments,
														((sourceentity instanceof LivingEntity)
																? ((LivingEntity) sourceentity).getHeldItemMainhand()
																: ItemStack.EMPTY));
											}
										}
									}
									if (new Object() {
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
									}.check(sourceentity) == 34) {
										if (sourceentity instanceof LivingEntity)
											((LivingEntity) sourceentity).addPotionEffect(
													new EffectInstance(Effects.HEALTH_BOOST, (int) 999999999, (int) 4, (false), (false)));
									}
									if (new Object() {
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
									}.check(sourceentity) == 50) {
										(((sourceentity instanceof LivingEntity)
												? ((LivingEntity) sourceentity).getHeldItemMainhand()
												: ItemStack.EMPTY)).addEnchantment(Enchantments.KNOCKBACK, (int) 32);
									}
									MinecraftForge.EVENT_BUS.unregister(this);
								}
							}.start(world, (int) 1);
						}
						MinecraftForge.EVENT_BUS.unregister(this);
					}
				}.start(world, (int) 1);
			}
		}
	}
}

package net.mcreator.modilx.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.common.MinecraftForge;

import net.minecraft.world.server.ServerWorld;
import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.world.GameRules;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.util.registry.Registry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.RegistryKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.potion.EffectInstance;
import net.minecraft.network.play.server.SPlayerAbilitiesPacket;
import net.minecraft.network.play.server.SPlaySoundEventPacket;
import net.minecraft.network.play.server.SPlayEntityEffectPacket;
import net.minecraft.network.play.server.SChangeGameStatePacket;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.item.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.Advancement;

import net.mcreator.modilx.potion.SrkillsPotionEffect;
import net.mcreator.modilx.potion.SlaproyaleinPotionEffect;
import net.mcreator.modilx.item.Raha1000Item;
import net.mcreator.modilx.item.Raha10000Item;
import net.mcreator.modilx.ModIlxModVariables;
import net.mcreator.modilx.ModIlxMod;

import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Map;
import java.util.List;
import java.util.Iterator;
import java.util.HashMap;
import java.util.Comparator;
import java.util.Collection;

public class EntitydiessyhyyProcedure {
	@Mod.EventBusSubscriber
	private static class GlobalTrigger {
		@SubscribeEvent
		public static void onEntityDeath(LivingDeathEvent event) {
			if (event != null && event.getEntity() != null) {
				Entity entity = event.getEntity();
				Entity sourceentity = event.getSource().getTrueSource();
				double i = entity.getPosX();
				double j = entity.getPosY();
				double k = entity.getPosZ();
				World world = entity.world;
				Map<String, Object> dependencies = new HashMap<>();
				dependencies.put("x", i);
				dependencies.put("y", j);
				dependencies.put("z", k);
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
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure Entitydiessyhyy!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure Entitydiessyhyy!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure Entitydiessyhyy!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure Entitydiessyhyy!");
			return;
		}
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure Entitydiessyhyy!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		Entity entity = (Entity) dependencies.get("entity");
		if (world.func_241828_r().getRegistry(Registry.BIOME_KEY).getKey(world.getBiome(new BlockPos(x, y, z))) != null
				&& world.func_241828_r().getRegistry(Registry.BIOME_KEY).getKey(world.getBiome(new BlockPos(x, y, z)))
						.equals(new ResourceLocation("mod_ilx:slaproyalebiome"))) {
			if (new Object() {
				boolean check(Entity _entity) {
					if (_entity instanceof LivingEntity) {
						Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
						for (EffectInstance effect : effects) {
							if (effect.getPotion() == SlaproyaleinPotionEffect.potion)
								return true;
						}
					}
					return false;
				}
			}.check(entity)) {
				if (entity instanceof PlayerEntity) {
					ModIlxModVariables.WorldVariables.get(world).entititiesalive = 0;
					ModIlxModVariables.WorldVariables.get(world).syncData(world);
					if (world instanceof World) {
						((World) world).getGameRules().get(GameRules.DO_MOB_SPAWNING).set((true), ((World) world).getServer());
					}
					{
						List<Entity> _entfound = world.getEntitiesWithinAABB(Entity.class,
								new AxisAlignedBB(x - (300 / 2d), y - (300 / 2d), z - (300 / 2d), x + (300 / 2d), y + (300 / 2d), z + (300 / 2d)),
								null).stream().sorted(new Object() {
									Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
										return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
									}
								}.compareDistOf(x, y, z)).collect(Collectors.toList());
						for (Entity entityiterator : _entfound) {
							if (!(entityiterator instanceof PlayerEntity)) {
								if (!entityiterator.world.isRemote())
									entityiterator.remove();
							}
						}
					}
				} else {
					ModIlxModVariables.WorldVariables.get(world).entititiesalive = (ModIlxModVariables.WorldVariables.get(world).entititiesalive - 1);
					ModIlxModVariables.WorldVariables.get(world).syncData(world);
					if (ModIlxModVariables.WorldVariables.get(world).entititiesalive == 1) {
						{
							List<Entity> _entfound = world.getEntitiesWithinAABB(Entity.class,
									new AxisAlignedBB(x - (200 / 2d), y - (200 / 2d), z - (200 / 2d), x + (200 / 2d), y + (200 / 2d), z + (200 / 2d)),
									null).stream().sorted(new Object() {
										Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
											return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
										}
									}.compareDistOf(x, y, z)).collect(Collectors.toList());
							for (Entity entityiterator : _entfound) {
								if (entityiterator.isAlive()) {
									if (world instanceof World && !world.isRemote()) {
										ItemEntity entityToSpawn = new ItemEntity((World) world, (entityiterator.getPosX()),
												(entityiterator.getPosY()), (entityiterator.getPosZ()), new ItemStack(Raha10000Item.block));
										entityToSpawn.setPickupDelay((int) 1);
										world.addEntity(entityToSpawn);
									}
									if (entityiterator instanceof PlayerEntity) {
										for (int index0 = 0; index0 < (int) (new Object() {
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
										}.check(entityiterator)); index0++) {
											if (world instanceof World && !world.isRemote()) {
												ItemEntity entityToSpawn = new ItemEntity((World) world, (entityiterator.getPosX()),
														(entityiterator.getPosY()), (entityiterator.getPosZ()), new ItemStack(Raha1000Item.block));
												entityToSpawn.setPickupDelay((int) 1);
												world.addEntity(entityToSpawn);
											}
										}
										if (entityiterator instanceof PlayerEntity && !entityiterator.world.isRemote()) {
											((PlayerEntity) entityiterator).sendStatusMessage(new StringTextComponent(
													("you just won with " + (new java.text.DecimalFormat("##.##").format(new Object() {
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
													}.check(entityiterator))) + " kills")), (false));
										}
										if (entityiterator instanceof ServerPlayerEntity) {
											Advancement _adv = ((MinecraftServer) ((ServerPlayerEntity) entityiterator).server)
													.getAdvancementManager().getAdvancement(new ResourceLocation("mod_ilx:winner"));
											AdvancementProgress _ap = ((ServerPlayerEntity) entityiterator).getAdvancements().getProgress(_adv);
											if (!_ap.isDone()) {
												Iterator _iterator = _ap.getRemaningCriteria().iterator();
												while (_iterator.hasNext()) {
													String _criterion = (String) _iterator.next();
													((ServerPlayerEntity) entityiterator).getAdvancements().grantCriterion(_adv, _criterion);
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
												if (entityiterator instanceof LivingEntity)
													((LivingEntity) entityiterator).clearActivePotions();
												{
													Entity _ent = entityiterator;
													if (!_ent.world.isRemote && _ent instanceof ServerPlayerEntity) {
														RegistryKey<World> destinationType = World.OVERWORLD;
														ServerWorld nextWorld = _ent.getServer().getWorld(destinationType);
														if (nextWorld != null) {
															((ServerPlayerEntity) _ent).connection.sendPacket(
																	new SChangeGameStatePacket(SChangeGameStatePacket.field_241768_e_, 0));
															((ServerPlayerEntity) _ent).teleport(nextWorld, nextWorld.getSpawnPoint().getX(),
																	nextWorld.getSpawnPoint().getY() + 1, nextWorld.getSpawnPoint().getZ(),
																	_ent.rotationYaw, _ent.rotationPitch);
															((ServerPlayerEntity) _ent).connection
																	.sendPacket(new SPlayerAbilitiesPacket(((ServerPlayerEntity) _ent).abilities));
															for (EffectInstance effectinstance : ((ServerPlayerEntity) _ent)
																	.getActivePotionEffects()) {
																((ServerPlayerEntity) _ent).connection
																		.sendPacket(new SPlayEntityEffectPacket(_ent.getEntityId(), effectinstance));
															}
															((ServerPlayerEntity) _ent).connection
																	.sendPacket(new SPlaySoundEventPacket(1032, BlockPos.ZERO, 0, false));
														}
													}
												}
												MinecraftForge.EVENT_BUS.unregister(this);
											}
										}.start(world, (int) 100);
										if (new Object() {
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
										}.check(entityiterator) >= 5) {
											if (entityiterator instanceof ServerPlayerEntity) {
												Advancement _adv = ((MinecraftServer) ((ServerPlayerEntity) entityiterator).server)
														.getAdvancementManager().getAdvancement(new ResourceLocation("mod_ilx:notbad"));
												AdvancementProgress _ap = ((ServerPlayerEntity) entityiterator).getAdvancements().getProgress(_adv);
												if (!_ap.isDone()) {
													Iterator _iterator = _ap.getRemaningCriteria().iterator();
													while (_iterator.hasNext()) {
														String _criterion = (String) _iterator.next();
														((ServerPlayerEntity) entityiterator).getAdvancements().grantCriterion(_adv, _criterion);
													}
												}
											}
										}
										if (new Object() {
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
										}.check(entityiterator) >= 10) {
											if (entityiterator instanceof ServerPlayerEntity) {
												Advancement _adv = ((MinecraftServer) ((ServerPlayerEntity) entityiterator).server)
														.getAdvancementManager().getAdvancement(new ResourceLocation("mod_ilx:insanekiller"));
												AdvancementProgress _ap = ((ServerPlayerEntity) entityiterator).getAdvancements().getProgress(_adv);
												if (!_ap.isDone()) {
													Iterator _iterator = _ap.getRemaningCriteria().iterator();
													while (_iterator.hasNext()) {
														String _criterion = (String) _iterator.next();
														((ServerPlayerEntity) entityiterator).getAdvancements().grantCriterion(_adv, _criterion);
													}
												}
											}
										}
										if (new Object() {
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
										}.check(entityiterator) >= 15) {
											if (entityiterator instanceof ServerPlayerEntity) {
												Advancement _adv = ((MinecraftServer) ((ServerPlayerEntity) entityiterator).server)
														.getAdvancementManager().getAdvancement(new ResourceLocation("mod_ilx:headhunter"));
												AdvancementProgress _ap = ((ServerPlayerEntity) entityiterator).getAdvancements().getProgress(_adv);
												if (!_ap.isDone()) {
													Iterator _iterator = _ap.getRemaningCriteria().iterator();
													while (_iterator.hasNext()) {
														String _criterion = (String) _iterator.next();
														((ServerPlayerEntity) entityiterator).getAdvancements().grantCriterion(_adv, _criterion);
													}
												}
											}
										}
									}
								}
								if (entityiterator instanceof PlayerEntity && !entityiterator.world.isRemote()) {
									((PlayerEntity) entityiterator).sendStatusMessage(new StringTextComponent("mach ended"), (false));
								}
							}
						}
						ModIlxModVariables.WorldVariables.get(world).entititiesalive = 0;
						ModIlxModVariables.WorldVariables.get(world).syncData(world);
						if (world instanceof World) {
							((World) world).getGameRules().get(GameRules.DO_MOB_SPAWNING).set((true), ((World) world).getServer());
						}
					} else if (ModIlxModVariables.WorldVariables.get(world).entititiesalive <= 0) {
						ModIlxModVariables.WorldVariables.get(world).entititiesalive = 0;
						ModIlxModVariables.WorldVariables.get(world).syncData(world);
					}
					if (ModIlxModVariables.WorldVariables.get(world).entititiesalive == 3) {
						if (world instanceof World && !world.isRemote()) {
							((World) world)
									.playSound(null, new BlockPos(x, y, z),
											(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
													.getValue(new ResourceLocation("mod_ilx:kill_streak_75")),
											SoundCategory.NEUTRAL, (float) 20, (float) 1);
						} else {
							((World) world).playSound(x, y, z,
									(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
											.getValue(new ResourceLocation("mod_ilx:kill_streak_75")),
									SoundCategory.NEUTRAL, (float) 20, (float) 1, false);
						}
					}
				}
			}
		}
		if (world.func_241828_r().getRegistry(Registry.BIOME_KEY).getKey(world.getBiome(new BlockPos(x, y, z))) != null
				&& world.func_241828_r().getRegistry(Registry.BIOME_KEY).getKey(world.getBiome(new BlockPos(x, y, z)))
						.equals(new ResourceLocation("mod_ilx:eludemazebiome"))) {
			if (world instanceof World) {
				((World) world).getGameRules().get(GameRules.DO_MOB_SPAWNING).set((true), ((World) world).getServer());
			}
		}
	}
}

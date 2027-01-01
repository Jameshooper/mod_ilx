package net.mcreator.modilx.procedures;

import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.common.MinecraftForge;

import net.minecraft.world.server.ServerWorld;
import net.minecraft.world.gen.feature.template.Template;
import net.minecraft.world.gen.feature.template.PlacementSettings;
import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.world.GameRules;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.Rotation;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Mirror;
import net.minecraft.potion.Effects;
import net.minecraft.potion.EffectInstance;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.potion.SlaproyaleinPotionEffect;
import net.mcreator.modilx.ModIlxModVariables;
import net.mcreator.modilx.ModIlxMod;

import java.util.stream.Stream;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Map;
import java.util.List;
import java.util.HashMap;
import java.util.Comparator;
import java.util.Collections;
import java.util.Collection;
import java.util.AbstractMap;

public class SlaproyalePlayerEntersDimensionProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure SlaproyalePlayerEntersDimension!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure SlaproyalePlayerEntersDimension!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure SlaproyalePlayerEntersDimension!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure SlaproyalePlayerEntersDimension!");
			return;
		}
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure SlaproyalePlayerEntersDimension!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		Entity entity = (Entity) dependencies.get("entity");
		{
			List<Entity> _entfound = world.getEntitiesWithinAABB(Entity.class,
					new AxisAlignedBB(50 - (500 / 2d), 100 - (500 / 2d), 50 - (500 / 2d), 50 + (500 / 2d), 100 + (500 / 2d), 50 + (500 / 2d)), null)
					.stream().sorted(new Object() {
						Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
							return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
						}
					}.compareDistOf(50, 100, 50)).collect(Collectors.toList());
			for (Entity entityiterator : _entfound) {
				if (!(entityiterator instanceof PlayerEntity)) {
					if (!entityiterator.world.isRemote())
						entityiterator.remove();
				}
			}
		}
		if (world instanceof World) {
			((World) world).getGameRules().get(GameRules.DO_MOB_SPAWNING).set((false), ((World) world).getServer());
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
				{
					Entity _ent = entity;
					_ent.setPositionAndUpdate(0, 150, 0);
					if (_ent instanceof ServerPlayerEntity) {
						((ServerPlayerEntity) _ent).connection.setPlayerLocation(0, 150, 0, _ent.rotationYaw, _ent.rotationPitch,
								Collections.emptySet());
					}
				}
				if (entity instanceof LivingEntity)
					((LivingEntity) entity).addPotionEffect(new EffectInstance(Effects.SLOW_FALLING, (int) 400, (int) 2, (false), (false)));
				if (world instanceof ServerWorld) {
					Template template = ((ServerWorld) world).getStructureTemplateManager()
							.getTemplateDefaulted(new ResourceLocation("mod_ilx", "slaproyaleplace40"));
					if (template != null) {
						template.func_237144_a_((ServerWorld) world, new BlockPos(-21, 100, -21),
								new PlacementSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
								((World) world).rand);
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
						for (int index0 = 0; index0 < (int) (31 - world.getPlayers().size()); index0++) {
							SpawnrandomentityProcedure.executeProcedure(Stream
									.of(new AbstractMap.SimpleEntry<>("world", world), new AbstractMap.SimpleEntry<>("x", (Math.random() * 40 - 20)),
											new AbstractMap.SimpleEntry<>("y", 150), new AbstractMap.SimpleEntry<>("z", (Math.random() * 40 - 20)))
									.collect(HashMap::new, (_m, _e) -> _m.put(_e.getKey(), _e.getValue()), Map::putAll));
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
								{
									List<Entity> _entfound = world.getEntitiesWithinAABB(Entity.class, new AxisAlignedBB(50 - (500 / 2d),
											150 - (500 / 2d), 50 - (500 / 2d), 50 + (500 / 2d), 150 + (500 / 2d), 50 + (500 / 2d)), null).stream()
											.sorted(new Object() {
												Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
													return Comparator
															.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
												}
											}.compareDistOf(50, 150, 50)).collect(Collectors.toList());
									for (Entity entityiterator : _entfound) {
										if (entityiterator instanceof LivingEntity)
											((LivingEntity) entityiterator)
													.addPotionEffect(new EffectInstance(Effects.SLOW_FALLING, (int) 400, (int) 1, (false), (false)));
										if (entityiterator instanceof LivingEntity)
											((LivingEntity) entityiterator).addPotionEffect(
													new EffectInstance(SlaproyaleinPotionEffect.potion, (int) 999999, (int) 1, (false), (false)));
										if (!(entityiterator instanceof PlayerEntity)) {
											if (Math.random() < 0.5) {
												if (Math.random() < 0.5) {
													entityiterator.setCustomName(new StringTextComponent("stupid"));
												} else {
													entityiterator.setCustomName(new StringTextComponent("hevos hullu"));
												}
											} else {
												if (Math.random() < 0.5) {
													entityiterator.setCustomName(new StringTextComponent("voittaja"));
												} else {
													if (Math.random() < 0.5) {
														entityiterator.setCustomName(new StringTextComponent("ultra pro"));
													} else {
														entityiterator.setCustomName(new StringTextComponent("noob"));
													}
												}
											}
										}
									}
								}
								MinecraftForge.EVENT_BUS.unregister(this);
							}
						}.start(world, (int) 1);
						ModIlxModVariables.WorldVariables.get(world).entititiesalive = 30;
						ModIlxModVariables.WorldVariables.get(world).syncData(world);
						MinecraftForge.EVENT_BUS.unregister(this);
					}
				}.start(world, (int) 20);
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
						if (entity.isAlive() && ModIlxModVariables.WorldVariables.get(world).entititiesalive <= 5) {
							if (!(ModIlxModVariables.WorldVariables.get(world).entititiesalive <= 1)) {
								for (int index1 = 0; index1 < (int) (ModIlxModVariables.WorldVariables.get(world).entititiesalive - 1); index1++) {
									SpawnrandomentityProcedure.executeProcedure(Stream.of(new AbstractMap.SimpleEntry<>("world", world),
											new AbstractMap.SimpleEntry<>("x", (Math.random() * 40 - 20)), new AbstractMap.SimpleEntry<>("y", 150),
											new AbstractMap.SimpleEntry<>("z", (Math.random() * 40 - 20)))
											.collect(HashMap::new, (_m, _e) -> _m.put(_e.getKey(), _e.getValue()), Map::putAll));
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
										{
											List<Entity> _entfound = world
													.getEntitiesWithinAABB(Entity.class, new AxisAlignedBB(50 - (500 / 2d), 150 - (500 / 2d),
															50 - (500 / 2d), 50 + (500 / 2d), 150 + (500 / 2d), 50 + (500 / 2d)), null)
													.stream().sorted(new Object() {
														Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
															return Comparator.comparing(
																	(Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
														}
													}.compareDistOf(50, 150, 50)).collect(Collectors.toList());
											for (Entity entityiterator : _entfound) {
												if (!(new Object() {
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
												}.check(entityiterator))) {
													if (entityiterator instanceof LivingEntity)
														((LivingEntity) entityiterator).addPotionEffect(
																new EffectInstance(Effects.SLOW_FALLING, (int) 400, (int) 1, (false), (false)));
													if (entityiterator instanceof LivingEntity)
														((LivingEntity) entityiterator).addPotionEffect(new EffectInstance(
																SlaproyaleinPotionEffect.potion, (int) 999999, (int) 1, (false), (false)));
													if (!(entityiterator instanceof PlayerEntity)) {
														entityiterator.setCustomName(new StringTextComponent("a"));
													}
												}
											}
										}
										MinecraftForge.EVENT_BUS.unregister(this);
									}
								}.start(world, (int) 1);
							}
						}
						MinecraftForge.EVENT_BUS.unregister(this);
					}
				}.start(world, (int) 500);
				MinecraftForge.EVENT_BUS.unregister(this);
			}
		}.start(world, (int) 40);
	}
}

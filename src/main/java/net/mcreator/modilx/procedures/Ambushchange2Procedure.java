package net.mcreator.modilx.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.common.MinecraftForge;

import net.minecraft.world.server.ServerWorld;
import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.util.math.RayTraceContext;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.EffectInstance;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.MobEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ILivingEntityData;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.potion.CooldownPotionEffect;
import net.mcreator.modilx.entity.AmbushentityEntity;
import net.mcreator.modilx.entity.Ambush2Entity;
import net.mcreator.modilx.ModIlxMod;

import java.util.function.Function;
import java.util.Map;
import java.util.Comparator;
import java.util.Collection;

public class Ambushchange2Procedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure Ambushchange2!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure Ambushchange2!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure Ambushchange2!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure Ambushchange2!");
			return;
		}
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure Ambushchange2!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		Entity entity = (Entity) dependencies.get("entity");
		if (!(new Object() {
			boolean check(Entity _entity) {
				if (_entity instanceof LivingEntity) {
					Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
					for (EffectInstance effect : effects) {
						if (effect.getPotion() == CooldownPotionEffect.potion)
							return true;
					}
				}
				return false;
			}
		}.check(entity))) {
			if (Math.random() < 0.002) {
				if (entity instanceof LivingEntity)
					((LivingEntity) entity).addPotionEffect(new EffectInstance(CooldownPotionEffect.potion, (int) 200, (int) 1, (false), (false)));
				if (world instanceof ServerWorld) {
					Entity entityToSpawn = new AmbushentityEntity.CustomEntity(AmbushentityEntity.entity, (World) world);
					entityToSpawn
							.setLocationAndAngles(
									(entity.world.rayTraceBlocks(
											new RayTraceContext(entity.getEyePosition(1f),
													entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
															entity.getLook(1f).z * 5),
													RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
											.getPos().getX()),
									y,
									(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
											entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
													entity.getLook(1f).z * 5),
											RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ() - 50),
									(float) 0, (float) 0);
					entityToSpawn.setRenderYawOffset((float) 0);
					entityToSpawn.setRotationYawHead((float) 0);
					if (entityToSpawn instanceof MobEntity)
						((MobEntity) entityToSpawn).onInitialSpawn((ServerWorld) world, world.getDifficultyForLocation(entityToSpawn.getPosition()),
								SpawnReason.MOB_SUMMONED, (ILivingEntityData) null, (CompoundNBT) null);
					world.addEntity(entityToSpawn);
				}
				if (((Entity) world.getEntitiesWithinAABB(PlayerEntity.class,
						new AxisAlignedBB(x - (100 / 2d), y - (100 / 2d), z - (100 / 2d), x + (100 / 2d), y + (100 / 2d), z + (100 / 2d)), null)
						.stream().sorted(new Object() {
							Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
								return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
							}
						}.compareDistOf(x, y, z)).findFirst().orElse(null)) != null) {
					if (world instanceof World && !world.isRemote()) {
						((World) world).playSound(null, new BlockPos(x, y, z),
								(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:ambush")),
								SoundCategory.NEUTRAL, (float) 2, (float) 1);
					} else {
						((World) world).playSound(x, y, z,
								(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:ambush")),
								SoundCategory.NEUTRAL, (float) 2, (float) 1, false);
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
						if (world instanceof ServerWorld) {
							Entity entityToSpawn = new Ambush2Entity.CustomEntity(Ambush2Entity.entity, (World) world);
							entityToSpawn.setLocationAndAngles(
									(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
											entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
													entity.getLook(1f).z * 5),
											RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX()),
									y,
									(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
											entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
													entity.getLook(1f).z * 5),
											RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ() + 50),
									(float) 0, (float) 0);
							entityToSpawn.setRenderYawOffset((float) 0);
							entityToSpawn.setRotationYawHead((float) 0);
							if (entityToSpawn instanceof MobEntity)
								((MobEntity) entityToSpawn).onInitialSpawn((ServerWorld) world,
										world.getDifficultyForLocation(entityToSpawn.getPosition()), SpawnReason.MOB_SUMMONED,
										(ILivingEntityData) null, (CompoundNBT) null);
							world.addEntity(entityToSpawn);
						}
						if (((Entity) world.getEntitiesWithinAABB(PlayerEntity.class,
								new AxisAlignedBB(x - (100 / 2d), y - (100 / 2d), z - (100 / 2d), x + (100 / 2d), y + (100 / 2d), z + (100 / 2d)),
								null).stream().sorted(new Object() {
									Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
										return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
									}
								}.compareDistOf(x, y, z)).findFirst().orElse(null)) != null) {
							if (world instanceof World && !world.isRemote()) {
								((World) world).playSound(null, new BlockPos(x, y, z),
										(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:ambush")),
										SoundCategory.NEUTRAL, (float) 2, (float) 1);
							} else {
								((World) world).playSound(x, y, z,
										(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:ambush")),
										SoundCategory.NEUTRAL, (float) 2, (float) 1, false);
							}
						}
						if (Math.random() < 0.9) {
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
										Entity entityToSpawn = new AmbushentityEntity.CustomEntity(AmbushentityEntity.entity, (World) world);
										entityToSpawn
												.setLocationAndAngles(
														(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																		entity.getLook(1f).z * 5),
																RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
																.getX()),
														y,
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ() - 50),
														(float) 0, (float) 0);
										entityToSpawn.setRenderYawOffset((float) 0);
										entityToSpawn.setRotationYawHead((float) 0);
										if (entityToSpawn instanceof MobEntity)
											((MobEntity) entityToSpawn).onInitialSpawn((ServerWorld) world,
													world.getDifficultyForLocation(entityToSpawn.getPosition()), SpawnReason.MOB_SUMMONED,
													(ILivingEntityData) null, (CompoundNBT) null);
										world.addEntity(entityToSpawn);
									}
									if (((Entity) world
											.getEntitiesWithinAABB(PlayerEntity.class, new AxisAlignedBB(x - (100 / 2d), y - (100 / 2d),
													z - (100 / 2d), x + (100 / 2d), y + (100 / 2d), z + (100 / 2d)), null)
											.stream().sorted(new Object() {
												Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
													return Comparator
															.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
												}
											}.compareDistOf(x, y, z)).findFirst().orElse(null)) != null) {
										if (world instanceof World && !world.isRemote()) {
											((World) world).playSound(null, new BlockPos(x, y, z),
													(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
															.getValue(new ResourceLocation("mod_ilx:ambush")),
													SoundCategory.NEUTRAL, (float) 2, (float) 1);
										} else {
											((World) world).playSound(x, y, z,
													(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
															.getValue(new ResourceLocation("mod_ilx:ambush")),
													SoundCategory.NEUTRAL, (float) 2, (float) 1, false);
										}
									}
									if (Math.random() < 0.9) {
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
													Entity entityToSpawn = new Ambush2Entity.CustomEntity(Ambush2Entity.entity, (World) world);
													entityToSpawn.setLocationAndAngles(
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()),
															y,
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ() + 50),
															(float) 0, (float) 0);
													entityToSpawn.setRenderYawOffset((float) 0);
													entityToSpawn.setRotationYawHead((float) 0);
													if (entityToSpawn instanceof MobEntity)
														((MobEntity) entityToSpawn).onInitialSpawn((ServerWorld) world,
																world.getDifficultyForLocation(entityToSpawn.getPosition()), SpawnReason.MOB_SUMMONED,
																(ILivingEntityData) null, (CompoundNBT) null);
													world.addEntity(entityToSpawn);
												}
												if (((Entity) world
														.getEntitiesWithinAABB(PlayerEntity.class, new AxisAlignedBB(x - (100 / 2d), y - (100 / 2d),
																z - (100 / 2d), x + (100 / 2d), y + (100 / 2d), z + (100 / 2d)), null)
														.stream().sorted(new Object() {
															Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																return Comparator.comparing(
																		(Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
															}
														}.compareDistOf(x, y, z)).findFirst().orElse(null)) != null) {
													if (world instanceof World && !world.isRemote()) {
														((World) world).playSound(null, new BlockPos(x, y, z),
																(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
																		.getValue(new ResourceLocation("mod_ilx:ambush")),
																SoundCategory.NEUTRAL, (float) 2, (float) 1);
													} else {
														((World) world).playSound(x, y, z,
																(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
																		.getValue(new ResourceLocation("mod_ilx:ambush")),
																SoundCategory.NEUTRAL, (float) 2, (float) 1, false);
													}
												}
												if (Math.random() < 0.8) {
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
																Entity entityToSpawn = new AmbushentityEntity.CustomEntity(AmbushentityEntity.entity,
																		(World) world);
																entityToSpawn.setLocationAndAngles(
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getX()),
																		y,
																		(entity.world
																				.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity))
																				.getPos().getZ() - 50),
																		(float) 0, (float) 0);
																entityToSpawn.setRenderYawOffset((float) 0);
																entityToSpawn.setRotationYawHead((float) 0);
																if (entityToSpawn instanceof MobEntity)
																	((MobEntity) entityToSpawn).onInitialSpawn((ServerWorld) world,
																			world.getDifficultyForLocation(entityToSpawn.getPosition()),
																			SpawnReason.MOB_SUMMONED, (ILivingEntityData) null, (CompoundNBT) null);
																world.addEntity(entityToSpawn);
															}
															if (((Entity) world
																	.getEntitiesWithinAABB(PlayerEntity.class,
																			new AxisAlignedBB(x - (100 / 2d), y - (100 / 2d), z - (100 / 2d),
																					x + (100 / 2d), y + (100 / 2d), z + (100 / 2d)),
																			null)
																	.stream().sorted(new Object() {
																		Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																			return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd
																					.getDistanceSq(_x, _y, _z)));
																		}
																	}.compareDistOf(x, y, z)).findFirst().orElse(null)) != null) {
																if (world instanceof World && !world.isRemote()) {
																	((World) world).playSound(null, new BlockPos(x, y, z),
																			(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
																					.getValue(new ResourceLocation("mod_ilx:ambush")),
																			SoundCategory.NEUTRAL, (float) 2, (float) 1);
																} else {
																	((World) world).playSound(x, y, z,
																			(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
																					.getValue(new ResourceLocation("mod_ilx:ambush")),
																			SoundCategory.NEUTRAL, (float) 2, (float) 1, false);
																}
															}
															if (Math.random() < 0.8) {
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
																			Entity entityToSpawn = new Ambush2Entity.CustomEntity(
																					Ambush2Entity.entity, (World) world);
																			entityToSpawn.setLocationAndAngles(
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getX()),
																					y,
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getZ() + 50),
																					(float) 0, (float) 0);
																			entityToSpawn.setRenderYawOffset((float) 0);
																			entityToSpawn.setRotationYawHead((float) 0);
																			if (entityToSpawn instanceof MobEntity)
																				((MobEntity) entityToSpawn).onInitialSpawn((ServerWorld) world,
																						world.getDifficultyForLocation(entityToSpawn.getPosition()),
																						SpawnReason.MOB_SUMMONED, (ILivingEntityData) null,
																						(CompoundNBT) null);
																			world.addEntity(entityToSpawn);
																		}
																		if (((Entity) world.getEntitiesWithinAABB(PlayerEntity.class,
																				new AxisAlignedBB(x - (100 / 2d), y - (100 / 2d), z - (100 / 2d),
																						x + (100 / 2d), y + (100 / 2d), z + (100 / 2d)),
																				null).stream().sorted(new Object() {
																					Comparator<Entity> compareDistOf(double _x, double _y,
																							double _z) {
																						return Comparator.comparing(
																								(Function<Entity, Double>) (_entcnd -> _entcnd
																										.getDistanceSq(_x, _y, _z)));
																					}
																				}.compareDistOf(x, y, z)).findFirst().orElse(null)) != null) {
																			if (world instanceof World && !world.isRemote()) {
																				((World) world).playSound(null, new BlockPos(x, y, z),
																						(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
																								.getValue(new ResourceLocation("mod_ilx:ambush")),
																						SoundCategory.NEUTRAL, (float) 2, (float) 1);
																			} else {
																				((World) world).playSound(x, y, z,
																						(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
																								.getValue(new ResourceLocation("mod_ilx:ambush")),
																						SoundCategory.NEUTRAL, (float) 2, (float) 1, false);
																			}
																		}
																		if (Math.random() < 0.7) {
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
																						Entity entityToSpawn = new AmbushentityEntity.CustomEntity(
																								AmbushentityEntity.entity, (World) world);
																						entityToSpawn.setLocationAndAngles(
																								(entity.world.rayTraceBlocks(
																										new RayTraceContext(entity.getEyePosition(1f),
																												entity.getEyePosition(1f).add(
																														entity.getLook(1f).x * 5,
																														entity.getLook(1f).y * 5,
																														entity.getLook(1f).z * 5),
																												RayTraceContext.BlockMode.OUTLINE,
																												RayTraceContext.FluidMode.NONE,
																												entity))
																										.getPos().getX()),
																								y,
																								(entity.world.rayTraceBlocks(
																										new RayTraceContext(entity.getEyePosition(1f),
																												entity.getEyePosition(1f).add(
																														entity.getLook(1f).x * 5,
																														entity.getLook(1f).y * 5,
																														entity.getLook(1f).z * 5),
																												RayTraceContext.BlockMode.OUTLINE,
																												RayTraceContext.FluidMode.NONE,
																												entity))
																										.getPos().getZ() - 50),
																								(float) 0, (float) 0);
																						entityToSpawn.setRenderYawOffset((float) 0);
																						entityToSpawn.setRotationYawHead((float) 0);
																						if (entityToSpawn instanceof MobEntity)
																							((MobEntity) entityToSpawn).onInitialSpawn(
																									(ServerWorld) world,
																									world.getDifficultyForLocation(
																											entityToSpawn.getPosition()),
																									SpawnReason.MOB_SUMMONED,
																									(ILivingEntityData) null, (CompoundNBT) null);
																						world.addEntity(entityToSpawn);
																					}
																					if (((Entity) world
																							.getEntitiesWithinAABB(PlayerEntity.class,
																									new AxisAlignedBB(x - (100 / 2d), y - (100 / 2d),
																											z - (100 / 2d), x + (100 / 2d),
																											y + (100 / 2d), z + (100 / 2d)),
																									null)
																							.stream().sorted(new Object() {
																								Comparator<Entity> compareDistOf(double _x, double _y,
																										double _z) {
																									return Comparator.comparing(
																											(Function<Entity, Double>) (_entcnd -> _entcnd
																													.getDistanceSq(_x, _y, _z)));
																								}
																							}.compareDistOf(x, y, z)).findFirst()
																							.orElse(null)) != null) {
																						if (world instanceof World && !world.isRemote()) {
																							((World) world).playSound(null, new BlockPos(x, y, z),
																									(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
																											.getValue(new ResourceLocation(
																													"mod_ilx:ambush")),
																									SoundCategory.NEUTRAL, (float) 2, (float) 1);
																						} else {
																							((World) world).playSound(x, y, z,
																									(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
																											.getValue(new ResourceLocation(
																													"mod_ilx:ambush")),
																									SoundCategory.NEUTRAL, (float) 2, (float) 1,
																									false);
																						}
																					}
																					if (Math.random() < 0.6) {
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
																									Entity entityToSpawn = new Ambush2Entity.CustomEntity(
																											Ambush2Entity.entity, (World) world);
																									entityToSpawn.setLocationAndAngles((entity.world
																											.rayTraceBlocks(new RayTraceContext(
																													entity.getEyePosition(1f),
																													entity.getEyePosition(1f).add(
																															entity.getLook(1f).x * 5,
																															entity.getLook(1f).y * 5,
																															entity.getLook(1f).z * 5),
																													RayTraceContext.BlockMode.OUTLINE,
																													RayTraceContext.FluidMode.NONE,
																													entity))
																											.getPos().getX()), y,
																											(entity.world.rayTraceBlocks(
																													new RayTraceContext(
																															entity.getEyePosition(1f),
																															entity.getEyePosition(1f)
																																	.add(entity
																																			.getLook(
																																					1f).x
																																			* 5,
																																			entity.getLook(
																																					1f).y
																																					* 5,
																																			entity.getLook(
																																					1f).z
																																					* 5),
																															RayTraceContext.BlockMode.OUTLINE,
																															RayTraceContext.FluidMode.NONE,
																															entity))
																													.getPos().getZ() + 50),
																											(float) 0, (float) 0);
																									entityToSpawn.setRenderYawOffset((float) 0);
																									entityToSpawn.setRotationYawHead((float) 0);
																									if (entityToSpawn instanceof MobEntity)
																										((MobEntity) entityToSpawn).onInitialSpawn(
																												(ServerWorld) world,
																												world.getDifficultyForLocation(
																														entityToSpawn.getPosition()),
																												SpawnReason.MOB_SUMMONED,
																												(ILivingEntityData) null,
																												(CompoundNBT) null);
																									world.addEntity(entityToSpawn);
																								}
																								if (((Entity) world.getEntitiesWithinAABB(
																										PlayerEntity.class,
																										new AxisAlignedBB(x - (100 / 2d),
																												y - (100 / 2d), z - (100 / 2d),
																												x + (100 / 2d), y + (100 / 2d),
																												z + (100 / 2d)),
																										null).stream().sorted(new Object() {
																											Comparator<Entity> compareDistOf(
																													double _x, double _y, double _z) {
																												return Comparator.comparing(
																														(Function<Entity, Double>) (_entcnd -> _entcnd
																																.getDistanceSq(_x, _y,
																																		_z)));
																											}
																										}.compareDistOf(x, y, z)).findFirst()
																										.orElse(null)) != null) {
																									if (world instanceof World && !world.isRemote()) {
																										((World) world).playSound(null,
																												new BlockPos(x, y, z),
																												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
																														.getValue(
																																new ResourceLocation(
																																		"mod_ilx:ambush")),
																												SoundCategory.NEUTRAL, (float) 2,
																												(float) 1);
																									} else {
																										((World) world).playSound(x, y, z,
																												(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
																														.getValue(
																																new ResourceLocation(
																																		"mod_ilx:ambush")),
																												SoundCategory.NEUTRAL, (float) 2,
																												(float) 1, false);
																									}
																								}
																								if (Math.random() < 0.6) {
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
																											if (world instanceof ServerWorld) {
																												Entity entityToSpawn = new AmbushentityEntity.CustomEntity(
																														AmbushentityEntity.entity,
																														(World) world);
																												entityToSpawn.setLocationAndAngles(
																														(entity.world.rayTraceBlocks(
																																new RayTraceContext(
																																		entity.getEyePosition(
																																				1f),
																																		entity.getEyePosition(
																																				1f)
																																				.add(entity
																																						.getLook(
																																								1f).x
																																						* 5,
																																						entity.getLook(
																																								1f).y
																																								* 5,
																																						entity.getLook(
																																								1f).z
																																								* 5),
																																		RayTraceContext.BlockMode.OUTLINE,
																																		RayTraceContext.FluidMode.NONE,
																																		entity))
																																.getPos().getX()),
																														y,
																														(entity.world.rayTraceBlocks(
																																new RayTraceContext(
																																		entity.getEyePosition(
																																				1f),
																																		entity.getEyePosition(
																																				1f)
																																				.add(entity
																																						.getLook(
																																								1f).x
																																						* 5,
																																						entity.getLook(
																																								1f).y
																																								* 5,
																																						entity.getLook(
																																								1f).z
																																								* 5),
																																		RayTraceContext.BlockMode.OUTLINE,
																																		RayTraceContext.FluidMode.NONE,
																																		entity))
																																.getPos().getZ()
																																- 50),
																														(float) 0, (float) 0);
																												entityToSpawn.setRenderYawOffset(
																														(float) 0);
																												entityToSpawn.setRotationYawHead(
																														(float) 0);
																												if (entityToSpawn instanceof MobEntity)
																													((MobEntity) entityToSpawn)
																															.onInitialSpawn(
																																	(ServerWorld) world,
																																	world.getDifficultyForLocation(
																																			entityToSpawn
																																					.getPosition()),
																																	SpawnReason.MOB_SUMMONED,
																																	(ILivingEntityData) null,
																																	(CompoundNBT) null);
																												world.addEntity(entityToSpawn);
																											}
																											if (((Entity) world.getEntitiesWithinAABB(
																													PlayerEntity.class,
																													new AxisAlignedBB(x - (100 / 2d),
																															y - (100 / 2d),
																															z - (100 / 2d),
																															x + (100 / 2d),
																															y + (100 / 2d),
																															z + (100 / 2d)),
																													null).stream()
																													.sorted(new Object() {
																														Comparator<Entity> compareDistOf(
																																double _x, double _y,
																																double _z) {
																															return Comparator
																																	.comparing(
																																			(Function<Entity, Double>) (_entcnd -> _entcnd
																																					.getDistanceSq(
																																							_x,
																																							_y,
																																							_z)));
																														}
																													}.compareDistOf(x, y, z))
																													.findFirst()
																													.orElse(null)) != null) {
																												if (world instanceof World
																														&& !world.isRemote()) {
																													((World) world).playSound(null,
																															new BlockPos(x, y, z),
																															(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
																																	.getValue(
																																			new ResourceLocation(
																																					"mod_ilx:ambush")),
																															SoundCategory.NEUTRAL,
																															(float) 2, (float) 1);
																												} else {
																													((World) world).playSound(x, y, z,
																															(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
																																	.getValue(
																																			new ResourceLocation(
																																					"mod_ilx:ambush")),
																															SoundCategory.NEUTRAL,
																															(float) 2, (float) 1,
																															false);
																												}
																											}
																											if (Math.random() < 0.6) {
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
																														if (world instanceof ServerWorld) {
																															Entity entityToSpawn = new Ambush2Entity.CustomEntity(
																																	Ambush2Entity.entity,
																																	(World) world);
																															entityToSpawn
																																	.setLocationAndAngles(
																																			(entity.world
																																					.rayTraceBlocks(
																																							new RayTraceContext(
																																									entity.getEyePosition(
																																											1f),
																																									entity.getEyePosition(
																																											1f)
																																											.add(entity
																																													.getLook(
																																															1f).x
																																													* 5,
																																													entity.getLook(
																																															1f).y
																																															* 5,
																																													entity.getLook(
																																															1f).z
																																															* 5),
																																									RayTraceContext.BlockMode.OUTLINE,
																																									RayTraceContext.FluidMode.NONE,
																																									entity))
																																					.getPos()
																																					.getX()),
																																			y,
																																			(entity.world
																																					.rayTraceBlocks(
																																							new RayTraceContext(
																																									entity.getEyePosition(
																																											1f),
																																									entity.getEyePosition(
																																											1f)
																																											.add(entity
																																													.getLook(
																																															1f).x
																																													* 5,
																																													entity.getLook(
																																															1f).y
																																															* 5,
																																													entity.getLook(
																																															1f).z
																																															* 5),
																																									RayTraceContext.BlockMode.OUTLINE,
																																									RayTraceContext.FluidMode.NONE,
																																									entity))
																																					.getPos()
																																					.getZ()
																																					+ 50),
																																			(float) 0,
																																			(float) 0);
																															entityToSpawn
																																	.setRenderYawOffset(
																																			(float) 0);
																															entityToSpawn
																																	.setRotationYawHead(
																																			(float) 0);
																															if (entityToSpawn instanceof MobEntity)
																																((MobEntity) entityToSpawn)
																																		.onInitialSpawn(
																																				(ServerWorld) world,
																																				world.getDifficultyForLocation(
																																						entityToSpawn
																																								.getPosition()),
																																				SpawnReason.MOB_SUMMONED,
																																				(ILivingEntityData) null,
																																				(CompoundNBT) null);
																															world.addEntity(
																																	entityToSpawn);
																														}
																														if (((Entity) world
																																.getEntitiesWithinAABB(
																																		PlayerEntity.class,
																																		new AxisAlignedBB(
																																				x - (100 / 2d),
																																				y - (100 / 2d),
																																				z - (100 / 2d),
																																				x + (100 / 2d),
																																				y + (100 / 2d),
																																				z + (100 / 2d)),
																																		null)
																																.stream()
																																.sorted(new Object() {
																																	Comparator<Entity> compareDistOf(
																																			double _x,
																																			double _y,
																																			double _z) {
																																		return Comparator
																																				.comparing(
																																						(Function<Entity, Double>) (_entcnd -> _entcnd
																																								.getDistanceSq(
																																										_x,
																																										_y,
																																										_z)));
																																	}
																																}.compareDistOf(x, y,
																																		z))
																																.findFirst()
																																.orElse(null)) != null) {
																															if (world instanceof World
																																	&& !world
																																			.isRemote()) {
																																((World) world)
																																		.playSound(
																																				null,
																																				new BlockPos(
																																						x,
																																						y,
																																						z),
																																				(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
																																						.getValue(
																																								new ResourceLocation(
																																										"mod_ilx:ambush")),
																																				SoundCategory.NEUTRAL,
																																				(float) 2,
																																				(float) 1);
																															} else {
																																((World) world)
																																		.playSound(x,
																																				y, z,
																																				(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
																																						.getValue(
																																								new ResourceLocation(
																																										"mod_ilx:ambush")),
																																				SoundCategory.NEUTRAL,
																																				(float) 2,
																																				(float) 1,
																																				false);
																															}
																														}
																														if (Math.random() < 0.6) {
																															new Object() {
																																private int ticks = 0;
																																private float waitTicks;
																																private IWorld world;

																																public void start(
																																		IWorld world,
																																		int waitTicks) {
																																	this.waitTicks = waitTicks;
																																	MinecraftForge.EVENT_BUS
																																			.register(
																																					this);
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
																																	if (world instanceof ServerWorld) {
																																		Entity entityToSpawn = new AmbushentityEntity.CustomEntity(
																																				AmbushentityEntity.entity,
																																				(World) world);
																																		entityToSpawn
																																				.setLocationAndAngles(
																																						(entity.world
																																								.rayTraceBlocks(
																																										new RayTraceContext(
																																												entity.getEyePosition(
																																														1f),
																																												entity.getEyePosition(
																																														1f)
																																														.add(entity
																																																.getLook(
																																																		1f).x
																																																* 5,
																																																entity.getLook(
																																																		1f).y
																																																		* 5,
																																																entity.getLook(
																																																		1f).z
																																																		* 5),
																																												RayTraceContext.BlockMode.OUTLINE,
																																												RayTraceContext.FluidMode.NONE,
																																												entity))
																																								.getPos()
																																								.getX()),
																																						y,
																																						(entity.world
																																								.rayTraceBlocks(
																																										new RayTraceContext(
																																												entity.getEyePosition(
																																														1f),
																																												entity.getEyePosition(
																																														1f)
																																														.add(entity
																																																.getLook(
																																																		1f).x
																																																* 5,
																																																entity.getLook(
																																																		1f).y
																																																		* 5,
																																																entity.getLook(
																																																		1f).z
																																																		* 5),
																																												RayTraceContext.BlockMode.OUTLINE,
																																												RayTraceContext.FluidMode.NONE,
																																												entity))
																																								.getPos()
																																								.getZ()
																																								- 50),
																																						(float) 0,
																																						(float) 0);
																																		entityToSpawn
																																				.setRenderYawOffset(
																																						(float) 0);
																																		entityToSpawn
																																				.setRotationYawHead(
																																						(float) 0);
																																		if (entityToSpawn instanceof MobEntity)
																																			((MobEntity) entityToSpawn)
																																					.onInitialSpawn(
																																							(ServerWorld) world,
																																							world.getDifficultyForLocation(
																																									entityToSpawn
																																											.getPosition()),
																																							SpawnReason.MOB_SUMMONED,
																																							(ILivingEntityData) null,
																																							(CompoundNBT) null);
																																		world.addEntity(
																																				entityToSpawn);
																																	}
																																	if (((Entity) world
																																			.getEntitiesWithinAABB(
																																					PlayerEntity.class,
																																					new AxisAlignedBB(
																																							x - (100 / 2d),
																																							y - (100 / 2d),
																																							z - (100 / 2d),
																																							x + (100 / 2d),
																																							y + (100 / 2d),
																																							z + (100 / 2d)),
																																					null)
																																			.stream()
																																			.sorted(new Object() {
																																				Comparator<Entity> compareDistOf(
																																						double _x,
																																						double _y,
																																						double _z) {
																																					return Comparator
																																							.comparing(
																																									(Function<Entity, Double>) (_entcnd -> _entcnd
																																											.getDistanceSq(
																																													_x,
																																													_y,
																																													_z)));
																																				}
																																			}.compareDistOf(
																																					x,
																																					y,
																																					z))
																																			.findFirst()
																																			.orElse(null)) != null) {
																																		if (world instanceof World
																																				&& !world
																																						.isRemote()) {
																																			((World) world)
																																					.playSound(
																																							null,
																																							new BlockPos(
																																									x,
																																									y,
																																									z),
																																							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
																																									.getValue(
																																											new ResourceLocation(
																																													"mod_ilx:ambush")),
																																							SoundCategory.NEUTRAL,
																																							(float) 2,
																																							(float) 1);
																																		} else {
																																			((World) world)
																																					.playSound(
																																							x,
																																							y,
																																							z,
																																							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
																																									.getValue(
																																											new ResourceLocation(
																																													"mod_ilx:ambush")),
																																							SoundCategory.NEUTRAL,
																																							(float) 2,
																																							(float) 1,
																																							false);
																																		}
																																	}
																																	MinecraftForge.EVENT_BUS
																																			.unregister(
																																					this);
																																}
																															}.start(world, (int) 80);
																														}
																														MinecraftForge.EVENT_BUS
																																.unregister(this);
																													}
																												}.start(world, (int) 80);
																											}
																											MinecraftForge.EVENT_BUS.unregister(this);
																										}
																									}.start(world, (int) 80);
																								}
																								MinecraftForge.EVENT_BUS.unregister(this);
																							}
																						}.start(world, (int) 80);
																					}
																					MinecraftForge.EVENT_BUS.unregister(this);
																				}
																			}.start(world, (int) 80);
																		}
																		MinecraftForge.EVENT_BUS.unregister(this);
																	}
																}.start(world, (int) 80);
															}
															MinecraftForge.EVENT_BUS.unregister(this);
														}
													}.start(world, (int) 80);
												}
												MinecraftForge.EVENT_BUS.unregister(this);
											}
										}.start(world, (int) 80);
									}
									MinecraftForge.EVENT_BUS.unregister(this);
								}
							}.start(world, (int) 80);
						}
						MinecraftForge.EVENT_BUS.unregister(this);
					}
				}.start(world, (int) 80);
			}
		}
	}
}

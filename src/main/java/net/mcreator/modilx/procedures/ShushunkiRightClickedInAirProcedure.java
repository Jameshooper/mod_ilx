package net.mcreator.modilx.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.common.MinecraftForge;

import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.world.GameType;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.util.math.RayTraceContext;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.Effects;
import net.minecraft.potion.EffectInstance;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.MobEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;
import net.minecraft.client.network.play.NetworkPlayerInfo;
import net.minecraft.client.entity.player.AbstractClientPlayerEntity;
import net.minecraft.client.Minecraft;

import net.mcreator.modilx.potion.StopPotionEffect;
import net.mcreator.modilx.potion.CooldownPotionEffect;
import net.mcreator.modilx.ModIlxMod;

import java.util.stream.Stream;
import java.util.function.Function;
import java.util.Map;
import java.util.HashMap;
import java.util.Comparator;
import java.util.Collections;
import java.util.Collection;
import java.util.AbstractMap;

public class ShushunkiRightClickedInAirProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure ShushunkiRightClickedInAir!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure ShushunkiRightClickedInAir!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure ShushunkiRightClickedInAir!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure ShushunkiRightClickedInAir!");
			return;
		}
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure ShushunkiRightClickedInAir!");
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
			if (((Entity) world
					.getEntitiesWithinAABB(LivingEntity.class,
							new AxisAlignedBB(
									(entity.world.rayTraceBlocks(
											new RayTraceContext(entity.getEyePosition(1f),
													entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
															entity.getLook(1f).z * 5),
													RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
											.getPos().getX()) - (8 / 2d),
									(entity.world
											.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
													entity.getEyePosition(1f)
															.add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
													RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
											.getPos().getY())
											- (8 / 2d),
									(entity.world
											.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
													entity.getEyePosition(1f)
															.add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
													RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
											.getPos().getZ())
											- (8 / 2d),
									(entity.world
											.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
													entity.getEyePosition(1f)
															.add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
													RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
											.getPos().getX()) + (8 / 2d),
									(entity.world
											.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
													entity.getEyePosition(1f)
															.add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
													RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
											.getPos().getY()) + (8 / 2d),
									(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
											entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
													entity.getLook(1f).z * 5),
											RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ()) + (8 / 2d)),
							null)
					.stream().sorted(new Object() {
						Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
							return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
						}
					}.compareDistOf(
							(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
									entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
									RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX()),
							(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
									entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
									RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getY()),
							(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
									entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
									RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())))
					.findFirst().orElse(null)) != null) {
				if ((((Entity) world
						.getEntitiesWithinAABB(LivingEntity.class,
								new AxisAlignedBB(
										(entity.world.rayTraceBlocks(
												new RayTraceContext(entity.getEyePosition(1f),
														entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																entity.getLook(1f).z * 5),
														RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
												.getPos().getX()) - (8 / 2d),
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getY())
												- (8 / 2d),
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())
												- (8 / 2d),
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX())
												+ (8 / 2d),
										(entity.world
												.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
														entity.getEyePosition(1f)
																.add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
														RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
												.getPos().getY()) + (8 / 2d),
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())
												+ (8 / 2d)),
								null)
						.stream().sorted(new Object() {
							Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
								return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
							}
						}.compareDistOf(
								(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
										entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
										RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX()),
								(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
										entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
										RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getY()),
								(entity.world
										.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
										.getPos().getZ())))
						.findFirst().orElse(null)) instanceof MobEntity
						|| ((Entity) world.getEntitiesWithinAABB(LivingEntity.class,
								new AxisAlignedBB(
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX())
												- (8 / 2d),
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getY())
												- (8 / 2d),
										(entity.world
												.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
														entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																entity.getLook(1f).z * 5),
														RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
												.getPos().getZ()) - (8 / 2d),
										(entity.world
												.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
														entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																entity.getLook(1f).z * 5),
														RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
												.getPos().getX()) + (8 / 2d),
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getY())
												+ (8 / 2d),
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())
												+ (8 / 2d)),
								null).stream().sorted(new Object() {
									Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
										return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
									}
								}.compareDistOf(
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX()),
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getY()),
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())))
								.findFirst().orElse(null)) instanceof ServerPlayerEntity)
						&& !(((Entity) world.getEntitiesWithinAABB(LivingEntity.class,
								new AxisAlignedBB(
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX())
												- (8 / 2d),
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getY())
												- (8 / 2d),
										(entity.world
												.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
														entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																entity.getLook(1f).z * 5),
														RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
												.getPos().getZ()) - (8 / 2d),
										(entity.world
												.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
														entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																entity.getLook(1f).z * 5),
														RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
												.getPos().getX()) + (8 / 2d),
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getY())
												+ (8 / 2d),
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())
												+ (8 / 2d)),
								null).stream().sorted(new Object() {
									Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
										return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
									}
								}.compareDistOf(
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX()),
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getY()),
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())))
								.findFirst().orElse(null)) == entity)) {
					if (entity instanceof PlayerEntity) {
						((PlayerEntity) entity).abilities.disableDamage = (true);
						((PlayerEntity) entity).sendPlayerAbilities();
					}
					if (world instanceof World && !world.isRemote()) {
						((World) world).playSound(null, new BlockPos(x, y, z),
								(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:omaesinderouy")),
								SoundCategory.NEUTRAL, (float) 1, (float) 1);
					} else {
						((World) world).playSound(x, y, z,
								(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:omaesinderouy")),
								SoundCategory.NEUTRAL, (float) 1, (float) 1, false);
					}
					if (entity instanceof LivingEntity)
						((LivingEntity) entity)
								.addPotionEffect(new EffectInstance(CooldownPotionEffect.potion, (int) 300, (int) 1, (false), (false)));
					if (entity instanceof LivingEntity)
						((LivingEntity) entity).addPotionEffect(new EffectInstance(StopPotionEffect.potion, (int) 55, (int) 1, (false), (false)));
					ShushshsuukionwaitProcedure
							.executeProcedure(Stream.of(new AbstractMap.SimpleEntry<>("world", world),
									new AbstractMap.SimpleEntry<>("x", (((Entity) world
											.getEntitiesWithinAABB(LivingEntity.class,
													new AxisAlignedBB(
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getY()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()) + (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getY()) + (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ()) + (8 / 2d)),
													null)
											.stream().sorted(new Object() {
												Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
													return Comparator
															.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
												}
											}.compareDistOf(
													(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
															.getX()),
													(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
															.getY()),
													(entity.world
															.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
															.getPos().getZ())))
											.findFirst().orElse(null)).getPosX())),
									new AbstractMap.SimpleEntry<>("y", (((Entity) world
											.getEntitiesWithinAABB(LivingEntity.class,
													new AxisAlignedBB(
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getY()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()) + (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getY()) + (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ()) + (8 / 2d)),
													null)
											.stream().sorted(new Object() {
												Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
													return Comparator
															.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
												}
											}.compareDistOf(
													(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
															.getX()),
													(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
															.getY()),
													(entity.world
															.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
															.getPos().getZ())))
											.findFirst().orElse(null)).getPosY())),
									new AbstractMap.SimpleEntry<>("z", (((Entity) world
											.getEntitiesWithinAABB(LivingEntity.class,
													new AxisAlignedBB(
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getY()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()) + (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getY()) + (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ()) + (8 / 2d)),
													null)
											.stream().sorted(new Object() {
												Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
													return Comparator
															.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
												}
											}.compareDistOf(
													(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
															.getX()),
													(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
															.getY()),
													(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
															.getZ())))
											.findFirst().orElse(null)).getPosZ())))
									.collect(HashMap::new, (_m, _e) -> _m.put(_e.getKey(), _e.getValue()), Map::putAll));
					entity.rotationYaw = (float) ((((Entity) world
							.getEntitiesWithinAABB(LivingEntity.class,
									new AxisAlignedBB(
											(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
													entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
															entity.getLook(1f).z * 5),
													RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX())
													- (8 / 2d),
											(entity.world
													.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(
																	entity.getLook(1f).x * 5, entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
													.getPos().getY()) - (8 / 2d),
											(entity.world
													.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
													.getPos().getZ()) - (8 / 2d),
											(entity.world
													.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
													.getPos().getX()) + (8 / 2d),
											(entity.world
													.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
													.getPos().getY()) + (8 / 2d),
											(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
													entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
															entity.getLook(1f).z * 5),
													RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())
													+ (8 / 2d)),
									null)
							.stream().sorted(new Object() {
								Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
									return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
								}
							}.compareDistOf(
									(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
											entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
													entity.getLook(1f).z * 5),
											RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX()),
									(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
											entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
													entity.getLook(1f).z * 5),
											RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getY()),
									(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
											entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
													entity.getLook(1f).z * 5),
											RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())))
							.findFirst().orElse(null)).rotationYaw));
					entity.setRenderYawOffset(entity.rotationYaw);
					entity.prevRotationYaw = entity.rotationYaw;
					if (entity instanceof LivingEntity) {
						((LivingEntity) entity).prevRenderYawOffset = entity.rotationYaw;
						((LivingEntity) entity).rotationYawHead = entity.rotationYaw;
						((LivingEntity) entity).prevRotationYawHead = entity.rotationYaw;
					}
					entity.rotationPitch = (float) ((entity.rotationPitch));
					if (((Entity) world
							.getEntitiesWithinAABB(LivingEntity.class,
									new AxisAlignedBB(
											(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
													entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
															entity.getLook(1f).z * 5),
													RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX())
													- (8 / 2d),
											(entity.world
													.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
													.getPos().getY()) - (8 / 2d),
											(entity.world
													.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
													.getPos().getZ()) - (8 / 2d),
											(entity.world
													.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
													.getPos().getX()) + (8 / 2d),
											(entity.world
													.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
													.getPos().getY()) + (8 / 2d),
											(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
													entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
															entity.getLook(1f).z * 5),
													RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())
													+ (8 / 2d)),
									null)
							.stream().sorted(new Object() {
								Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
									return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
								}
							}.compareDistOf(
									(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
											entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
													entity.getLook(1f).z * 5),
											RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX()),
									(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
											entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
													entity.getLook(1f).z * 5),
											RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getY()),
									(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
											entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
													entity.getLook(1f).z * 5),
											RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())))
							.findFirst().orElse(null)) instanceof LivingEntity)
						((LivingEntity) ((Entity) world.getEntitiesWithinAABB(LivingEntity.class,
								new AxisAlignedBB(
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX())
												- (8 / 2d),
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getY())
												- (8 / 2d),
										(entity.world
												.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
														entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																entity.getLook(1f).z * 5),
														RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
												.getPos().getZ()) - (8 / 2d),
										(entity.world
												.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
														entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																entity.getLook(1f).z * 5),
														RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
												.getPos().getX()) + (8 / 2d),
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getY())
												+ (8 / 2d),
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())
												+ (8 / 2d)),
								null).stream().sorted(new Object() {
									Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
										return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
									}
								}.compareDistOf(
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX()),
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getY()),
										(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
												entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
														entity.getLook(1f).z * 5),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())))
								.findFirst().orElse(null)))
								.addPotionEffect(new EffectInstance(Effects.SLOWNESS, (int) 60, (int) 20, (false), (false)));
					{
						Entity _ent = entity;
						_ent.setPositionAndUpdate(
								(((Entity) world
										.getEntitiesWithinAABB(LivingEntity.class,
												new AxisAlignedBB(
														(entity.world
																.rayTraceBlocks(
																		new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity))
																.getPos().getX()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getY()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getX()) + (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getY()) + (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ()) + (8 / 2d)),
												null)
										.stream().sorted(new Object() {
											Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
												return Comparator
														.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
											}
										}.compareDistOf(
												(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
														entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																entity.getLook(1f).z * 5),
														RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX()),
												(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
														entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																entity.getLook(1f).z * 5),
														RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getY()),
												(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
														entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																entity.getLook(1f).z * 5),
														RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())))
										.findFirst().orElse(null)).world
										.rayTraceBlocks(new RayTraceContext(((Entity) world.getEntitiesWithinAABB(LivingEntity.class,
												new AxisAlignedBB(
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getX()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getY()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getX()) + (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getY()) + (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ()) + (8 / 2d)),
												null).stream().sorted(new Object() {
													Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
														return Comparator
																.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
													}
												}.compareDistOf(
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getX()),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getY()),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ())))
												.findFirst().orElse(null)).getEyePosition(1f),
												((Entity) world.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getX()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getY()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getX()) + (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getY()) + (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ()) + (8 / 2d)),
														null).stream().sorted(new Object() {
															Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																return Comparator.comparing(
																		(Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
															}
														}.compareDistOf(
																(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																		.getPos().getX()),
																(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																		.getPos().getY()),
																(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																		.getPos().getZ())))
														.findFirst().orElse(null))
														.getEyePosition(1f).add(((Entity) world
																.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getX()) - (8 / 2d),
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getY()) - (8 / 2d),
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getZ()) - (8 / 2d),
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getX()) + (8 / 2d),
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getY()) + (8 / 2d),
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getZ()) + (8 / 2d)),
																		null)
																.stream().sorted(new Object() {
																	Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																		return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd
																				.getDistanceSq(_x, _y, _z)));
																	}
																}.compareDistOf(
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getX()),
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getY()),
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getZ())))
																.findFirst().orElse(null)).getLook(1f).x * (-3),
																((Entity) world
																		.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getX())
																						- (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getY())
																						- (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())
																						- (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getX())
																						+ (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getY())
																						+ (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())
																						+ (8 / 2d)),
																				null)
																		.stream().sorted(new Object() {
																			Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																				return Comparator
																						.comparing((Function<Entity, Double>) (_entcnd -> _entcnd
																								.getDistanceSq(_x, _y, _z)));
																			}
																		}.compareDistOf(
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getX()),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getY()),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())))
																		.findFirst().orElse(null)).getLook(1f).y * (-3),
																((Entity) world
																		.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getX())
																						- (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getY())
																						- (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())
																						- (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getX())
																						+ (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getY())
																						+ (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())
																						+ (8 / 2d)),
																				null)
																		.stream().sorted(new Object() {
																			Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																				return Comparator
																						.comparing((Function<Entity, Double>) (_entcnd -> _entcnd
																								.getDistanceSq(_x, _y, _z)));
																			}
																		}.compareDistOf(
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getX()),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getY()),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())))
																		.findFirst().orElse(null)).getLook(1f).z * (-3)),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
												((Entity) world.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB((entity.world
														.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																entity.getEyePosition(1f).add(
																		entity.getLook(1f).x * 5, entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
														.getPos().getX()) - (8 / 2d),
														(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																		entity.getLook(1f).z * 5),
																RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
																.getY()) - (8 / 2d),
														(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																		entity.getLook(1f).z * 5),
																RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
																.getZ()) - (8 / 2d),
														(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																		entity.getLook(1f).z * 5),
																RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
																.getX()) + (8 / 2d),
														(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																		entity.getLook(1f).z * 5),
																RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
																.getY()) + (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ()) + (8 / 2d)),
														null).stream().sorted(new Object() {
															Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																return Comparator.comparing(
																		(Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
															}
														}.compareDistOf(
																(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																		.getPos().getX()),
																(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																		.getPos().getY()),
																(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																		.getPos().getZ())))
														.findFirst().orElse(null))))
										.getPos().getX()),
								(((Entity) world
										.getEntitiesWithinAABB(LivingEntity.class,
												new AxisAlignedBB(
														(entity.world
																.rayTraceBlocks(
																		new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity))
																.getPos().getX()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getY()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ()) - (8 / 2d),
														(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																		entity.getLook(1f).z * 5),
																RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
																.getX()) + (8 / 2d),
														(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																		entity.getLook(1f).z * 5),
																RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
																.getY()) + (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ()) + (8 / 2d)),
												null)
										.stream().sorted(new Object() {
											Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
												return Comparator
														.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
											}
										}.compareDistOf(
												(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
														entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																entity.getLook(1f).z * 5),
														RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX()),
												(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
														entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																entity.getLook(1f).z * 5),
														RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getY()),
												(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
														entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																entity.getLook(1f).z * 5),
														RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())))
										.findFirst().orElse(null)).world
										.rayTraceBlocks(new RayTraceContext(((Entity) world.getEntitiesWithinAABB(LivingEntity.class,
												new AxisAlignedBB(
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getX()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getY()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getX()) + (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getY()) + (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ()) + (8 / 2d)),
												null).stream().sorted(new Object() {
													Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
														return Comparator
																.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
													}
												}.compareDistOf(
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getX()),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getY()),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ())))
												.findFirst().orElse(null)).getEyePosition(1f),
												((Entity) world.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getX()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getY()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getX()) + (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getY()) + (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ()) + (8 / 2d)),
														null).stream().sorted(new Object() {
															Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																return Comparator.comparing(
																		(Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
															}
														}.compareDistOf(
																(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																		.getPos().getX()),
																(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																		.getPos().getY()),
																(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																		.getPos().getZ())))
														.findFirst().orElse(null))
														.getEyePosition(1f).add(((Entity) world
																.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getX()) - (8 / 2d),
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getY()) - (8 / 2d),
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getZ()) - (8 / 2d),
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getX()) + (8 / 2d),
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getY()) + (8 / 2d),
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getZ()) + (8 / 2d)),
																		null)
																.stream().sorted(new Object() {
																	Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																		return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd
																				.getDistanceSq(_x, _y, _z)));
																	}
																}.compareDistOf(
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getX()),
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getY()),
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getZ())))
																.findFirst().orElse(null)).getLook(1f).x * (-3),
																((Entity) world
																		.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getX())
																						- (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getY())
																						- (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())
																						- (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getX())
																						+ (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getY())
																						+ (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())
																						+ (8 / 2d)),
																				null)
																		.stream().sorted(new Object() {
																			Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																				return Comparator
																						.comparing((Function<Entity, Double>) (_entcnd -> _entcnd
																								.getDistanceSq(_x, _y, _z)));
																			}
																		}.compareDistOf(
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getX()),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getY()),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())))
																		.findFirst().orElse(null)).getLook(1f).y * (-3),
																((Entity) world
																		.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getX())
																						- (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getY())
																						- (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())
																						- (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getX())
																						+ (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getY())
																						+ (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())
																						+ (8 / 2d)),
																				null)
																		.stream().sorted(new Object() {
																			Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																				return Comparator
																						.comparing((Function<Entity, Double>) (_entcnd -> _entcnd
																								.getDistanceSq(_x, _y, _z)));
																			}
																		}.compareDistOf(
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getX()),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getY()),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())))
																		.findFirst().orElse(null)).getLook(1f).z * (-3)),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
												((Entity) world.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB((entity.world
														.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																entity.getEyePosition(1f).add(
																		entity.getLook(1f).x * 5, entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
														.getPos().getX()) - (8 / 2d),
														(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																		entity.getLook(1f).z * 5),
																RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
																.getY()) - (8 / 2d),
														(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																		entity.getLook(1f).z * 5),
																RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
																.getZ()) - (8 / 2d),
														(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																		entity.getLook(1f).z * 5),
																RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
																.getX()) + (8 / 2d),
														(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																		entity.getLook(1f).z * 5),
																RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
																.getY()) + (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ()) + (8 / 2d)),
														null).stream().sorted(new Object() {
															Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																return Comparator.comparing(
																		(Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
															}
														}.compareDistOf(
																(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																		.getPos().getX()),
																(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																		.getPos().getY()),
																(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																		.getPos().getZ())))
														.findFirst().orElse(null))))
										.getPos().getY()),
								(((Entity) world
										.getEntitiesWithinAABB(LivingEntity.class,
												new AxisAlignedBB(
														(entity.world
																.rayTraceBlocks(
																		new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity))
																.getPos().getX()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getY()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ()) - (8 / 2d),
														(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																		entity.getLook(1f).z * 5),
																RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
																.getX()) + (8 / 2d),
														(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																		entity.getLook(1f).z * 5),
																RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
																.getY()) + (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ()) + (8 / 2d)),
												null)
										.stream().sorted(new Object() {
											Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
												return Comparator
														.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
											}
										}.compareDistOf(
												(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
														entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																entity.getLook(1f).z * 5),
														RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX()),
												(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
														entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																entity.getLook(1f).z * 5),
														RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getY()),
												(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
														entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																entity.getLook(1f).z * 5),
														RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())))
										.findFirst().orElse(null)).world
										.rayTraceBlocks(new RayTraceContext(((Entity) world.getEntitiesWithinAABB(LivingEntity.class,
												new AxisAlignedBB(
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getX()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getY()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getX()) + (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getY()) + (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ()) + (8 / 2d)),
												null).stream().sorted(new Object() {
													Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
														return Comparator
																.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
													}
												}.compareDistOf(
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getX()),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getY()),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ())))
												.findFirst().orElse(null)).getEyePosition(1f),
												((Entity) world.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getX()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getY()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ()) - (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getX()) + (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getY()) + (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ()) + (8 / 2d)),
														null).stream().sorted(new Object() {
															Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																return Comparator.comparing(
																		(Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
															}
														}.compareDistOf(
																(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																		.getPos().getX()),
																(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																		.getPos().getY()),
																(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																		.getPos().getZ())))
														.findFirst().orElse(null))
														.getEyePosition(1f).add(((Entity) world
																.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getX()) - (8 / 2d),
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getY()) - (8 / 2d),
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getZ()) - (8 / 2d),
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getX()) + (8 / 2d),
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getY()) + (8 / 2d),
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getZ()) + (8 / 2d)),
																		null)
																.stream().sorted(new Object() {
																	Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																		return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd
																				.getDistanceSq(_x, _y, _z)));
																	}
																}.compareDistOf(
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getX()),
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getY()),
																		(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																						entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																				entity)).getPos().getZ())))
																.findFirst().orElse(null)).getLook(1f).x * (-3),
																((Entity) world
																		.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getX())
																						- (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getY())
																						- (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())
																						- (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getX())
																						+ (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getY())
																						+ (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())
																						+ (8 / 2d)),
																				null)
																		.stream().sorted(new Object() {
																			Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																				return Comparator
																						.comparing((Function<Entity, Double>) (_entcnd -> _entcnd
																								.getDistanceSq(_x, _y, _z)));
																			}
																		}.compareDistOf(
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getX()),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getY()),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())))
																		.findFirst().orElse(null)).getLook(1f).y * (-3),
																((Entity) world
																		.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getX())
																						- (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getY())
																						- (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())
																						- (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getX())
																						+ (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getY())
																						+ (8 / 2d),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())
																						+ (8 / 2d)),
																				null)
																		.stream().sorted(new Object() {
																			Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																				return Comparator
																						.comparing((Function<Entity, Double>) (_entcnd -> _entcnd
																								.getDistanceSq(_x, _y, _z)));
																			}
																		}.compareDistOf(
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getX()),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getY()),
																				(entity.world.rayTraceBlocks(new RayTraceContext(
																						entity.getEyePosition(1f),
																						entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																								entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																						RayTraceContext.BlockMode.OUTLINE,
																						RayTraceContext.FluidMode.NONE, entity)).getPos().getZ())))
																		.findFirst().orElse(null)).getLook(1f).z * (-3)),
												RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
												((Entity) world.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB((entity.world
														.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																entity.getEyePosition(1f).add(
																		entity.getLook(1f).x * 5, entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
														.getPos().getX()) - (8 / 2d),
														(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																		entity.getLook(1f).z * 5),
																RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
																.getY()) - (8 / 2d),
														(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																		entity.getLook(1f).z * 5),
																RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
																.getZ()) - (8 / 2d),
														(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																		entity.getLook(1f).z * 5),
																RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
																.getX()) + (8 / 2d),
														(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																		entity.getLook(1f).z * 5),
																RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
																.getY()) + (8 / 2d),
														(entity.world
																.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																.getPos().getZ()) + (8 / 2d)),
														null).stream().sorted(new Object() {
															Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																return Comparator.comparing(
																		(Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
															}
														}.compareDistOf(
																(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																		.getPos().getX()),
																(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																		.getPos().getY()),
																(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																		entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																				entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																		RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																		.getPos().getZ())))
														.findFirst().orElse(null))))
										.getPos().getZ()));
						if (_ent instanceof ServerPlayerEntity) {
							((ServerPlayerEntity) _ent).connection.setPlayerLocation((((Entity) world
									.getEntitiesWithinAABB(LivingEntity.class,
											new AxisAlignedBB(
													(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
															.getX()) - (8 / 2d),
													(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
															.getY()) - (8 / 2d),
													(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
															.getZ()) - (8 / 2d),
													(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
															.getX()) + (8 / 2d),
													(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
															.getY()) + (8 / 2d),
													(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
															.getZ()) + (8 / 2d)),
											null)
									.stream().sorted(new Object() {
										Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
											return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
										}
									}.compareDistOf(
											(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
													entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
															entity.getLook(1f).z * 5),
													RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX()),
											(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
													entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
															entity.getLook(1f).z * 5),
													RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getY()),
											(entity.world
													.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
													.getPos().getZ())))
									.findFirst().orElse(null)).world
									.rayTraceBlocks(new RayTraceContext(((Entity) world
											.getEntitiesWithinAABB(LivingEntity.class,
													new AxisAlignedBB(
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getY()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()) + (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getY()) + (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ()) + (8 / 2d)),
													null)
											.stream().sorted(new Object() {
												Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
													return Comparator
															.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
												}
											}.compareDistOf(
													(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
															.getX()),
													(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
															.getY()),
													(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
															.getZ())))
											.findFirst().orElse(null)).getEyePosition(1f),
											((Entity) world
													.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getY()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()) + (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getY()) + (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ()) + (8 / 2d)),
															null)
													.stream().sorted(new Object() {
														Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
															return Comparator.comparing(
																	(Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
														}
													}.compareDistOf(
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()),
															(entity.world
																	.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity))
																	.getPos().getY()),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ())))
													.findFirst().orElse(null))
													.getEyePosition(1f)
													.add(((Entity) world
															.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getX()) - (8 / 2d),
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getY()) - (8 / 2d),
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getZ()) - (8 / 2d),
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getX()) + (8 / 2d),
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getY()) + (8 / 2d),
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getZ()) + (8 / 2d)),
																	null)
															.stream().sorted(new Object() {
																Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																	return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd
																			.getDistanceSq(_x, _y, _z)));
																}
															}.compareDistOf(
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getX()),
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getY()),
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getZ())))
															.findFirst().orElse(null)).getLook(1f).x * (-3),
															((Entity) world
																	.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getX()) - (8 / 2d),
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getY()) - (8 / 2d),
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getZ()) - (8 / 2d),
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getX()) + (8 / 2d),
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getY()) + (8 / 2d),
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getZ()) + (8 / 2d)),
																			null)
																	.stream().sorted(new Object() {
																		Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																			return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd
																					.getDistanceSq(_x, _y, _z)));
																		}
																	}.compareDistOf(
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getX()),
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getY()),
																			(entity.world
																					.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																							entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																									entity.getLook(1f).y * 5,
																									entity.getLook(1f).z * 5),
																							RayTraceContext.BlockMode.OUTLINE,
																							RayTraceContext.FluidMode.NONE, entity))
																					.getPos().getZ())))
																	.findFirst().orElse(null)).getLook(1f).y * (-3),
															((Entity) world
																	.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getX()) - (8 / 2d),
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getY()) - (8 / 2d),
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getZ()) - (8 / 2d),
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getX()) + (8 / 2d),
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getY()) + (8 / 2d),
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getZ()) + (8 / 2d)),
																			null)
																	.stream().sorted(new Object() {
																		Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																			return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd
																					.getDistanceSq(_x, _y, _z)));
																		}
																	}.compareDistOf(
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getX()),
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getY()),
																			(entity.world
																					.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																							entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																									entity.getLook(1f).y * 5,
																									entity.getLook(1f).z * 5),
																							RayTraceContext.BlockMode.OUTLINE,
																							RayTraceContext.FluidMode.NONE, entity))
																					.getPos().getZ())))
																	.findFirst().orElse(null)).getLook(1f).z * (-3)),
											RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
											((Entity) world
													.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getY()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()) + (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getY()) + (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ()) + (8 / 2d)),
															null)
													.stream().sorted(new Object() {
														Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
															return Comparator.comparing(
																	(Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
														}
													}.compareDistOf(
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()),
															(entity.world
																	.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity))
																	.getPos().getY()),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ())))
													.findFirst().orElse(null))))
									.getPos().getX()),
									(((Entity) world
											.getEntitiesWithinAABB(LivingEntity.class,
													new AxisAlignedBB(
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getY()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()) + (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getY()) + (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ()) + (8 / 2d)),
													null)
											.stream().sorted(new Object() {
												Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
													return Comparator
															.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
												}
											}.compareDistOf(
													(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
															.getX()),
													(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
															.getY()),
													(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
															.getZ())))
											.findFirst().orElse(null)).world
											.rayTraceBlocks(new RayTraceContext(((Entity) world.getEntitiesWithinAABB(
													LivingEntity.class,
													new AxisAlignedBB(
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getY()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()) + (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getY()) + (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ()) + (8 / 2d)),
													null).stream().sorted(new Object() {
														Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
															return Comparator.comparing(
																	(Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
														}
													}.compareDistOf(
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()),
															(entity.world
																	.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity))
																	.getPos().getY()),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ())))
													.findFirst().orElse(null)).getEyePosition(1f),
													((Entity) world
															.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getX()) - (8 / 2d),
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getY()) - (8 / 2d),
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getZ()) - (8 / 2d),
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getX()) + (8 / 2d),
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getY()) + (8 / 2d),
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getZ()) + (8 / 2d)),
																	null)
															.stream().sorted(new Object() {
																Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																	return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd
																			.getDistanceSq(_x, _y, _z)));
																}
															}.compareDistOf(
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getX()),
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getY()),
																	(entity.world
																			.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity))
																			.getPos().getZ())))
															.findFirst().orElse(null))
															.getEyePosition(1f)
															.add(((Entity) world
																	.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getX()) - (8 / 2d),
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getY()) - (8 / 2d),
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getZ()) - (8 / 2d),
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getX()) + (8 / 2d),
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getY()) + (8 / 2d),
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getZ()) + (8 / 2d)),
																			null)
																	.stream().sorted(new Object() {
																		Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																			return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd
																					.getDistanceSq(_x, _y, _z)));
																		}
																	}.compareDistOf(
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getX()),
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getY()),
																			(entity.world
																					.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																							entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																									entity.getLook(1f).y * 5,
																									entity.getLook(1f).z * 5),
																							RayTraceContext.BlockMode.OUTLINE,
																							RayTraceContext.FluidMode.NONE, entity))
																					.getPos().getZ())))
																	.findFirst().orElse(null)).getLook(1f).x * (-3),
																	((Entity) world
																			.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getX()) - (8 / 2d),
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getY()) - (8 / 2d),
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getZ()) - (8 / 2d),
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getX()) + (8 / 2d),
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getY()) + (8 / 2d),
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getZ()) + (8 / 2d)),
																					null)
																			.stream().sorted(new Object() {
																				Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																					return Comparator
																							.comparing((Function<Entity, Double>) (_entcnd -> _entcnd
																									.getDistanceSq(_x, _y, _z)));
																				}
																			}.compareDistOf(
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
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getY()),
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getZ())))
																			.findFirst().orElse(null)).getLook(1f).y * (-3),
																	((Entity) world
																			.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getX()) - (8 / 2d),
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getY()) - (8 / 2d),
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getZ()) - (8 / 2d),
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getX()) + (8 / 2d),
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getY()) + (8 / 2d),
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getZ()) + (8 / 2d)),
																					null)
																			.stream().sorted(new Object() {
																				Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																					return Comparator
																							.comparing((Function<Entity, Double>) (_entcnd -> _entcnd
																									.getDistanceSq(_x, _y, _z)));
																				}
																			}.compareDistOf(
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
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getY()),
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getZ())))
																			.findFirst().orElse(null)).getLook(1f).z * (-3)),
													RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
													((Entity) world.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getY()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()) + (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getY()) + (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ()) + (8 / 2d)),
															null).stream().sorted(new Object() {
																Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																	return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd
																			.getDistanceSq(_x, _y, _z)));
																}
															}.compareDistOf(
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getX()),
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getY()),
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getZ())))
															.findFirst().orElse(null))))
											.getPos().getY()),
									(((Entity) world
											.getEntitiesWithinAABB(LivingEntity.class,
													new AxisAlignedBB(
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getY()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()) + (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getY()) + (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ()) + (8 / 2d)),
													null)
											.stream().sorted(new Object() {
												Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
													return Comparator
															.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
												}
											}.compareDistOf(
													(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
															.getX()),
													(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
															.getY()),
													(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
															entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																	entity.getLook(1f).z * 5),
															RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos()
															.getZ())))
											.findFirst().orElse(null)).world
											.rayTraceBlocks(new RayTraceContext(((Entity) world.getEntitiesWithinAABB(
													LivingEntity.class,
													new AxisAlignedBB(
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getY()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()) + (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getY()) + (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ()) + (8 / 2d)),
													null).stream().sorted(new Object() {
														Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
															return Comparator.comparing(
																	(Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
														}
													}.compareDistOf(
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()),
															(entity.world
																	.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity))
																	.getPos().getY()),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ())))
													.findFirst().orElse(null)).getEyePosition(1f),
													((Entity) world
															.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getX()) - (8 / 2d),
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getY()) - (8 / 2d),
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getZ()) - (8 / 2d),
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getX()) + (8 / 2d),
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getY()) + (8 / 2d),
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getZ()) + (8 / 2d)),
																	null)
															.stream().sorted(new Object() {
																Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																	return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd
																			.getDistanceSq(_x, _y, _z)));
																}
															}.compareDistOf(
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getX()),
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getY()),
																	(entity.world
																			.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity))
																			.getPos().getZ())))
															.findFirst().orElse(null))
															.getEyePosition(1f)
															.add(((Entity) world
																	.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getX()) - (8 / 2d),
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getY()) - (8 / 2d),
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getZ()) - (8 / 2d),
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getX()) + (8 / 2d),
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getY()) + (8 / 2d),
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getZ()) + (8 / 2d)),
																			null)
																	.stream().sorted(new Object() {
																		Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																			return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd
																					.getDistanceSq(_x, _y, _z)));
																		}
																	}.compareDistOf(
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getX()),
																			(entity.world.rayTraceBlocks(new RayTraceContext(
																					entity.getEyePosition(1f),
																					entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																							entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																					entity)).getPos().getY()),
																			(entity.world
																					.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																							entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																									entity.getLook(1f).y * 5,
																									entity.getLook(1f).z * 5),
																							RayTraceContext.BlockMode.OUTLINE,
																							RayTraceContext.FluidMode.NONE, entity))
																					.getPos().getZ())))
																	.findFirst().orElse(null)).getLook(1f).x * (-3),
																	((Entity) world
																			.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getX()) - (8 / 2d),
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getY()) - (8 / 2d),
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getZ()) - (8 / 2d),
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getX()) + (8 / 2d),
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getY()) + (8 / 2d),
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getZ()) + (8 / 2d)),
																					null)
																			.stream().sorted(new Object() {
																				Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																					return Comparator
																							.comparing((Function<Entity, Double>) (_entcnd -> _entcnd
																									.getDistanceSq(_x, _y, _z)));
																				}
																			}.compareDistOf(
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
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getY()),
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getZ())))
																			.findFirst().orElse(null)).getLook(1f).y * (-3),
																	((Entity) world
																			.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getX()) - (8 / 2d),
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getY()) - (8 / 2d),
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getZ()) - (8 / 2d),
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getX()) + (8 / 2d),
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getY()) + (8 / 2d),
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getZ()) + (8 / 2d)),
																					null)
																			.stream().sorted(new Object() {
																				Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																					return Comparator
																							.comparing((Function<Entity, Double>) (_entcnd -> _entcnd
																									.getDistanceSq(_x, _y, _z)));
																				}
																			}.compareDistOf(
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
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getY()),
																					(entity.world
																							.rayTraceBlocks(
																									new RayTraceContext(entity.getEyePosition(1f),
																											entity.getEyePosition(1f).add(
																													entity.getLook(1f).x * 5,
																													entity.getLook(1f).y * 5,
																													entity.getLook(1f).z * 5),
																											RayTraceContext.BlockMode.OUTLINE,
																											RayTraceContext.FluidMode.NONE, entity))
																							.getPos().getZ())))
																			.findFirst().orElse(null)).getLook(1f).z * (-3)),
													RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
													((Entity) world.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getY()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ()) - (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getX()) + (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getY()) + (8 / 2d),
															(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																	entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5,
																			entity.getLook(1f).z * 5),
																	RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity))
																	.getPos().getZ()) + (8 / 2d)),
															null).stream().sorted(new Object() {
																Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
																	return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd
																			.getDistanceSq(_x, _y, _z)));
																}
															}.compareDistOf(
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getX()),
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getY()),
																	(entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
																			entity.getEyePosition(1f).add(entity.getLook(1f).x * 5,
																					entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
																			RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE,
																			entity)).getPos().getZ())))
															.findFirst().orElse(null))))
											.getPos().getZ()),
									_ent.rotationYaw, _ent.rotationPitch, Collections.emptySet());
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
							if (!(new Object() {
								public boolean checkGamemode(Entity _ent) {
									if (_ent instanceof ServerPlayerEntity) {
										return ((ServerPlayerEntity) _ent).interactionManager.getGameType() == GameType.SPECTATOR;
									} else if (_ent instanceof PlayerEntity && _ent.world.isRemote()) {
										NetworkPlayerInfo _npi = Minecraft.getInstance().getConnection()
												.getPlayerInfo(((AbstractClientPlayerEntity) _ent).getGameProfile().getId());
										return _npi != null && _npi.getGameType() == GameType.SPECTATOR;
									}
									return false;
								}
							}.checkGamemode(entity) || new Object() {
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
							}.checkGamemode(entity))) {
								if (entity instanceof PlayerEntity) {
									((PlayerEntity) entity).abilities.disableDamage = (false);
									((PlayerEntity) entity).sendPlayerAbilities();
								}
							}
							MinecraftForge.EVENT_BUS.unregister(this);
						}
					}.start(world, (int) 55);
				} else {
					if (entity instanceof PlayerEntity && !entity.world.isRemote()) {
						((PlayerEntity) entity).sendStatusMessage(new StringTextComponent("nuh uh"), (true));
					}
				}
			} else {
				if (entity instanceof PlayerEntity && !entity.world.isRemote()) {
					((PlayerEntity) entity).sendStatusMessage(new StringTextComponent("no ones there"), (true));
				}
			}
		}
	}
}

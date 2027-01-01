package net.mcreator.modilx.procedures;

import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.common.MinecraftForge;

import net.minecraft.world.IWorld;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.util.registry.Registry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.Effects;
import net.minecraft.potion.EffectInstance;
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
import java.util.Collection;
import java.util.AbstractMap;

public class MoreplayersProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure Moreplayers!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure Moreplayers!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure Moreplayers!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure Moreplayers!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		if (world.func_241828_r().getRegistry(Registry.BIOME_KEY).getKey(world.getBiome(new BlockPos(x, y, z))) != null
				&& world.func_241828_r().getRegistry(Registry.BIOME_KEY).getKey(world.getBiome(new BlockPos(x, y, z)))
						.equals(new ResourceLocation("mod_ilx:slaproyalebiome"))) {
			if (ModIlxModVariables.WorldVariables.get(world).entititiesalive <= 1) {
				for (int index0 = 0; index0 < (int) (ModIlxModVariables.WorldVariables.get(world).entititiesalive - 1); index0++) {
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
							List<Entity> _entfound = world.getEntitiesWithinAABB(Entity.class, new AxisAlignedBB(50 - (500 / 2d), 150 - (500 / 2d),
									50 - (500 / 2d), 50 + (500 / 2d), 150 + (500 / 2d), 50 + (500 / 2d)), null).stream().sorted(new Object() {
										Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
											return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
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
						}
						MinecraftForge.EVENT_BUS.unregister(this);
					}
				}.start(world, (int) 1);
			}
		}
	}
}

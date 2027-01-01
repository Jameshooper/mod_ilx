package net.mcreator.modilx.procedures;

import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.world.Explosion;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.potion.EffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.potion.YourgonnaexplodePotionEffect;
import net.mcreator.modilx.ModIlxMod;

import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Map;
import java.util.List;
import java.util.Comparator;
import java.util.Collection;
import java.util.ArrayList;

public class DetonatorentityOnEntityTickUpdateProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure DetonatorentityOnEntityTickUpdate!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure DetonatorentityOnEntityTickUpdate!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure DetonatorentityOnEntityTickUpdate!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure DetonatorentityOnEntityTickUpdate!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		if (Math.random() < 0.001) {
			{
				List<Entity> _entfound = world.getEntitiesWithinAABB(Entity.class,
						new AxisAlignedBB(x - (450 / 2d), y - (450 / 2d), z - (450 / 2d), x + (450 / 2d), y + (450 / 2d), z + (450 / 2d)), null)
						.stream().sorted(new Object() {
							Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
								return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
							}
						}.compareDistOf(x, y, z)).collect(Collectors.toList());
				for (Entity entityiterator : _entfound) {
					if (new Object() {
						boolean check(Entity _entity) {
							if (_entity instanceof LivingEntity) {
								Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
								for (EffectInstance effect : effects) {
									if (effect.getPotion() == YourgonnaexplodePotionEffect.potion)
										return true;
								}
							}
							return false;
						}
					}.check(entityiterator)) {
						if (new Object() {
							int check(Entity _entity) {
								if (_entity instanceof LivingEntity) {
									Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
									for (EffectInstance effect : effects) {
										if (effect.getPotion() == YourgonnaexplodePotionEffect.potion)
											return effect.getAmplifier();
									}
								}
								return 0;
							}
						}.check(entityiterator) == 1) {
							if (!(entityiterator instanceof PlayerEntity)) {
								if (world instanceof World && !((World) world).isRemote) {
									((World) world).createExplosion(null, (int) (entityiterator.getPosX() - (Math.random() * 2 - 1)),
											(int) (entityiterator.getPosY() - (Math.random() * 2 - 1)),
											(int) (entityiterator.getPosZ() - (Math.random() * 2 - 1)), (float) (1 + Math.random() * 2),
											Explosion.Mode.NONE);
								}
								entityiterator.setMotion((Math.random() * 4 - 2), 0.7, (Math.random() * 4 - 2));
								if (entityiterator instanceof LivingEntity) {
									((LivingEntity) entityiterator).removePotionEffect(YourgonnaexplodePotionEffect.potion);
								}
							}
						}
					}
				}
			}
			{
				List<? extends PlayerEntity> _players = new ArrayList<>(world.getPlayers());
				for (Entity entityiterator : _players) {
					if (new Object() {
						boolean check(Entity _entity) {
							if (_entity instanceof LivingEntity) {
								Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
								for (EffectInstance effect : effects) {
									if (effect.getPotion() == YourgonnaexplodePotionEffect.potion)
										return true;
								}
							}
							return false;
						}
					}.check(entityiterator)) {
						if (new Object() {
							int check(Entity _entity) {
								if (_entity instanceof LivingEntity) {
									Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
									for (EffectInstance effect : effects) {
										if (effect.getPotion() == YourgonnaexplodePotionEffect.potion)
											return effect.getAmplifier();
									}
								}
								return 0;
							}
						}.check(entityiterator) == 1) {
							if (world instanceof World && !((World) world).isRemote) {
								((World) world).createExplosion(null, (int) (entityiterator.getPosX() - (Math.random() * 2 - 1)),
										(int) (entityiterator.getPosY() - (Math.random() * 2 - 1)),
										(int) (entityiterator.getPosZ() - (Math.random() * 2 - 1)), (float) (1 + Math.random() * 2),
										Explosion.Mode.NONE);
							}
							entityiterator.setMotion((Math.random() * 4 - 2), 0.7, (Math.random() * 4 - 2));
							if (entityiterator instanceof LivingEntity) {
								((LivingEntity) entityiterator).removePotionEffect(YourgonnaexplodePotionEffect.potion);
							}
						}
					}
				}
			}
		}
	}
}

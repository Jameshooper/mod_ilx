package net.mcreator.modilx.procedures;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.DamageSource;
import net.minecraft.potion.EffectInstance;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.potion.TelekinesisPotionEffect;
import net.mcreator.modilx.potion.TelekinesisOnPotionEffect;
import net.mcreator.modilx.potion.NewkillPotionEffect;
import net.mcreator.modilx.potion.Newkill7PotionEffect;
import net.mcreator.modilx.potion.Newkill6PotionEffect;
import net.mcreator.modilx.potion.Killsget5PotionEffect;
import net.mcreator.modilx.potion.KillsPotionEffect;
import net.mcreator.modilx.potion.CooldownPotionEffect;
import net.mcreator.modilx.block.CatGoldBlockBlock;
import net.mcreator.modilx.ModIlxMod;

import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Map;
import java.util.List;
import java.util.Comparator;
import java.util.Collection;

public class TelekinesisPowerOnKeyPressedProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure TelekinesisPowerOnKeyPressed!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure TelekinesisPowerOnKeyPressed!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure TelekinesisPowerOnKeyPressed!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure TelekinesisPowerOnKeyPressed!");
			return;
		}
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure TelekinesisPowerOnKeyPressed!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		Entity entity = (Entity) dependencies.get("entity");
		if (new Object() {
			boolean check(Entity _entity) {
				if (_entity instanceof LivingEntity) {
					Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
					for (EffectInstance effect : effects) {
						if (effect.getPotion() == TelekinesisPotionEffect.potion)
							return true;
					}
				}
				return false;
			}
		}.check(entity)) {
			if (entity instanceof LivingEntity)
				((LivingEntity) entity).addPotionEffect(new EffectInstance(TelekinesisOnPotionEffect.potion, (int) 1200, (int) 1, (false), (false)));
		}
		if (new Object() {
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
		}.check(entity) && !(new Object() {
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
			}.check(entity) >= 1000) {
				if (entity instanceof LivingEntity)
					((LivingEntity) entity).addPotionEffect(new EffectInstance(CooldownPotionEffect.potion, (int) 120, (int) 1, (false), (false)));
				if (world instanceof World && !world.isRemote()) {
					((World) world)
							.playSound(null, new BlockPos(x, y, z),
									(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
											.getValue(new ResourceLocation("block.enchantment_table.use")),
									SoundCategory.NEUTRAL, (float) 1, (float) 0.7);
				} else {
					((World) world).playSound(x, y, z,
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS
									.getValue(new ResourceLocation("block.enchantment_table.use")),
							SoundCategory.NEUTRAL, (float) 1, (float) 0.7, false);
				}
				if (world instanceof World && !world.isRemote()) {
					((World) world).playSound(null, new BlockPos(x, y, z),
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:glitchsoundmod")),
							SoundCategory.NEUTRAL, (float) 1, (float) 1);
				} else {
					((World) world).playSound(x, y, z,
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:glitchsoundmod")),
							SoundCategory.NEUTRAL, (float) 1, (float) 1, false);
				}
				{
					List<Entity> _entfound = world
							.getEntitiesWithinAABB(Entity.class,
									new AxisAlignedBB(x - (6 / 2d), y - (6 / 2d), z - (6 / 2d), x + (6 / 2d), y + (6 / 2d), z + (6 / 2d)), null)
							.stream().sorted(new Object() {
								Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
									return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
								}
							}.compareDistOf(x, y, z)).collect(Collectors.toList());
					for (Entity entityiterator : _entfound) {
						if (!(entity == entityiterator)) {
							if (entityiterator instanceof PlayerEntity || entityiterator instanceof ServerPlayerEntity) {
								entityiterator.attackEntityFrom(DamageSource.GENERIC, (float) 30);
								if (!entityiterator.isAlive()) {
									if (entity instanceof LivingEntity)
										((LivingEntity) entity)
												.addPotionEffect(new EffectInstance(NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
									if (entity instanceof LivingEntity)
										((LivingEntity) entity).addPotionEffect(
												new EffectInstance(Killsget5PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
									if (entity instanceof LivingEntity)
										((LivingEntity) entity)
												.addPotionEffect(new EffectInstance(Newkill6PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
									if (entity instanceof LivingEntity)
										((LivingEntity) entity)
												.addPotionEffect(new EffectInstance(Newkill7PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
									if (world
											.isAirBlock(new BlockPos(entityiterator.getPosX(), entityiterator.getPosY(), entityiterator.getPosZ()))) {
										world.setBlockState(
												new BlockPos(entityiterator.getPosX(), entityiterator.getPosY(), entityiterator.getPosZ()),
												CatGoldBlockBlock.block.getDefaultState(), 3);
									}
								}
							} else {
								if (!entityiterator.isInvulnerable()) {
									if (!entityiterator.world.isRemote())
										entityiterator.remove();
									if (world
											.isAirBlock(new BlockPos(entityiterator.getPosX(), entityiterator.getPosY(), entityiterator.getPosZ()))) {
										world.setBlockState(
												new BlockPos(entityiterator.getPosX(), entityiterator.getPosY(), entityiterator.getPosZ()),
												CatGoldBlockBlock.block.getDefaultState(), 3);
									}
									if (entity instanceof LivingEntity)
										((LivingEntity) entity)
												.addPotionEffect(new EffectInstance(NewkillPotionEffect.potion, (int) 1, (int) 1, (false), (false)));
									if (entity instanceof LivingEntity)
										((LivingEntity) entity).addPotionEffect(
												new EffectInstance(Killsget5PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
									if (entity instanceof LivingEntity)
										((LivingEntity) entity)
												.addPotionEffect(new EffectInstance(Newkill6PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
									if (entity instanceof LivingEntity)
										((LivingEntity) entity)
												.addPotionEffect(new EffectInstance(Newkill7PotionEffect.potion, (int) 1, (int) 1, (false), (false)));
								}
							}
						}
					}
				}
			}
		}
	}
}

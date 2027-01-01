package net.mcreator.modilx.procedures;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.server.ServerWorld;
import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.Effects;
import net.minecraft.potion.EffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.potion.KillsPotionEffect;
import net.mcreator.modilx.particle.EfefefectredParticle;
import net.mcreator.modilx.item.KillstreakItem;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;
import java.util.Collection;

public class Onkilled2Procedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure Onkilled2!");
			return;
		}
		if (dependencies.get("sourceentity") == null) {
			if (!dependencies.containsKey("sourceentity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency sourceentity for procedure Onkilled2!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		Entity sourceentity = (Entity) dependencies.get("sourceentity");
		if (((sourceentity instanceof LivingEntity) ? ((LivingEntity) sourceentity).getHeldItemMainhand() : ItemStack.EMPTY)
				.getItem() == KillstreakItem.block) {
			if (world instanceof World && !world.isRemote()) {
				((World) world).playSound(null, new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
						(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:killstreak_kill")),
						SoundCategory.NEUTRAL, (float) 4, (float) 1);
			} else {
				((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
						(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:killstreak_kill")),
						SoundCategory.NEUTRAL, (float) 4, (float) 1, false);
			}
			if (world instanceof ServerWorld) {
				((ServerWorld) world).spawnParticle(EfefefectredParticle.particle, (sourceentity.getPosX()), (sourceentity.getPosY()),
						(sourceentity.getPosZ()), (int) 50, 1.2, 1.2, 1.2, 0.8);
			}
			if (sourceentity instanceof LivingEntity)
				((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.BLINDNESS, (int) 20, (int) 1, (false), (false)));
			if (sourceentity instanceof LivingEntity)
				((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.NIGHT_VISION, (int) 20, (int) 1, (false), (false)));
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
					((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(KillsPotionEffect.potion, (int) 999999999, (int) 1));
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
					((World) world).playSound(null, new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:tacobell")),
							SoundCategory.NEUTRAL, (float) 9, (float) 1);
				} else {
					((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:tacobell")),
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
					((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(KillsPotionEffect.potion, (int) 999999999, (int) (new Object() {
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
					((World) world).playSound(null, new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:tacobell")),
							SoundCategory.NEUTRAL, (float) 9, (float) 1);
				} else {
					((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:tacobell")),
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
			}.check(sourceentity) > 10 && new Object() {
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
			}.check(sourceentity) < 75) {
				if (Math.random() < 0.33) {
					if (sourceentity instanceof LivingEntity)
						((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) (new Object() {
							int check(Entity _entity) {
								if (_entity instanceof LivingEntity) {
									Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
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
			}.check(sourceentity) < 50) {
				if (Math.random() < 0.3) {
					if (sourceentity instanceof LivingEntity)
						((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) (new Object() {
							int check(Entity _entity) {
								if (_entity instanceof LivingEntity) {
									Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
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
	}
}

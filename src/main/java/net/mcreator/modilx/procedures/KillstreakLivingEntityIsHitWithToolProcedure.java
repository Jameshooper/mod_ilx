package net.mcreator.modilx.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.common.MinecraftForge;

import net.minecraft.world.server.ServerWorld;
import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.world.Explosion;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.DamageSource;
import net.minecraft.potion.Effects;
import net.minecraft.potion.EffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.effect.LightningBoltEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.Entity;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantment;

import net.mcreator.modilx.potion.Strk50PotionEffect;
import net.mcreator.modilx.potion.Strk25PotionEffect;
import net.mcreator.modilx.potion.Strk10PotionEffect;
import net.mcreator.modilx.potion.KillsPotionEffect;
import net.mcreator.modilx.potion.HelmetPotionEffect;
import net.mcreator.modilx.ModIlxMod;

import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Map;
import java.util.List;
import java.util.Comparator;
import java.util.Collection;

public class KillstreakLivingEntityIsHitWithToolProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure KillstreakLivingEntityIsHitWithTool!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure KillstreakLivingEntityIsHitWithTool!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure KillstreakLivingEntityIsHitWithTool!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure KillstreakLivingEntityIsHitWithTool!");
			return;
		}
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure KillstreakLivingEntityIsHitWithTool!");
			return;
		}
		if (dependencies.get("sourceentity") == null) {
			if (!dependencies.containsKey("sourceentity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency sourceentity for procedure KillstreakLivingEntityIsHitWithTool!");
			return;
		}
		if (dependencies.get("itemstack") == null) {
			if (!dependencies.containsKey("itemstack"))
				ModIlxMod.LOGGER.warn("Failed to load dependency itemstack for procedure KillstreakLivingEntityIsHitWithTool!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		Entity entity = (Entity) dependencies.get("entity");
		Entity sourceentity = (Entity) dependencies.get("sourceentity");
		ItemStack itemstack = (ItemStack) dependencies.get("itemstack");
		if ((itemstack).isEnchanted() && new Object() {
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
		}.check(sourceentity) < 2) {
			{
				Map<Enchantment, Integer> _enchantments = EnchantmentHelper.getEnchantments(itemstack);
				if (_enchantments.containsKey(Enchantments.KNOCKBACK)) {
					_enchantments.remove(Enchantments.KNOCKBACK);
					EnchantmentHelper.setEnchantments(_enchantments, itemstack);
				}
			}
			{
				Map<Enchantment, Integer> _enchantments = EnchantmentHelper.getEnchantments(itemstack);
				if (_enchantments.containsKey(Enchantments.FIRE_ASPECT)) {
					_enchantments.remove(Enchantments.FIRE_ASPECT);
					EnchantmentHelper.setEnchantments(_enchantments, itemstack);
				}
			}
			{
				Map<Enchantment, Integer> _enchantments = EnchantmentHelper.getEnchantments(itemstack);
				if (_enchantments.containsKey(Enchantments.SWEEPING)) {
					_enchantments.remove(Enchantments.SWEEPING);
					EnchantmentHelper.setEnchantments(_enchantments, itemstack);
				}
			}
			{
				Map<Enchantment, Integer> _enchantments = EnchantmentHelper.getEnchantments(itemstack);
				if (_enchantments.containsKey(Enchantments.BANE_OF_ARTHROPODS)) {
					_enchantments.remove(Enchantments.BANE_OF_ARTHROPODS);
					EnchantmentHelper.setEnchantments(_enchantments, itemstack);
				}
			}
			{
				Map<Enchantment, Integer> _enchantments = EnchantmentHelper.getEnchantments(itemstack);
				if (_enchantments.containsKey(Enchantments.SMITE)) {
					_enchantments.remove(Enchantments.SMITE);
					EnchantmentHelper.setEnchantments(_enchantments, itemstack);
				}
			}
		}
		if (!entity.isAlive()) {
			if (world instanceof World && !world.isRemote()) {
				((World) world).playSound(null, new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
						(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:tacobell")),
						SoundCategory.NEUTRAL, (float) 5, (float) 1);
			} else {
				((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
						(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:tacobell")),
						SoundCategory.NEUTRAL, (float) 5, (float) 1, false);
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
			}.check(sourceentity)) {
				if (sourceentity instanceof LivingEntity)
					((LivingEntity) sourceentity)
							.addPotionEffect(new EffectInstance(KillsPotionEffect.potion, (int) 999999999, (int) 1, (true), (true)));
			}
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
				}.check(sourceentity) + 1), (true), (true)));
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
			if (sourceentity instanceof PlayerEntity && !sourceentity.world.isRemote()) {
				((PlayerEntity) sourceentity).sendStatusMessage(new StringTextComponent((new java.text.DecimalFormat("##.##").format(new Object() {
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
			if (Math.random() < 0.3 && new Object() {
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
			}.check(sourceentity) < 25) {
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
			if (Math.random() < 0.25 && new Object() {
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
			if (Math.random() < 0.25 && new Object() {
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
			}.check(sourceentity) > 76 && new Object() {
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
			}.check(sourceentity) < 250) {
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
				if (sourceentity instanceof LivingEntity)
					((LivingEntity) sourceentity)
							.addPotionEffect(new EffectInstance(Strk50PotionEffect.potion, (int) 7600, (int) 20, (false), (false)));
				if (sourceentity instanceof LivingEntity) {
					((LivingEntity) sourceentity).removePotionEffect(Effects.SPEED);
				}
				if (sourceentity instanceof LivingEntity)
					((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 20, (false), (false)));
				if (sourceentity instanceof LivingEntity)
					((LivingEntity) sourceentity)
							.addPotionEffect(new EffectInstance(Effects.INVISIBILITY, (int) 999999999, (int) 1, (false), (false)));
				if (sourceentity instanceof LivingEntity)
					((LivingEntity) sourceentity)
							.addPotionEffect(new EffectInstance(Effects.NIGHT_VISION, (int) 999999999, (int) 1, (false), (false)));
				if (sourceentity instanceof LivingEntity)
					((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.REGENERATION, (int) 600, (int) 3, (false), (false)));
				if (world instanceof ServerWorld) {
					LightningBoltEntity _ent = EntityType.LIGHTNING_BOLT.create((World) world);
					_ent.moveForced(
							Vector3d.copyCenteredHorizontally(new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ())));
					_ent.setEffectOnly(true);
					((World) world).addEntity(_ent);
				}
				if (world instanceof World && !world.isRemote()) {
					((World) world).playSound(null, new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:kill_streak_50")),
							SoundCategory.NEUTRAL, (float) 26, (float) 1);
				} else {
					((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:kill_streak_50")),
							SoundCategory.NEUTRAL, (float) 26, (float) 1, false);
				}
				if (world instanceof World && !world.isRemote()) {
					((World) world).playSound(null, new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:big_explosion")),
							SoundCategory.NEUTRAL, (float) 30, (float) 0.8);
				} else {
					((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:big_explosion")),
							SoundCategory.NEUTRAL, (float) 30, (float) 0.8, false);
				}
				{
					List<Entity> _entfound = world
							.getEntitiesWithinAABB(Entity.class,
									new AxisAlignedBB((sourceentity.getPosX()) - (50 / 2d), (sourceentity.getPosY()) - (50 / 2d),
											(sourceentity.getPosZ()) - (50 / 2d), (sourceentity.getPosX()) + (50 / 2d),
											(sourceentity.getPosY()) + (50 / 2d), (sourceentity.getPosZ()) + (50 / 2d)),
									null)
							.stream().sorted(new Object() {
								Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
									return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
								}
							}.compareDistOf((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ())))
							.collect(Collectors.toList());
					for (Entity entityiterator : _entfound) {
						if (entityiterator instanceof LivingEntity)
							((LivingEntity) entityiterator)
									.addPotionEffect(new EffectInstance(Effects.BLINDNESS, (int) 2500, (int) 1, (true), (true)));
						if (entityiterator instanceof LivingEntity)
							((LivingEntity) entityiterator).addPotionEffect(new EffectInstance(Effects.NAUSEA, (int) 200, (int) 1, (true), (true)));
						if (entityiterator instanceof LivingEntity)
							((LivingEntity) entityiterator).addPotionEffect(new EffectInstance(Effects.POISON, (int) 600, (int) 1, (true), (true)));
						if (entityiterator instanceof LivingEntity)
							((LivingEntity) entityiterator).addPotionEffect(new EffectInstance(Effects.WEAKNESS, (int) 600, (int) 1, (true), (true)));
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
						if (sourceentity instanceof LivingEntity)
							((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999, (int) 8, (false), (false)));
						if (sourceentity instanceof LivingEntity) {
							((LivingEntity) sourceentity).removePotionEffect(Effects.BLINDNESS);
						}
						if (sourceentity instanceof LivingEntity) {
							((LivingEntity) sourceentity).removePotionEffect(Effects.NAUSEA);
						}
						if (sourceentity instanceof LivingEntity) {
							((LivingEntity) sourceentity).removePotionEffect(Effects.POISON);
						}
						if (sourceentity instanceof LivingEntity) {
							((LivingEntity) sourceentity).removePotionEffect(Effects.WEAKNESS);
						}
						MinecraftForge.EVENT_BUS.unregister(this);
					}
				}.start(world, (int) 15);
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
					((World) world).playSound(null, new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:kill_streak_25")),
							SoundCategory.NEUTRAL, (float) 20, (float) 1);
				} else {
					((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:kill_streak_25")),
							SoundCategory.NEUTRAL, (float) 20, (float) 1, false);
				}
				if (sourceentity instanceof LivingEntity)
					((LivingEntity) sourceentity)
							.addPotionEffect(new EffectInstance(Strk25PotionEffect.potion, (int) 5080, (int) 5, (false), (false)));
				if (sourceentity instanceof LivingEntity)
					((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.SLOWNESS, (int) 999999999, (int) 2, (false), (false)));
				{
					Map<Enchantment, Integer> _enchantments = EnchantmentHelper.getEnchantments(itemstack);
					if (_enchantments.containsKey(Enchantments.FIRE_ASPECT)) {
						_enchantments.remove(Enchantments.FIRE_ASPECT);
						EnchantmentHelper.setEnchantments(_enchantments, itemstack);
					}
				}
				if (sourceentity instanceof LivingEntity) {
					((LivingEntity) sourceentity).removePotionEffect(Effects.SPEED);
				}
				if (sourceentity instanceof PlayerEntity) {
					((PlayerEntity) sourceentity).abilities.disableDamage = (true);
					((PlayerEntity) sourceentity).sendPlayerAbilities();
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
						if (sourceentity instanceof PlayerEntity) {
							((PlayerEntity) sourceentity).abilities.disableDamage = (false);
							((PlayerEntity) sourceentity).sendPlayerAbilities();
						}
						if (sourceentity instanceof LivingEntity)
							((LivingEntity) sourceentity)
									.addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 9, (false), (false)));
						if (sourceentity instanceof LivingEntity)
							((LivingEntity) sourceentity)
									.addPotionEffect(new EffectInstance(Effects.GLOWING, (int) 999999999, (int) 2, (false), (false)));
						if (sourceentity instanceof LivingEntity)
							((LivingEntity) sourceentity)
									.addPotionEffect(new EffectInstance(KillsPotionEffect.potion, (int) 999999999, (int) 26, (true), (true)));
						if (sourceentity instanceof LivingEntity) {
							((LivingEntity) sourceentity).removePotionEffect(Effects.SLOWNESS);
						}
						MinecraftForge.EVENT_BUS.unregister(this);
					}
				}.start(world, (int) 145);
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
				if (sourceentity instanceof LivingEntity) {
					((LivingEntity) sourceentity).removePotionEffect(Effects.SPEED);
				}
				if (sourceentity instanceof LivingEntity) {
					((LivingEntity) sourceentity).removePotionEffect(Effects.STRENGTH);
				}
				if (sourceentity instanceof PlayerEntity && !sourceentity.world.isRemote()) {
					((PlayerEntity) sourceentity).sendStatusMessage(new StringTextComponent("new ability unlocked press F"), (false));
				}
				{
					List<Entity> _entfound = world
							.getEntitiesWithinAABB(Entity.class,
									new AxisAlignedBB((sourceentity.getPosX()) - (100 / 2d), (sourceentity.getPosY()) - (100 / 2d),
											(sourceentity.getPosZ()) - (100 / 2d), (sourceentity.getPosX()) + (100 / 2d),
											(sourceentity.getPosY()) + (100 / 2d), (sourceentity.getPosZ()) + (100 / 2d)),
									null)
							.stream().sorted(new Object() {
								Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
									return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
								}
							}.compareDistOf((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ())))
							.collect(Collectors.toList());
					for (Entity entityiterator : _entfound) {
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
						}.check(entityiterator))) {
							entityiterator.setMotion(0, 3, 0);
						}
					}
				}
				if (world instanceof World && !world.isRemote()) {
					((World) world).playSound(null, new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:kill_streak_75")),
							SoundCategory.NEUTRAL, (float) 35, (float) 1);
				} else {
					((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:kill_streak_75")),
							SoundCategory.NEUTRAL, (float) 35, (float) 1, false);
				}
				if (world instanceof World && !world.isRemote()) {
					((World) world).playSound(null, new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:baaaaaam")),
							SoundCategory.NEUTRAL, (float) 34, (float) 1);
				} else {
					((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:baaaaaam")),
							SoundCategory.NEUTRAL, (float) 34, (float) 1, false);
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
							((LivingEntity) sourceentity)
									.addPotionEffect(new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 6, (false), (false)));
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
			}.check(sourceentity) == 10) {
				if (world instanceof World && !world.isRemote()) {
					((World) world).playSound(null, new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:kill_streak_10")),
							SoundCategory.NEUTRAL, (float) 17, (float) 1);
				} else {
					((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:kill_streak_10")),
							SoundCategory.NEUTRAL, (float) 17, (float) 1, false);
				}
				if (sourceentity instanceof LivingEntity)
					((LivingEntity) sourceentity)
							.addPotionEffect(new EffectInstance(Strk10PotionEffect.potion, (int) 9120, (int) 1, (false), (false)));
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
					((World) world).playSound(null, new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:kill_streak_100")),
							SoundCategory.NEUTRAL, (float) 45, (float) 1);
				} else {
					((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:kill_streak_100")),
							SoundCategory.NEUTRAL, (float) 45, (float) 1, false);
				}
				{
					List<Entity> _entfound = world
							.getEntitiesWithinAABB(Entity.class,
									new AxisAlignedBB((sourceentity.getPosX()) - (30 / 2d), (sourceentity.getPosY()) - (30 / 2d),
											(sourceentity.getPosZ()) - (30 / 2d), (sourceentity.getPosX()) + (30 / 2d),
											(sourceentity.getPosY()) + (30 / 2d), (sourceentity.getPosZ()) + (30 / 2d)),
									null)
							.stream().sorted(new Object() {
								Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
									return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
								}
							}.compareDistOf((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ())))
							.collect(Collectors.toList());
					for (Entity entityiterator : _entfound) {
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
						}.check(entityiterator))) {
							entity.attackEntityFrom(DamageSource.WITHER, (float) 20);
						}
					}
				}
				if (sourceentity instanceof PlayerEntity) {
					((PlayerEntity) sourceentity).abilities.disableDamage = (true);
					((PlayerEntity) sourceentity).sendPlayerAbilities();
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
						if (world instanceof World && !((World) world).isRemote) {
							((World) world).createExplosion(null, (int) (sourceentity.getPosX()), (int) (sourceentity.getPosY()),
									(int) (sourceentity.getPosZ()), (float) 50, Explosion.Mode.DESTROY);
						}
						if (sourceentity instanceof LivingEntity)
							((LivingEntity) sourceentity)
									.addPotionEffect(new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 60, (false), (false)));
						if (sourceentity instanceof LivingEntity)
							((LivingEntity) sourceentity)
									.addPotionEffect(new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 20, (false), (false)));
						if (sourceentity instanceof LivingEntity)
							((LivingEntity) sourceentity)
									.addPotionEffect(new EffectInstance(Effects.HEALTH_BOOST, (int) 999999999, (int) 12, (false), (false)));
						if (sourceentity instanceof LivingEntity)
							((LivingEntity) sourceentity)
									.addPotionEffect(new EffectInstance(Effects.RESISTANCE, (int) 999999999, (int) 6, (false), (false)));
						MinecraftForge.EVENT_BUS.unregister(this);
					}
				}.start(world, (int) 640);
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
						if (sourceentity instanceof PlayerEntity) {
							((PlayerEntity) sourceentity).abilities.disableDamage = (false);
							((PlayerEntity) sourceentity).sendPlayerAbilities();
						}
						MinecraftForge.EVENT_BUS.unregister(this);
					}
				}.start(world, (int) 720);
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
		}.check(sourceentity) < 10) {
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
					((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 1, (false), (false)));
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
			}.check(sourceentity) == 3) {
				(itemstack).addEnchantment(Enchantments.KNOCKBACK, (int) 1);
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
					((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 1, (false), (false)));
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
					((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 2, (false), (false)));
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
			}.check(sourceentity) == 6) {
				if (sourceentity instanceof LivingEntity)
					((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.SATURATION, (int) 999999999, (int) 1, (false), (false)));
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
					((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 2, (false), (false)));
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
			}.check(sourceentity) == 8) {
				(itemstack).addEnchantment(Enchantments.KNOCKBACK, (int) 2);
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
					((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 3, (false), (false)));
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
		}.check(sourceentity) < 25) {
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
			}.check(sourceentity) == 11) {
				(itemstack).addEnchantment(Enchantments.FIRE_ASPECT, (int) 1);
				if (sourceentity instanceof LivingEntity)
					((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 3, (false), (false)));
				if (sourceentity instanceof LivingEntity)
					((LivingEntity) sourceentity)
							.addPotionEffect(new EffectInstance(Effects.FIRE_RESISTANCE, (int) 999999999, (int) 2, (false), (false)));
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
			}.check(sourceentity) == 12) {
				if (sourceentity instanceof LivingEntity)
					((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 4, (false), (false)));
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
			}.check(sourceentity) == 14) {
				if (sourceentity instanceof LivingEntity)
					((LivingEntity) sourceentity)
							.addPotionEffect(new EffectInstance(Effects.HEALTH_BOOST, (int) 999999999, (int) 2, (false), (false)));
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
			}.check(sourceentity) == 15) {
				(itemstack).addEnchantment(Enchantments.KNOCKBACK, (int) 3);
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
				(itemstack).addEnchantment(Enchantments.KNOCKBACK, (int) 4);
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
				if (sourceentity instanceof LivingEntity)
					((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 5, (false), (false)));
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
		}.check(sourceentity) < 50 && new Object() {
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
		}.check(sourceentity) > 25) {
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
			}.check(sourceentity) == 27) {
				if (sourceentity instanceof LivingEntity)
					((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.RESISTANCE, (int) 999999999, (int) 1, (false), (false)));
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
			}.check(sourceentity) == 29) {
				(itemstack).addEnchantment(Enchantments.KNOCKBACK, (int) 6);
				if (sourceentity instanceof LivingEntity)
					((LivingEntity) sourceentity)
							.addPotionEffect(new EffectInstance(Effects.HEALTH_BOOST, (int) 999999999, (int) 5, (false), (false)));
				if (sourceentity instanceof LivingEntity)
					((LivingEntity) sourceentity)
							.addPotionEffect(new EffectInstance(HelmetPotionEffect.potion, (int) 999999999, (int) 11, (false), (false)));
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
				(itemstack).addEnchantment(Enchantments.KNOCKBACK, (int) 8);
				(itemstack).addEnchantment(Enchantments.BANE_OF_ARTHROPODS, (int) 1);
				if (sourceentity instanceof LivingEntity)
					((LivingEntity) sourceentity)
							.addPotionEffect(new EffectInstance(Effects.HEALTH_BOOST, (int) 999999999, (int) 7, (false), (false)));
				if (sourceentity instanceof LivingEntity)
					((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 14, (false), (false)));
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
			}.check(sourceentity) == 38) {
				(itemstack).addEnchantment(Enchantments.KNOCKBACK, (int) 9);
				(itemstack).addEnchantment(Enchantments.BANE_OF_ARTHROPODS, (int) 3);
				if (sourceentity instanceof LivingEntity)
					((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 15, (false), (false)));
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
			}.check(sourceentity) == 43) {
				(itemstack).addEnchantment(Enchantments.KNOCKBACK, (int) 10);
				(itemstack).addEnchantment(Enchantments.BANE_OF_ARTHROPODS, (int) 4);
				(itemstack).addEnchantment(Enchantments.SMITE, (int) 2);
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
			}.check(sourceentity) == 48) {
				if (sourceentity instanceof LivingEntity)
					((LivingEntity) sourceentity)
							.addPotionEffect(new EffectInstance(Effects.HEALTH_BOOST, (int) 999999999, (int) 9, (false), (false)));
				if (sourceentity instanceof LivingEntity)
					((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.RESISTANCE, (int) 999999999, (int) 2, (false), (false)));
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
		}.check(sourceentity) > 49 && new Object() {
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
			if (world instanceof ServerWorld) {
				LightningBoltEntity _ent = EntityType.LIGHTNING_BOLT.create((World) world);
				_ent.moveForced(Vector3d.copyCenteredHorizontally(new BlockPos(x, y, z)));
				_ent.setEffectOnly(false);
				((World) world).addEntity(_ent);
			}
			if (world instanceof World && !world.isRemote()) {
				((World) world).playSound(null, new BlockPos(sourceentity.getPosX(), sourceentity.getPosY(), sourceentity.getPosZ()),
						(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:baaaaaam")),
						SoundCategory.NEUTRAL, (float) 8, (float) 1.2);
			} else {
				((World) world).playSound((sourceentity.getPosX()), (sourceentity.getPosY()), (sourceentity.getPosZ()),
						(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:baaaaaam")),
						SoundCategory.NEUTRAL, (float) 8, (float) 1.2, false);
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
			}.check(sourceentity) < 52) {
				if (entity instanceof LivingEntity)
					((LivingEntity) entity).addPotionEffect(new EffectInstance(Effects.WEAKNESS, (int) 200, (int) 2, (false), (false)));
			} else if (new Object() {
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
			}.check(sourceentity) < 58) {
				if (entity instanceof LivingEntity)
					((LivingEntity) entity).addPotionEffect(new EffectInstance(Effects.WEAKNESS, (int) 250, (int) 3, (false), (false)));
			} else if (new Object() {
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
			}.check(sourceentity) < 60) {
				if (entity instanceof LivingEntity)
					((LivingEntity) entity).addPotionEffect(new EffectInstance(Effects.WEAKNESS, (int) 300, (int) 4, (false), (false)));
			} else if (new Object() {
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
			}.check(sourceentity) < 64) {
				if (entity instanceof LivingEntity)
					((LivingEntity) entity).addPotionEffect(new EffectInstance(Effects.WEAKNESS, (int) 400, (int) 5, (false), (false)));
			} else if (new Object() {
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
			}.check(sourceentity) < 70) {
				if (entity instanceof LivingEntity)
					((LivingEntity) entity).addPotionEffect(new EffectInstance(Effects.WEAKNESS, (int) 500, (int) 5, (false), (false)));
			} else {
				if (entity instanceof LivingEntity)
					((LivingEntity) entity).addPotionEffect(new EffectInstance(Effects.WEAKNESS, (int) 1000, (int) 6, (false), (false)));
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
		}.check(sourceentity) == 54) {
			if (sourceentity instanceof LivingEntity)
				((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 22, (false), (false)));
			if (sourceentity instanceof LivingEntity)
				((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 9, (false), (false)));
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
		}.check(sourceentity) == 58) {
			if (sourceentity instanceof LivingEntity)
				((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 25, (false), (false)));
			if (sourceentity instanceof LivingEntity)
				((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 10, (false), (false)));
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
		}.check(sourceentity) == 60) {
			if (sourceentity instanceof LivingEntity)
				((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 12, (false), (false)));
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
		}.check(sourceentity) == 64) {
			if (sourceentity instanceof LivingEntity)
				((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 14, (false), (false)));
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
		}.check(sourceentity) == 70) {
			if (sourceentity instanceof LivingEntity)
				((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 16, (false), (false)));
			if (sourceentity instanceof LivingEntity)
				((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.STRENGTH, (int) 999999999, (int) 30, (false), (false)));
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
		}.check(sourceentity) == 77) {
			if (sourceentity instanceof LivingEntity)
				((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 1, (false), (false)));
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
		}.check(sourceentity) == 78) {
			if (sourceentity instanceof LivingEntity)
				((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 2, (false), (false)));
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
		}.check(sourceentity) == 82) {
			if (sourceentity instanceof LivingEntity)
				((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 3, (false), (false)));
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
		}.check(sourceentity) == 87) {
			if (sourceentity instanceof LivingEntity)
				((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 4, (false), (false)));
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
		}.check(sourceentity) == 90) {
			if (sourceentity instanceof LivingEntity)
				((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 5, (false), (false)));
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
		}.check(sourceentity) == 95) {
			if (sourceentity instanceof LivingEntity)
				((LivingEntity) sourceentity).addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999999, (int) 6, (false), (false)));
		}
	}
}

package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.util.Prediction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.client.Minecraft;

import net.mcreator.modilx.init.ModIlxModItems;
import net.mcreator.modilx.init.ModIlxModBlocks;

public class KindermunaFoodEatenProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double randomnumber = 0;
		randomnumber = Math.round(Math.random() * 10);
		if (randomnumber == 0) {
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:failspongebob")), SoundSource.NEUTRAL, 1, 1);
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:failspongebob")), SoundSource.NEUTRAL, 1, 1, false);
				}
			}
		}
		if (randomnumber == 1) {
			if (Math.random() < 0.01) {
				if (Math.random() < 0.5) {
					if (entity instanceof Player _player) {
						ItemStack _setstack = new ItemStack(ModIlxModItems.RAINBOWCROSAANT.get()).copy();
						_setstack.setCount(1);
						_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
					}
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:flashbang")), SoundSource.NEUTRAL, 1, 1);
						} else {
							_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:flashbang")), SoundSource.NEUTRAL, 1, 1, false);
						}
					}
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(MobEffects.SPEED, 200, 10));
				} else {
					if (entity instanceof Player _player) {
						ItemStack _setstack = new ItemStack(ModIlxModBlocks.LOOPBLOCK.get()).copy();
						_setstack.setCount(1);
						_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
					}
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:toom_loud")), SoundSource.NEUTRAL, 1, 1);
						} else {
							_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:toom_loud")), SoundSource.NEUTRAL, 1, 1, false);
						}
					}
				}
			} else {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(ModIlxModItems.MURKKKK.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
			}
		}
		if (randomnumber == 2) {
			if (entity instanceof Player _player) {
				ItemStack _setstack = new ItemStack(ModIlxModItems.NOKKAHULLU.get()).copy();
				_setstack.setCount(1);
				_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
			}
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:omg")), SoundSource.NEUTRAL, 1, 1);
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:omg")), SoundSource.NEUTRAL, 1, 1, false);
				}
			}
			if (world.isClientSide() && Minecraft.getInstance().player != null)
				Minecraft.getInstance().player.displayItemActivation(new ItemStack(ModIlxModItems.NOKKAHULLU.get()));
		}
		if (randomnumber == 3) {
			if (entity instanceof Player _player) {
				ItemStack _setstack = new ItemStack(ModIlxModItems.ANVILKYNA.get()).copy();
				_setstack.setCount(1);
				_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
			}
		}
		if (randomnumber == 4) {
			if (entity instanceof Player _player) {
				ItemStack _setstack = new ItemStack(ModIlxModItems.DASGREEN_BALLOON.get()).copy();
				_setstack.setCount(1);
				_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
			}
		}
		if (randomnumber == 5) {
			if (entity instanceof Player _player) {
				ItemStack _setstack = new ItemStack(ModIlxModItems.RAHA.get()).copy();
				_setstack.setCount(1);
				_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
			}
		}
		if (randomnumber == 6) {
			if (entity instanceof Player _player) {
				ItemStack _setstack = new ItemStack(ModIlxModItems.MEGA_NUT.get()).copy();
				_setstack.setCount(1);
				_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
			}
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:murkanutlivingsound")), SoundSource.NEUTRAL, 1, 1);
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:murkanutlivingsound")), SoundSource.NEUTRAL, 1, 1, false);
				}
			}
		}
		if (randomnumber == 7) {
			if (entity instanceof Player _player) {
				ItemStack _setstack = new ItemStack(ModIlxModItems.SQUISHY.get()).copy();
				_setstack.setCount(1);
				_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
			}
		}
		if (randomnumber == 8) {
			if (entity instanceof Player _player) {
				ItemStack _setstack = new ItemStack(ModIlxModBlocks.PINBALLBUMBER.get()).copy();
				_setstack.setCount(1);
				_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
			}
		}
		if (randomnumber == 9) {
			if (entity instanceof Player _player) {
				ItemStack _setstack = new ItemStack(ModIlxModItems.KILLAHDUKSENPAPANOITA.get()).copy();
				_setstack.setCount(1);
				_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
			}
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:fart/pooooping")), SoundSource.NEUTRAL, 1, 1);
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:fart/pooooping")), SoundSource.NEUTRAL, 1, 1, false);
				}
			}
		}
		if (randomnumber == 10) {
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:failspongebob")), SoundSource.NEUTRAL, 1, 1);
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:failspongebob")), SoundSource.NEUTRAL, 1, 1, false);
				}
			}
		}
	}
}
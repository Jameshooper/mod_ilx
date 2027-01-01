package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.util.Prediction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModItems;

public class LotterytickedRightClickedInAirProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof Player _player) {
			ItemStack _stktoremove = new ItemStack(ModIlxModItems.LOTTERYTICKED.get());
			_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), false, 1, _player.inventoryMenu.getCraftSlots());
		}
		if (entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(MobEffects.LUCK)) {
			if (Math.random() < 0.0005 + (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(MobEffects.LUCK) ? _livEnt.getEffect(MobEffects.LUCK).getAmplifier() : 0) / 10) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(ModIlxModItems.RAHA_1000000.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				if (entity instanceof ServerPlayer _player)
					_player.sendSystemMessage(Component.literal("you just won 1 000 000 eur omggg"), false);
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:oh_my_god")), SoundSource.NEUTRAL, 6, 1);
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:oh_my_god")), SoundSource.NEUTRAL, 6, 1, false);
					}
				}
			} else if (Math.random() < 0.7) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(ModIlxModItems.RAHA_10000.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				if (entity instanceof ServerPlayer _player)
					_player.sendSystemMessage(Component.literal("you just won 10 000 eur"), false);
			} else {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:fart/pooooping")), SoundSource.NEUTRAL, 6, 1);
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:fart/pooooping")), SoundSource.NEUTRAL, 6, 1, false);
					}
				}
			}
		} else {
			if (Math.random() < 0.0005) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(ModIlxModItems.RAHA_1000000.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				if (entity instanceof ServerPlayer _player)
					_player.sendSystemMessage(Component.literal("you just won 1 000 000 eur omggg"), false);
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:oh_my_god")), SoundSource.NEUTRAL, 6, 1);
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:oh_my_god")), SoundSource.NEUTRAL, 6, 1, false);
					}
				}
			} else if (Math.random() < 0.05) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(ModIlxModItems.RAHA_10000.get()).copy();
					_setstack.setCount(1);
					_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
				}
				if (entity instanceof ServerPlayer _player)
					_player.sendSystemMessage(Component.literal("you just won 10 000 eur"), false);
			} else {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:fart/pooooping")), SoundSource.NEUTRAL, 6, 1);
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:fart/pooooping")), SoundSource.NEUTRAL, 6, 1, false);
					}
				}
			}
		}
	}
}
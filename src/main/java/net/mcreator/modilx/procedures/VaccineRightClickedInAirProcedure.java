package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.modilx.init.ModIlxModMobEffects;

public class VaccineRightClickedInAirProcedure {
	public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		if (entity instanceof Player _player) {
			ItemStack _stktoremove = itemstack;
			_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), false, 1, _player.inventoryMenu.getCraftSlots());
		}
		{
			Entity _ent = entity;
			if (_ent.level() instanceof ServerLevel _serverLevel) {
				_ent.hurtServer(_serverLevel, new DamageSource(world.holderOrThrow(DamageTypes.GENERIC)), Math.round(Math.random() * 2) + 2);
			}
		}
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(ModIlxModMobEffects.HUMALA);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(ModIlxModMobEffects.HUMALA_2);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(ModIlxModMobEffects.KUULAPAIVA);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(ModIlxModMobEffects.OOFKIROUS);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(ModIlxModMobEffects.CONFUSHION);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(ModIlxModMobEffects.REAPERPOTION);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(MobEffects.SLOWNESS);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(MobEffects.MINING_FATIGUE);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(MobEffects.NAUSEA);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(MobEffects.BLINDNESS);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(MobEffects.HUNGER);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(MobEffects.WEAKNESS);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(MobEffects.BAD_OMEN);
		if (Math.random() < 0.1) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.NAUSEA, 120, 1));
		}
		if (Math.random() < 0.1) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 120, 1));
		}
		if (Math.random() < 0.1) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.POISON, 120, 1));
		}
	}
}
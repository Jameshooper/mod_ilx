package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.modilx.init.ModIlxModMobEffects;

public class FobiasitemLivingEntityIsHitWithItemProcedure {
	public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		double randomNumberValue = 0;
		if (!world.isClientSide()) {
			randomNumberValue = Math.floor(Math.random() * 8);
			if (randomNumberValue == 0) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.ARACHNOPHOBIA, 200, 1));
			} else if (randomNumberValue == 1) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.ACHLUOPHOBIA, 200, 1));
			} else if (randomNumberValue == 2) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.CLAUSTROPHOBIA, 300, 1));
			} else if (randomNumberValue == 3) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.ODONTOPHOBIA, 200, 1));
			} else if (randomNumberValue == 4) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.GELOTOPHOBIA, 200, 1));
			} else if (randomNumberValue == 5) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.PHARMACOPHOBIA, 400, 1));
			} else if (randomNumberValue == 6) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.PYROPHOBIA, 200, 1));
			} else {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.TOXIPHOBIA, 200, 1));
			}
			itemstack.shrink(1);
		}
	}
}
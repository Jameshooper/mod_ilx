package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.ModIlxMod;

public class AchluophobiaPotionStartedappliedProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(MobEffects.NIGHT_VISION);
		ModIlxMod.queueServerWork(2, () -> {
			if (entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(ModIlxModMobEffects.ACHLUOPHOBIA)) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS,
							(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.ACHLUOPHOBIA) ? _livEnt.getEffect(ModIlxModMobEffects.ACHLUOPHOBIA).getDuration() : 0) + 3, 9, false, false));
			}
		});
	}
}
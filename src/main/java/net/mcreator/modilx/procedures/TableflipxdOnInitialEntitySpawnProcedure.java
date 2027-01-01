package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.modilx.init.ModIlxModMobEffects;

public class TableflipxdOnInitialEntitySpawnProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.COOLDOWN, (int) (200 * (Math.random() + 1)), 1, false, false));
	}
}
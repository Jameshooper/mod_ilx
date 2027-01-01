package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;

import net.mcreator.modilx.init.ModIlxModMobEffects;

public class NobadeffProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(ModIlxModMobEffects.HUMALA);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(ModIlxModMobEffects.HUMALA_2);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(ModIlxModMobEffects.SAKULUS);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(ModIlxModMobEffects.KUULAPAIVA);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(ModIlxModMobEffects.OOFKIROUS);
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
			_entity.removeEffect(MobEffects.POISON);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(MobEffects.WITHER);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(MobEffects.UNLUCK);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(MobEffects.BAD_OMEN);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(ModIlxModMobEffects.YOURGONNAEXPLODE);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(ModIlxModMobEffects.CONFUSHION);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(ModIlxModMobEffects.STOP);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(ModIlxModMobEffects.REAPERPOTION);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(ModIlxModMobEffects.TARGETPOTION);
		if (entity instanceof LivingEntity _entity)
			_entity.removeEffect(ModIlxModMobEffects.GOOFYSPIN);
	}
}
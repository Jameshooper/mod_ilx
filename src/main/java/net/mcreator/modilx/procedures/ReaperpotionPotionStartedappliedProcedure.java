package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.ModIlxMod;

public class ReaperpotionPotionStartedappliedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		ModIlxMod.queueServerWork((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.REAPERPOTION) ? _livEnt.getEffect(ModIlxModMobEffects.REAPERPOTION).getDuration() : 0) - 20, () -> {
			if (entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(ModIlxModMobEffects.REAPERPOTION)) {
				{
					Entity _ent = entity;
					if (_ent.level() instanceof ServerLevel _serverLevel) {
						_ent.hurtServer(_serverLevel, new DamageSource(world.holderOrThrow(DamageTypes.FELL_OUT_OF_WORLD)), 9999);
					}
				}
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:tacobell")), SoundSource.NEUTRAL, 1, (float) 0.5);
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:tacobell")), SoundSource.NEUTRAL, 1, (float) 0.5, false);
					}
				}
			}
		});
	}
}
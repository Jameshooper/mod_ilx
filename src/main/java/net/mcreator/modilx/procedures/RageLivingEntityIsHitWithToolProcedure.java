package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModMobEffects;

public class RageLivingEntityIsHitWithToolProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity sourceentity) {
		if (sourceentity == null)
			return;
		if (!(sourceentity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(ModIlxModMobEffects.RAGEPOTION))) {
			if (sourceentity.getPersistentData().getDoubleOr("ragelvl", 0) < 19) {
				sourceentity.getPersistentData().putDouble("ragelvl", 20);
				if (sourceentity instanceof ServerPlayer _player)
					_player.sendSystemMessage(Component.literal("20"), true);
			} else if (!(sourceentity.getPersistentData().getDoubleOr("ragelvl", 0) > 99)) {
				sourceentity.getPersistentData().putDouble("ragelvl", (sourceentity.getPersistentData().getDoubleOr("ragelvl", 0) + 20));
				if (sourceentity instanceof ServerPlayer _player)
					_player.sendSystemMessage(Component.literal((new java.text.DecimalFormat("##.##").format(sourceentity.getPersistentData().getDoubleOr("ragelvl", 0)))), true);
			}
		} else {
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:tacobell")), SoundSource.NEUTRAL, 3, 1);
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:tacobell")), SoundSource.NEUTRAL, 3, 1, false);
				}
			}
			if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.RAGEPOTION,
						(sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.RAGEPOTION) ? _livEnt.getEffect(ModIlxModMobEffects.RAGEPOTION).getDuration() : 0) + 50, 1, true, true));
		}
	}
}
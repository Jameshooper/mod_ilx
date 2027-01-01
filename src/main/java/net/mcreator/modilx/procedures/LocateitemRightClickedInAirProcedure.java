package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.network.ModIlxModVariables;
import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.ModIlxMod;

public class LocateitemRightClickedInAirProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity.isShiftKeyDown()) {
			{
				ModIlxModVariables.PlayerVariables _vars = entity.getData(ModIlxModVariables.PLAYER_VARIABLES);
				_vars.pos1x = x;
				_vars.pos2y = y;
				_vars.pos3z = z;
				_vars.markSyncDirty();
			}
		} else {
			if (!(entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(ModIlxModMobEffects.COOLDOWN))) {
				if (!(entity.getData(ModIlxModVariables.PLAYER_VARIABLES).pos2y == 0)) {
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.COOLDOWN, 120, 1, false, false));
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:adios")), SoundSource.NEUTRAL, 20, 1);
						} else {
							_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:adios")), SoundSource.NEUTRAL, 20, 1, false);
						}
					}
					ModIlxMod.queueServerWork(40, () -> {
						if (entity.isAlive()) {
							if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.STOP, 80, 1, false, false));
							if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 80, 7, false, false));
							ModIlxMod.queueServerWork(30, () -> {
								if (entity.isAlive()) {
									{
										Entity _ent = entity;
										double _tx = entity.getData(ModIlxModVariables.PLAYER_VARIABLES).pos1x;
										double _ty = entity.getData(ModIlxModVariables.PLAYER_VARIABLES).pos2y;
										double _tz = entity.getData(ModIlxModVariables.PLAYER_VARIABLES).pos3z;
										_ent.teleportTo(_tx, _ty, _tz);
										if (_ent instanceof ServerPlayer _serverPlayer)
											_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
									}
								}
							});
						}
					});
				}
			}
		}
	}
}
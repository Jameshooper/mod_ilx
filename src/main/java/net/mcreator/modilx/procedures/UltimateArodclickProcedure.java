package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.init.ModIlxModEntities;
import net.mcreator.modilx.ModIlxMod;

public class UltimateArodclickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		if (!(entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(ModIlxModMobEffects.COOLDOWN))) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.COOLDOWN, 250, 1, false, false));
			if (world instanceof ServerLevel _level) {
				itemstack.hurtAndBreak(10, _level, null, _stkprov -> {
				});
			}
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.end_portal.spawn")), SoundSource.NEUTRAL, 1, 1);
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.end_portal.spawn")), SoundSource.NEUTRAL, 1, 1, false);
				}
			}
			if (world instanceof ServerLevel _level)
				_level.sendParticles(ParticleTypes.ENCHANT, x, y, z, 60, 0.5, 0.5, 0.5, 0.1);
			ModIlxMod.queueServerWork(40, () -> {
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.POOF, (x + 2), (y + 2), (z + 2), 15, 0.5, 0.5, 0.5, 0.1);
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = ModIlxModEntities.PIKKURUINENRIIVIOPLAYERSIDE.get().spawn(_level, BlockPos.containing(x + 2, y + 2, z + 2), EntitySpawnReason.MOB_SUMMONED);
					if (entityToSpawn != null) {
					}
				}
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.POOF, (x - 2), (y + 2), (z + 2), 15, 0.5, 0.5, 0.5, 0.1);
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = ModIlxModEntities.PIKKURUINENRIIVIOPLAYERSIDE.get().spawn(_level, BlockPos.containing(x - 2, y + 2, z + 2), EntitySpawnReason.MOB_SUMMONED);
					if (entityToSpawn != null) {
					}
				}
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.POOF, (x - 2), (y + 2), (z - 2), 15, 0.5, 0.5, 0.5, 0.1);
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = ModIlxModEntities.PIKKURUINENRIIVIOPLAYERSIDE.get().spawn(_level, BlockPos.containing(x - 2, y + 2, z - 2), EntitySpawnReason.MOB_SUMMONED);
					if (entityToSpawn != null) {
					}
				}
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.POOF, (x + 2), (y + 2), (z - 2), 15, 0.5, 0.5, 0.5, 0.1);
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = ModIlxModEntities.PIKKURUINENRIIVIOPLAYERSIDE.get().spawn(_level, BlockPos.containing(x + 2, y + 2, z - 2), EntitySpawnReason.MOB_SUMMONED);
					if (entityToSpawn != null) {
					}
				}
			});
		}
	}
}
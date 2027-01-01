package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.ModIlxMod;

public class AncientRodRightClickedInAirProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		if (entity instanceof net.minecraft.world.entity.player.Player _p && !_p.getCooldowns().isOnCooldown(itemstack)) {
			if (entity instanceof Player _player)
				_player.getCooldowns().addCooldown(itemstack, 100);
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
				_level.sendParticles(ParticleTypes.ENCHANT, x, y, z, 15, 3, 3, 3, 0.1);
			ModIlxMod.queueServerWork(40, () -> {
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.POOF, (x + 2), (y + 2), (z + 2), 3, 0.5, 0.5, 0.5, 0.1);
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = EntityTypes.HUSK.spawn(_level, BlockPos.containing(x + 2, y + 2, z + 2), EntitySpawnReason.MOB_SUMMONED);
					if (entityToSpawn != null) {
					}
				}
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.POOF, (x - 2), (y + 2), (z + 2), 3, 0.5, 0.5, 0.5, 0.1);
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = EntityTypes.HUSK.spawn(_level, BlockPos.containing(x - 2, y + 2, z + 2), EntitySpawnReason.MOB_SUMMONED);
					if (entityToSpawn != null) {
					}
				}
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.POOF, (x - 2), (y + 2), (z - 2), 3, 0.5, 0.5, 0.5, 0.1);
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = EntityTypes.HUSK.spawn(_level, BlockPos.containing(x - 2, y + 2, z - 2), EntitySpawnReason.MOB_SUMMONED);
					if (entityToSpawn != null) {
					}
				}
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.POOF, (x + 2), (y + 2), (z - 2), 3, 0.5, 0.5, 0.5, 0.1);
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = EntityTypes.HUSK.spawn(_level, BlockPos.containing(x + 2, y + 2, z - 2), EntitySpawnReason.MOB_SUMMONED);
					if (entityToSpawn != null) {
					}
				}
			});
		}
	}
}
package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModEntities;
import net.mcreator.modilx.ModIlxMod;

public class AnanananananananananasprokkoooooturepistecomProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (world.getBiome(BlockPos.containing(x, y, z)).is(Identifier.parse("mod_ilx:fruitbiome"))) {
			if (entity instanceof ServerPlayer _player)
				_player.sendSystemMessage(Component.literal("s\uFFFDitk\uFFFD s\uFFFD just ananaksen!!??"), false);
			ModIlxMod.queueServerWork(60, () -> {
				if (entity instanceof ServerPlayer _player)
					_player.sendSystemMessage(Component.literal("t\uFFFDst\uFFFD saat kun s\uFFFDit ananaksen fruit biomessa "), false);
				for (int _i1 = 0; _i1 < 10; _i1++) {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.NAMNAMKUULA.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
							entityToSpawn.setYRot(world.getRandom().nextFloat() * 360F);
						}
					}
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.NAMNAMKUULA.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
							entityToSpawn.setYRot(world.getRandom().nextFloat() * 360F);
						}
					}
				}
				for (int _i1 = 0; _i1 < 10; _i1++) {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = EntityTypes.TNT_MINECART.spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
							entityToSpawn.setDeltaMovement(0, 1, 0);
						}
					}
				}
				ModIlxMod.queueServerWork(60, () -> {
					if (entity instanceof ServerPlayer _player)
						_player.sendSystemMessage(Component.literal(">:("), false);
				});
			});
		}
	}
}
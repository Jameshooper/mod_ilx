package net.mcreator.modilx.procedures;

import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.network.ModIlxModVariables;
import net.mcreator.modilx.init.ModIlxModGameRules;

public class SlapbattlesdimensionPlayerEntersDimensionProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (Math.random() < 0.02) {
			ModIlxModVariables.WorldVariables.get(world).joul = true;
			ModIlxModVariables.WorldVariables.get(world).markSyncDirty();
			if (entity instanceof ServerPlayer _player)
				_player.sendSystemMessage(Component.literal("on joulu"), false);
		}
		if (world instanceof ServerLevel _serverLevelGR1 && _serverLevelGR1.getGameRules().get(ModIlxModGameRules.SPAWN_SLAPISLAND.get())) {
			if (world instanceof ServerLevel _serverworld) {
				StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "side_island"));
				if (template != null) {
					template.placeInWorld(_serverworld, BlockPos.containing(x, y - 24, z), BlockPos.containing(x, y - 24, z), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
							_serverworld.getRandom(), 3);
				}
			}
			if (world instanceof ServerLevel _serverworld) {
				StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "side_island"));
				if (template != null) {
					template.placeInWorld(_serverworld, BlockPos.containing(x - 50, y - 24, z - 50), BlockPos.containing(x - 50, y - 24, z - 50), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
							_serverworld.getRandom(), 3);
				}
			}
			if (world instanceof ServerLevel _serverworld) {
				StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "main_island"));
				if (template != null) {
					template.placeInWorld(_serverworld, BlockPos.containing(x - 24, y - 24, z - 24), BlockPos.containing(x - 24, y - 24, z - 24), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
							_serverworld.getRandom(), 3);
				}
			}
			if (world instanceof ServerLevel _serverLevel)
				_serverLevel.getGameRules().set(ModIlxModGameRules.SPAWN_SLAPISLAND.get(), false, world.getServer());
		}
	}
}
package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.GameType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.Identifier;
import net.minecraft.core.BlockPos;

public class LentayrProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (!(entity instanceof Player _plr0 && _plr0.gameMode() == GameType.CREATIVE)) {
			if (entity instanceof Player _player) {
				_player.getAbilities().flying = (world.getBiome(BlockPos.containing(x, y, z)).is(Identifier.parse("mod_ilx:silmaaikaaaaa")));
				_player.onUpdateAbilities();
			}
		}
	}
}
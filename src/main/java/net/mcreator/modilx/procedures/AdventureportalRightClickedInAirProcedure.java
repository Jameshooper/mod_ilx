package net.mcreator.modilx.procedures;

import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.ModIlxMod;

public class AdventureportalRightClickedInAirProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		double X_POS = 0;
		double Z_POS = 0;
		if (entity instanceof Player _player) {
			ItemStack _stktoremove = itemstack;
			_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), false, 1, _player.inventoryMenu.getCraftSlots());
		}
		if (Math.random() < 0.5) {
			X_POS = x + Math.round(Math.random() * 5000) + 1000;
		} else {
			X_POS = x - (Math.round(Math.random() * 5000) + 1000);
		}
		if (Math.random() < 0.5) {
			Z_POS = z + Math.round(Math.random() * 5000) + 1000;
		} else {
			Z_POS = z - (Math.round(Math.random() * 5000) + 1000);
		}
		{
			Entity _ent = entity;
			double _tx = X_POS;
			double _ty = y;
			double _tz = Z_POS;
			_ent.teleportTo(_tx, _ty, _tz);
			if (_ent instanceof ServerPlayer _serverPlayer)
				_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
		}
		if (world instanceof Level _level) {
			if (!_level.isClientSide()) {
				_level.playSound(null, BlockPos.containing(X_POS, y, Z_POS), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.portal.travel")), SoundSource.NEUTRAL, 1, 1);
			} else {
				_level.playLocalSound(X_POS, y, Z_POS, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.portal.travel")), SoundSource.NEUTRAL, 1, 1, false);
			}
		}
		ModIlxMod.queueServerWork(20, () -> {
			entity.fallDistance = 10;
			{
				Entity _ent = entity;
				double _tx = (entity.getX());
				double _ty = (world.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (int) entity.getX(), (int) entity.getZ()));
				double _tz = (entity.getZ());
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
		});
	}
}
package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.modilx.init.ModIlxModItems;

public class StrukturebulledBulletHitsLivingEntityProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (world instanceof ServerLevel _level) {
			ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack(ModIlxModItems.STRUKTUREBULLED.get()));
			entityToSpawn.setPickUpDelay(30);
			_level.addFreshEntity(entityToSpawn);
		}
	}
}
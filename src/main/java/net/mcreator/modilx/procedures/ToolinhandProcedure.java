package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.component.DataComponents;

import net.mcreator.modilx.init.ModIlxModParticleTypes;

public class ToolinhandProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, ItemStack itemstack) {
		if ((itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getStringOr("direction", "")).equals("x")) {
			world.addParticle((SimpleParticleType) (ModIlxModParticleTypes.DIRCT.get()), (x + 2), y, z, 0, 0, 0);
		} else if ((itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getStringOr("direction", "")).equals("z")) {
			world.addParticle((SimpleParticleType) (ModIlxModParticleTypes.DIRCT.get()), x, y, (z + 2), 0, 0, 0);
		} else if ((itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getStringOr("direction", "")).equals("x_neg")) {
			world.addParticle((SimpleParticleType) (ModIlxModParticleTypes.DIRCT.get()), (x - 2), y, z, 0, 0, 0);
		} else {
			world.addParticle((SimpleParticleType) (ModIlxModParticleTypes.DIRCT.get()), x, y, (z - 2), 0, 0, 0);
		}
	}
}
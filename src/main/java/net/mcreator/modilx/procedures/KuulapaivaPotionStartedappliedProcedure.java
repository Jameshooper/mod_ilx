package net.mcreator.modilx.procedures;

import net.minecraft.world.World;
import net.minecraft.world.IWorld;

import net.mcreator.modilx.world.KuulapaivanewGameRule;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class KuulapaivaPotionStartedappliedProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure KuulapaivaPotionStartedapplied!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		if (world instanceof World) {
			((World) world).getGameRules().get(KuulapaivanewGameRule.gamerule).set((true), ((World) world).getServer());
		}
	}
}

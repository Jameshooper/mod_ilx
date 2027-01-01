package net.mcreator.modilx.potion;

import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

public class KillsMobEffect extends MobEffect {
	public KillsMobEffect() {
		super(MobEffectCategory.NEUTRAL, -65536);
	}
}
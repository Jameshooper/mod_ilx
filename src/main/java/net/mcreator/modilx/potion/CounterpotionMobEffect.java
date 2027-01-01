package net.mcreator.modilx.potion;

import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

public class CounterpotionMobEffect extends MobEffect {
	public CounterpotionMobEffect() {
		super(MobEffectCategory.NEUTRAL, -65536);
	}
}
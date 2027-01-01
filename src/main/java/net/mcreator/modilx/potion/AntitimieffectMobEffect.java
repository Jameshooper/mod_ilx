package net.mcreator.modilx.potion;

import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

public class AntitimieffectMobEffect extends MobEffect {
	public AntitimieffectMobEffect() {
		super(MobEffectCategory.BENEFICIAL, -65536);
	}
}
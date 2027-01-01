package net.mcreator.modilx.potion;

import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

public class DespawnMobEffect extends MobEffect {
	public DespawnMobEffect() {
		super(MobEffectCategory.HARMFUL, -1);
	}
}
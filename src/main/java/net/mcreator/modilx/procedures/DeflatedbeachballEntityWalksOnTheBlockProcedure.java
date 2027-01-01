package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.client.renderer.item.properties.numeric.Cooldown;

import net.mcreator.modilx.init.ModIlxModMobEffects;

public class DeflatedbeachballEntityWalksOnTheBlockProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		boolean Cooldown = false;
		if (entity instanceof Player) {
			if (!(entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(ModIlxModMobEffects.BEACHBALLMAD))) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.BEACHBALLMAD, 200, 1, false, false));
			}
		}
	}
}
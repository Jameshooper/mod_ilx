package net.mcreator.modilx.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.modilx.init.ModIlxModMobEffects;

public class AntitimiShieldRightClickedInAirProcedure {
	public static void execute(Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		if (entity instanceof net.minecraft.world.entity.player.Player _p && !_p.getCooldowns().isOnCooldown(itemstack)) {
			if (entity instanceof Player _player)
				_player.getCooldowns().addCooldown(itemstack, 100);
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.ANTITIMIEFFECT, 60, 1));
		}
	}
}
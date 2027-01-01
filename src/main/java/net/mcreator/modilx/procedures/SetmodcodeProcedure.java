package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.modilx.init.ModIlxModMenus;

public class SetmodcodeProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (((entity instanceof Player _entity0 && _entity0.containerMenu instanceof ModIlxModMenus.MenuAccessor _menu0) ? _menu0.getMenuState(0, "imput_mod_code", "") : "").equals("//speed 1")) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.SPEED, 999999, 4, false, false));
		} else if (((entity instanceof Player _entity2 && _entity2.containerMenu instanceof ModIlxModMenus.MenuAccessor _menu2) ? _menu2.getMenuState(0, "imput_mod_code", "") : "").equals("//speed 2")) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.SPEED, 999999, 10, false, false));
		} else if (((entity instanceof Player _entity4 && _entity4.containerMenu instanceof ModIlxModMenus.MenuAccessor _menu4) ? _menu4.getMenuState(0, "imput_mod_code", "") : "").equals("//speed 3")) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.SPEED, 999999, 22, false, false));
		} else if (((entity instanceof Player _entity6 && _entity6.containerMenu instanceof ModIlxModMenus.MenuAccessor _menu6) ? _menu6.getMenuState(0, "imput_mod_code", "") : "").equals("//set {idk} as; \"mod\" shutdown")) {
			{
				Entity _ent = entity;
				if (!_ent.level().isClientSide() && _ent.level().getServer() != null) {
					_ent.level().getServer().getCommands().performPrefixedCommand(
							new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, LevelBasedPermissionSet.OWNER, _ent.level().getServer(), _ent),
							"kick @e");
				}
			}
		} else {
			if (entity instanceof Player _player)
				_player.closeContainer();
			if (entity instanceof ServerPlayer _player)
				_player.sendSystemMessage(Component.literal("We do not understand what you've just entered, please retry."), false);
		}
	}
}
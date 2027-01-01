package net.mcreator.modilx.procedures;

import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.core.component.DataComponents;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.modilx.ModIlxMod;

public class WorldEditAxeYesRightClickedOnBlockSetProcedure {
	public static void execute(Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		double Y_pos_v = 0;
		double X_pos_v = 0;
		double Z_pos_v = 0;
		String block_main_name_off_hand = "";
		X_pos_v = itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("X_pos_set", 0);
		Y_pos_v = itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Y_pos_set", 0);
		Z_pos_v = itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("Z_pos_set", 0);
		if ((Y_pos_v != 0) == ((X_pos_v != 0) == (Z_pos_v != 0))) {
			if (!((entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() == ItemStack.EMPTY.getItem())) {
				block_main_name_off_hand = (entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getDisplayName().getString();
				block_main_name_off_hand = block_main_name_off_hand.toLowerCase().replace(" ", "_");
				{
					Entity _ent = entity;
					if (!_ent.level().isClientSide() && _ent.level().getServer() != null) {
						_ent.level().getServer().getCommands().performPrefixedCommand(
								new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, LevelBasedPermissionSet.OWNER, _ent.level().getServer(),
										_ent),
								("fill " + new java.text.DecimalFormat("##.##").format(X_pos_v) + " " + new java.text.DecimalFormat("##.##").format(Y_pos_v) + " " + new java.text.DecimalFormat("##.##").format(Z_pos_v) + " ~ ~ ~ minecraft:"
										+ block_main_name_off_hand));
					}
				}
				if (entity instanceof ServerPlayer _player)
					_player.sendSystemMessage(Component.literal(("command executed: /" + "fill " + new java.text.DecimalFormat("##.##").format(X_pos_v) + " " + new java.text.DecimalFormat("##.##").format(Y_pos_v) + " "
							+ new java.text.DecimalFormat("##.##").format(Z_pos_v) + " ~ ~ ~ minecraft:" + block_main_name_off_hand)), false);
			} else {
				{
					Entity _ent = entity;
					if (!_ent.level().isClientSide() && _ent.level().getServer() != null) {
						_ent.level().getServer().getCommands().performPrefixedCommand(
								new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, LevelBasedPermissionSet.OWNER, _ent.level().getServer(),
										_ent),
								("fill " + new java.text.DecimalFormat("##.##").format(X_pos_v) + " " + new java.text.DecimalFormat("##.##").format(Y_pos_v) + " " + new java.text.DecimalFormat("##.##").format(Z_pos_v) + " ~ ~ ~ minecraft:air"));
					}
				}
				ModIlxMod.LOGGER.info("setting air...");
				if (entity instanceof ServerPlayer _player)
					_player.sendSystemMessage(Component.literal(("command executed: /" + "fill " + new java.text.DecimalFormat("##.##").format(X_pos_v) + " " + new java.text.DecimalFormat("##.##").format(Y_pos_v) + " "
							+ new java.text.DecimalFormat("##.##").format(Z_pos_v) + " ~ ~ ~ minecraft:air")), false);
			}
		} else {
			if (entity instanceof ServerPlayer _player)
				_player.sendSystemMessage(Component.literal("cannot fill with incorrect position"), false);
		}
	}
}
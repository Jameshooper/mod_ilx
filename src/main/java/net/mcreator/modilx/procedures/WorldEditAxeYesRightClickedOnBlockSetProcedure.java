package net.mcreator.modilx.procedures;

import net.minecraft.util.text.StringTextComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class WorldEditAxeYesRightClickedOnBlockSetProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure WorldEditAxeYesRightClickedOnBlockSet!");
			return;
		}
		if (dependencies.get("itemstack") == null) {
			if (!dependencies.containsKey("itemstack"))
				ModIlxMod.LOGGER.warn("Failed to load dependency itemstack for procedure WorldEditAxeYesRightClickedOnBlockSet!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		ItemStack itemstack = (ItemStack) dependencies.get("itemstack");
		double Y_pos_v = 0;
		double X_pos_v = 0;
		double Z_pos_v = 0;
		String block_main_name_off_hand = "";
		X_pos_v = (itemstack.getOrCreateTag().getDouble("X_pos_set"));
		Y_pos_v = (itemstack.getOrCreateTag().getDouble("Y_pos_set"));
		Z_pos_v = (itemstack.getOrCreateTag().getDouble("Z_pos_set"));
		if ((Y_pos_v != 0) == ((X_pos_v != 0) == (Z_pos_v != 0))) {
			if (!(((entity instanceof LivingEntity) ? ((LivingEntity) entity).getHeldItemOffhand() : ItemStack.EMPTY).getItem() == (ItemStack.EMPTY)
					.getItem())) {
				block_main_name_off_hand = (((entity instanceof LivingEntity) ? ((LivingEntity) entity).getHeldItemOffhand() : ItemStack.EMPTY)
						.getDisplayName().getString());
				block_main_name_off_hand = block_main_name_off_hand.toLowerCase().replace(" ", "_");
				{
					Entity _ent = entity;
					if (!_ent.world.isRemote && _ent.world.getServer() != null) {
						_ent.world.getServer().getCommandManager().handleCommand(
								_ent.getCommandSource().withFeedbackDisabled().withPermissionLevel(4),
								("fill " + new java.text.DecimalFormat("##.##").format(X_pos_v) + " "
										+ new java.text.DecimalFormat("##.##").format(Y_pos_v) + " "
										+ new java.text.DecimalFormat("##.##").format(Z_pos_v) + " ~ ~ ~ minecraft:" + block_main_name_off_hand));
					}
				}
				if (entity instanceof PlayerEntity && !entity.world.isRemote()) {
					((PlayerEntity) entity).sendStatusMessage(
							new StringTextComponent(("command executed: /" + "fill " + new java.text.DecimalFormat("##.##").format(X_pos_v) + " "
									+ new java.text.DecimalFormat("##.##").format(Y_pos_v) + " "
									+ new java.text.DecimalFormat("##.##").format(Z_pos_v) + " ~ ~ ~ minecraft:" + block_main_name_off_hand)),
							(false));
				}
			} else {
				{
					Entity _ent = entity;
					if (!_ent.world.isRemote && _ent.world.getServer() != null) {
						_ent.world.getServer().getCommandManager().handleCommand(
								_ent.getCommandSource().withFeedbackDisabled().withPermissionLevel(4),
								("fill " + new java.text.DecimalFormat("##.##").format(X_pos_v) + " "
										+ new java.text.DecimalFormat("##.##").format(Y_pos_v) + " "
										+ new java.text.DecimalFormat("##.##").format(Z_pos_v) + " ~ ~ ~ minecraft:air"));
					}
				}
				System.out.println("setting air...");
				if (entity instanceof PlayerEntity && !entity.world.isRemote()) {
					((PlayerEntity) entity).sendStatusMessage(new StringTextComponent(("command executed: /" + "fill "
							+ new java.text.DecimalFormat("##.##").format(X_pos_v) + " " + new java.text.DecimalFormat("##.##").format(Y_pos_v) + " "
							+ new java.text.DecimalFormat("##.##").format(Z_pos_v) + " ~ ~ ~ minecraft:air")), (false));
				}
			}
		} else {
			if (entity instanceof PlayerEntity && !entity.world.isRemote()) {
				((PlayerEntity) entity).sendStatusMessage(new StringTextComponent("cannot fill with incorrect position"), (false));
			}
		}
	}
}

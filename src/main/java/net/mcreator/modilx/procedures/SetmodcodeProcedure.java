package net.mcreator.modilx.procedures;

import net.minecraft.util.text.StringTextComponent;
import net.minecraft.potion.Effects;
import net.minecraft.potion.EffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;
import net.minecraft.client.gui.widget.TextFieldWidget;

import net.mcreator.modilx.ModIlxMod;

import java.util.Map;
import java.util.HashMap;

public class SetmodcodeProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure Setmodcode!");
			return;
		}
		if (dependencies.get("guistate") == null) {
			if (!dependencies.containsKey("guistate"))
				ModIlxMod.LOGGER.warn("Failed to load dependency guistate for procedure Setmodcode!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		HashMap guistate = (HashMap) dependencies.get("guistate");
		if ((new Object() {
			public String getText() {
				TextFieldWidget _tf = (TextFieldWidget) guistate.get("text:imput_mod_code");
				if (_tf != null) {
					return _tf.getText();
				}
				return "";
			}
		}.getText()).equals("//speed 1")) {
			if (entity instanceof LivingEntity)
				((LivingEntity) entity).addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999, (int) 4, (false), (false)));
		} else if ((new Object() {
			public String getText() {
				TextFieldWidget _tf = (TextFieldWidget) guistate.get("text:imput_mod_code");
				if (_tf != null) {
					return _tf.getText();
				}
				return "";
			}
		}.getText()).equals("//speed 2")) {
			if (entity instanceof LivingEntity)
				((LivingEntity) entity).addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999, (int) 10, (false), (false)));
		} else if ((new Object() {
			public String getText() {
				TextFieldWidget _tf = (TextFieldWidget) guistate.get("text:imput_mod_code");
				if (_tf != null) {
					return _tf.getText();
				}
				return "";
			}
		}.getText()).equals("//speed 3")) {
			if (entity instanceof LivingEntity)
				((LivingEntity) entity).addPotionEffect(new EffectInstance(Effects.SPEED, (int) 999999, (int) 22, (false), (false)));
		} else if ((new Object() {
			public String getText() {
				TextFieldWidget _tf = (TextFieldWidget) guistate.get("text:imput_mod_code");
				if (_tf != null) {
					return _tf.getText();
				}
				return "";
			}
		}.getText()).equals("//set {idk} as; \"mod\" shutdown")) {
			{
				Entity _ent = entity;
				if (!_ent.world.isRemote && _ent.world.getServer() != null) {
					_ent.world.getServer().getCommandManager().handleCommand(_ent.getCommandSource().withFeedbackDisabled().withPermissionLevel(4),
							"kick @e");
				}
			}
		} else {
			if (entity instanceof PlayerEntity)
				((PlayerEntity) entity).closeScreen();
			if (entity instanceof PlayerEntity && !entity.world.isRemote()) {
				((PlayerEntity) entity).sendStatusMessage(new StringTextComponent("We do not understand what you've just entered, please retry."),
						(false));
			}
		}
	}
}

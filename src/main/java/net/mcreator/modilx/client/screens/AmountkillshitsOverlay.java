package net.mcreator.modilx.client.screens;

import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.Minecraft;

import net.mcreator.modilx.procedures.SlappaydisplayayrProcedure;

@EventBusSubscriber(Dist.CLIENT)
public class AmountkillshitsOverlay {
	private static final Identifier IMAGE_0 = Identifier.parse("mod_ilx:textures/screens/gemdisplay.png");

	@SubscribeEvent(priority = EventPriority.NORMAL)
	public static void eventHandler(RenderGuiEvent.Pre event) {
		int w = event.getGuiGraphics().guiWidth();
		int h = event.getGuiGraphics().guiHeight();
		Level world = null;
		double x = 0;
		double y = 0;
		double z = 0;
		Player entity = Minecraft.getInstance().player;
		if (entity != null) {
			world = entity.level();
			x = entity.getX();
			y = entity.getY();
			z = entity.getZ();
		}
		if (SlappaydisplayayrProcedure.execute(world, x, y, z)) {
			event.getGuiGraphics().blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, w / 2 + 84, h / 2 + 62, 0, 0, 200, 32, 200, 32);

			event.getGuiGraphics().text(Minecraft.getInstance().font, Component.translatable("gui.mod_ilx.amountkillshits.label_varintegergem_maara"), w / 2 + 149, h / 2 + 75, -16777216, false);
			event.getGuiGraphics().text(Minecraft.getInstance().font, Component.translatable("gui.mod_ilx.amountkillshits.label_gems"), w / 2 + 124, h / 2 + 74, -16777216, false);
			event.getGuiGraphics().text(Minecraft.getInstance().font, Component.translatable("gui.mod_ilx.amountkillshits.label_varintegerhits"), w / 2 + -193, h / 2 + -115, -1, false);
			event.getGuiGraphics().text(Minecraft.getInstance().font, Component.translatable("gui.mod_ilx.amountkillshits.label_varintegerkills"), w / 2 + -70, h / 2 + -115, -1, false);
			event.getGuiGraphics().text(Minecraft.getInstance().font, Component.translatable("gui.mod_ilx.amountkillshits.label_kills"), w / 2 + -99, h / 2 + -115, -1, false);
			event.getGuiGraphics().text(Minecraft.getInstance().font, Component.translatable("gui.mod_ilx.amountkillshits.label_hits"), w / 2 + -213, h / 2 + -115, -1, false);
			event.getGuiGraphics().text(Minecraft.getInstance().font, Component.translatable("gui.mod_ilx.amountkillshits.label_enbtnumberhits"), w / 2 + -193, h / 2 + -105, -1, false);
			event.getGuiGraphics().text(Minecraft.getInstance().font, Component.translatable("gui.mod_ilx.amountkillshits.label_enbtnumberallkills"), w / 2 + -70, h / 2 + -105, -1, false);
			event.getGuiGraphics().text(Minecraft.getInstance().font, Component.translatable("gui.mod_ilx.amountkillshits.label_deaths"), w / 2 + 54, h / 2 + -115, -1, false);
			event.getGuiGraphics().text(Minecraft.getInstance().font, Component.translatable("gui.mod_ilx.amountkillshits.label_varintegerdeaths"), w / 2 + 91, h / 2 + -115, -1, false);
			event.getGuiGraphics().text(Minecraft.getInstance().font, Component.translatable("gui.mod_ilx.amountkillshits.label_varintegergem_maara1"), w / 2 + 96, h / 2 + 102, -1, false);
		}
	}
}
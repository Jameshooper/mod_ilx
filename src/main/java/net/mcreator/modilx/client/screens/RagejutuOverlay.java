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

import net.mcreator.modilx.procedures.RageshowProcedure;

@EventBusSubscriber(Dist.CLIENT)
public class RagejutuOverlay {
	private static final Identifier IMAGE_0 = Identifier.parse("mod_ilx:textures/screens/assdd.png");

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
		if (RageshowProcedure.execute(world, x, y, z, entity)) {
			event.getGuiGraphics().blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, w / 2 + -124, h / 2 + 71, 0, 0, 250, 16, 250, 16);

			event.getGuiGraphics().text(Minecraft.getInstance().font, Component.translatable("gui.mod_ilx.ragejutu.label_rage"), w / 2 + -82, h / 2 + 73, -16777216, false);
			event.getGuiGraphics().text(Minecraft.getInstance().font, Component.translatable("gui.mod_ilx.ragejutu.label_varintegerragelvll"), w / 2 + -55, h / 2 + 74, -16777216, false);
		}
	}
}
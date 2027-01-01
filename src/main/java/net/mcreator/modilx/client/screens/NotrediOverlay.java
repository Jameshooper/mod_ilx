package net.mcreator.modilx.client.screens;

import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.Minecraft;

import net.mcreator.modilx.procedures.SlappayrandProcedure;

@EventBusSubscriber(Dist.CLIENT)
public class NotrediOverlay {
	private static final Identifier IMAGE_0 = Identifier.parse("mod_ilx:textures/screens/nononono.png");
	private static final Identifier IMAGE_1 = Identifier.parse("mod_ilx:textures/screens/yeeeeeeeeeeeeeeeeeeeeee.png");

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
		if (SlappayrandProcedure.execute(entity)) {
			event.getGuiGraphics().blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, w / 2 + 150, h / 2 + -37, 0, 0, 64, 32, 64, 32);

			event.getGuiGraphics().blit(RenderPipelines.GUI_TEXTURED, IMAGE_1, w / 2 + 150, h / 2 + -37, 0, 0, 64, 32, 64, 32);

		}
	}
}

package net.mcreator.modilx.gui.overlay;

import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.World;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.client.Minecraft;

import net.mcreator.modilx.procedures.On50killsseffectProcedure;
import net.mcreator.modilx.ModIlxModElements;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.platform.GlStateManager;

import com.google.common.collect.ImmutableMap;

@ModIlxModElements.ModElement.Tag
public class Kills50screennewOverlay extends ModIlxModElements.ModElement {
	public Kills50screennewOverlay(ModIlxModElements instance) {
		super(instance, 1931);
	}

	@Override
	public void initElements() {
		MinecraftForge.EVENT_BUS.register(this);
	}

	@OnlyIn(Dist.CLIENT)
	@SubscribeEvent(priority = EventPriority.NORMAL)
	public void eventHandler(RenderGameOverlayEvent event) {
		if (!event.isCancelable() && event.getType() == RenderGameOverlayEvent.ElementType.HELMET) {
			int posX = (event.getWindow().getScaledWidth()) / 2;
			int posY = (event.getWindow().getScaledHeight()) / 2;
			PlayerEntity entity = Minecraft.getInstance().player;
			World world = entity.world;
			double x = entity.getPosX();
			double y = entity.getPosY();
			double z = entity.getPosZ();
			RenderSystem.disableDepthTest();
			RenderSystem.depthMask(false);
			RenderSystem.enableBlend();
			RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA,
					GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
			RenderSystem.color4f(1.0F, 1.0F, 1.0F, 0.5F);
			RenderSystem.disableAlphaTest();
			if (On50killsseffectProcedure.executeProcedure(ImmutableMap.of("world", world))) {
				Minecraft.getInstance().getTextureManager().bindTexture(new ResourceLocation("mod_ilx:textures/s50killsscreen.png"));
				Minecraft.getInstance().ingameGUI.blit(event.getMatrixStack(), posX + -322, posY + -153, 0, 0, 320, 320, 320, 320);
				Minecraft.getInstance().getTextureManager().bindTexture(new ResourceLocation("mod_ilx:textures/s50killsscreen.png"));
				Minecraft.getInstance().ingameGUI.blit(event.getMatrixStack(), posX + -2, posY + -153, 0, 0, 320, 320, 320, 320);
			}
			RenderSystem.disableBlend();
			RenderSystem.depthMask(true);
			RenderSystem.enableDepthTest();
			RenderSystem.enableAlphaTest();
			RenderSystem.color4f(1.0F, 1.0F, 1.0F, 1.0F);
		}
	}
}


package net.mcreator.modilx.gui.overlay;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.World;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.client.Minecraft;

import net.mcreator.modilx.procedures.SlappaydisplayayrProcedure;
import net.mcreator.modilx.ModIlxModVariables;

import java.util.stream.Stream;
import java.util.Map;
import java.util.HashMap;
import java.util.AbstractMap;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.platform.GlStateManager;

@Mod.EventBusSubscriber
public class AmountkillshitsOverlay {
	@OnlyIn(Dist.CLIENT)
	@SubscribeEvent(priority = EventPriority.NORMAL)
	public static void eventHandler(RenderGameOverlayEvent.Post event) {
		if (event.getType() == RenderGameOverlayEvent.ElementType.HELMET) {
			int w = event.getWindow().getScaledWidth();
			int h = event.getWindow().getScaledHeight();
			int posX = w / 2;
			int posY = h / 2;
			World _world = null;
			double _x = 0;
			double _y = 0;
			double _z = 0;
			PlayerEntity entity = Minecraft.getInstance().player;
			if (entity != null) {
				_world = entity.world;
				_x = entity.getPosX();
				_y = entity.getPosY();
				_z = entity.getPosZ();
			}
			World world = _world;
			double x = _x;
			double y = _y;
			double z = _z;
			RenderSystem.disableDepthTest();
			RenderSystem.depthMask(false);
			RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA,
					GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
			RenderSystem.color4f(1.0F, 1.0F, 1.0F, 1.0F);
			RenderSystem.disableAlphaTest();
			if (SlappaydisplayayrProcedure.executeProcedure(Stream
					.of(new AbstractMap.SimpleEntry<>("world", world), new AbstractMap.SimpleEntry<>("x", x), new AbstractMap.SimpleEntry<>("y", y),
							new AbstractMap.SimpleEntry<>("z", z))
					.collect(HashMap::new, (_m, _e) -> _m.put(_e.getKey(), _e.getValue()), Map::putAll))) {
				Minecraft.getInstance().fontRenderer.drawString(event.getMatrixStack(),
						"" + (int) ((entity.getCapability(ModIlxModVariables.PLAYER_VARIABLES_CAPABILITY, null)
								.orElse(new ModIlxModVariables.PlayerVariables())).gem_maara) + "",
						posX + 149, posY + 75, -16777216);
				Minecraft.getInstance().fontRenderer.drawString(event.getMatrixStack(), "gems:", posX + 124, posY + 74, -16777216);
				Minecraft.getInstance().fontRenderer.drawString(event.getMatrixStack(),
						"" + (int) ((entity.getCapability(ModIlxModVariables.PLAYER_VARIABLES_CAPABILITY, null)
								.orElse(new ModIlxModVariables.PlayerVariables())).hits) + "",
						posX + -193, posY + -115, -1);
				Minecraft.getInstance().fontRenderer.drawString(event.getMatrixStack(),
						"" + (int) ((entity.getCapability(ModIlxModVariables.PLAYER_VARIABLES_CAPABILITY, null)
								.orElse(new ModIlxModVariables.PlayerVariables())).kills) + "",
						posX + -70, posY + -115, -1);
				Minecraft.getInstance().fontRenderer.drawString(event.getMatrixStack(), "kills:", posX + -99, posY + -115, -1);
				Minecraft.getInstance().fontRenderer.drawString(event.getMatrixStack(), "hits", posX + -213, posY + -115, -1);
				Minecraft.getInstance().fontRenderer.drawString(event.getMatrixStack(), "" + (entity.getPersistentData().getDouble("hits")) + "",
						posX + -193, posY + -105, -1);
				Minecraft.getInstance().fontRenderer.drawString(event.getMatrixStack(), "" + (entity.getPersistentData().getDouble("allkills")) + "",
						posX + -70, posY + -105, -1);
				Minecraft.getInstance().fontRenderer.drawString(event.getMatrixStack(), "deaths:", posX + 54, posY + -115, -1);
				Minecraft.getInstance().fontRenderer.drawString(event.getMatrixStack(),
						"" + (int) ((entity.getCapability(ModIlxModVariables.PLAYER_VARIABLES_CAPABILITY, null)
								.orElse(new ModIlxModVariables.PlayerVariables())).deaths) + "",
						posX + 91, posY + -115, -1);
				Minecraft.getInstance().getTextureManager().bindTexture(new ResourceLocation("mod_ilx:textures/gemdisplay.png"));
				Minecraft.getInstance().ingameGUI.blit(event.getMatrixStack(), posX + 84, posY + 62, 0, 0, 200, 32, 200, 32);

				Minecraft.getInstance().fontRenderer.drawString(event.getMatrixStack(),
						"" + (int) ((entity.getCapability(ModIlxModVariables.PLAYER_VARIABLES_CAPABILITY, null)
								.orElse(new ModIlxModVariables.PlayerVariables())).gem_maara) + "",
						posX + 96, posY + 102, -1);
			}
			RenderSystem.depthMask(true);
			RenderSystem.enableDepthTest();
			RenderSystem.enableAlphaTest();
			RenderSystem.color4f(1.0F, 1.0F, 1.0F, 1.0F);
		}
	}
}

package net.mcreator.modilx.client.gui;

import net.neoforged.neoforge.client.network.ClientPacketDistributor;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import net.mcreator.modilx.world.inventory.Rewardqui2Menu;
import net.mcreator.modilx.network.Rewardqui2ButtonMessage;
import net.mcreator.modilx.init.ModIlxModScreens;

import com.mojang.blaze3d.platform.InputConstants;

public class Rewardqui2Screen extends AbstractContainerScreen<Rewardqui2Menu> implements ModIlxModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_gydiis;
	private Button button_effect_remix;
	private static final Identifier BACKGROUND = Identifier.parse("mod_ilx:textures/screens/rewardqui_2.png");

	public Rewardqui2Screen(Rewardqui2Menu container, Inventory inventory, Component title) {
		super(container, inventory, title, 264, 170);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractBackground(guiGraphics, mouseX, mouseY, partialTicks);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
	}

	@Override
	public boolean keyPressed(KeyEvent event) {
		int key = InputConstants.getKey(event).getValue();
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		return super.keyPressed(event);
	}

	@Override
	protected void extractLabels(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY) {
	}

	@Override
	public void init() {
		super.init();
		button_gydiis = Button.builder(Component.translatable("gui.mod_ilx.rewardqui_2.button_gydiis"), e -> {
			int x = Rewardqui2Screen.this.x;
			int y = Rewardqui2Screen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new Rewardqui2ButtonMessage(0, x, y, z));
				Rewardqui2ButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 13, this.topPos + 9, 55, 20).build();
		this.addRenderableWidget(button_gydiis);
		button_effect_remix = Button.builder(Component.translatable("gui.mod_ilx.rewardqui_2.button_effect_remix"), e -> {
			int x = Rewardqui2Screen.this.x;
			int y = Rewardqui2Screen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new Rewardqui2ButtonMessage(1, x, y, z));
				Rewardqui2ButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 12, this.topPos + 32, 85, 20).build();
		this.addRenderableWidget(button_effect_remix);
	}
}
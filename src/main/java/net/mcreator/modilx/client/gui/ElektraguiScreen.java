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

import net.mcreator.modilx.world.inventory.ElektraguiMenu;
import net.mcreator.modilx.network.ElektraguiButtonMessage;
import net.mcreator.modilx.init.ModIlxModScreens;

import com.mojang.blaze3d.platform.InputConstants;

public class ElektraguiScreen extends AbstractContainerScreen<ElektraguiMenu> implements ModIlxModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_100000;
	private Button button_500;
	private Button button_10000;
	private static final Identifier BACKGROUND = Identifier.parse("mod_ilx:textures/screens/elektragui.png");
	private static final Identifier IMAGE_0 = Identifier.parse("mod_ilx:textures/screens/aaaaaaaaaaaaaaaq.png");
	private static final Identifier IMAGE_1 = Identifier.parse("mod_ilx:textures/screens/aafffaaaaaaaaaaaa.png");
	private static final Identifier IMAGE_2 = Identifier.parse("mod_ilx:textures/screens/aaaaaaaaaaaaaaaaaaaaaaaaaal.png");

	public ElektraguiScreen(ElektraguiMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 176, 166);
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
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + 29, this.topPos + 12, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_1, this.leftPos + 30, this.topPos + 35, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_2, this.leftPos + 29, this.topPos + 57, 0, 0, 16, 16, 16, 16);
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
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.elektragui.label_fluidlevel"), 109, 5, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_100000 = Button.builder(Component.translatable("gui.mod_ilx.elektragui.button_100000"), e -> {
			int x = ElektraguiScreen.this.x;
			int y = ElektraguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ElektraguiButtonMessage(0, x, y, z));
				ElektraguiButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 48, this.topPos + 9, 55, 20).build();
		this.addRenderableWidget(button_100000);
		button_500 = Button.builder(Component.translatable("gui.mod_ilx.elektragui.button_500"), e -> {
			int x = ElektraguiScreen.this.x;
			int y = ElektraguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ElektraguiButtonMessage(1, x, y, z));
				ElektraguiButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 49, this.topPos + 33, 45, 20).build();
		this.addRenderableWidget(button_500);
		button_10000 = Button.builder(Component.translatable("gui.mod_ilx.elektragui.button_10000"), e -> {
			int x = ElektraguiScreen.this.x;
			int y = ElektraguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ElektraguiButtonMessage(2, x, y, z));
				ElektraguiButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}).bounds(this.leftPos + 48, this.topPos + 57, 50, 20).build();
		this.addRenderableWidget(button_10000);
	}
}
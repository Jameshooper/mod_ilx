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

import net.mcreator.modilx.world.inventory.KauppaMenu;
import net.mcreator.modilx.network.KauppaButtonMessage;
import net.mcreator.modilx.init.ModIlxModScreens;

import com.mojang.blaze3d.platform.InputConstants;

public class KauppaScreen extends AbstractContainerScreen<KauppaMenu> implements ModIlxModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_50;
	private Button button_5k;
	private Button button_10k;
	private Button button_5;
	private Button button_1k;
	private static final Identifier BACKGROUND = Identifier.parse("mod_ilx:textures/screens/kauppa.png");
	private static final Identifier IMAGE_0 = Identifier.parse("mod_ilx:textures/screens/fgthhth.png");
	private static final Identifier IMAGE_1 = Identifier.parse("mod_ilx:textures/screens/hgf.png");
	private static final Identifier IMAGE_2 = Identifier.parse("mod_ilx:textures/screens/fdgfdghy.png");

	public KauppaScreen(KauppaMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 341, 210);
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
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + 123, this.topPos + 28, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_1, this.leftPos + 212, this.topPos + 25, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_2, this.leftPos + 223, this.topPos + 50, 0, 0, 16, 16, 16, 16);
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
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.kauppa.label_uranus"), 125, 54, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.kauppa.label_solar"), 123, 75, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.kauppa.label_tomato"), 122, 82, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_50 = Button.builder(Component.translatable("gui.mod_ilx.kauppa.button_50"), e -> {
			int x = KauppaScreen.this.x;
			int y = KauppaScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new KauppaButtonMessage(0, x, y, z));
				KauppaButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 63, this.topPos + 27, 40, 20).build();
		this.addRenderableWidget(button_50);
		button_5k = Button.builder(Component.translatable("gui.mod_ilx.kauppa.button_5k"), e -> {
			int x = KauppaScreen.this.x;
			int y = KauppaScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new KauppaButtonMessage(1, x, y, z));
				KauppaButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 58, this.topPos + 51, 45, 20).build();
		this.addRenderableWidget(button_5k);
		button_10k = Button.builder(Component.translatable("gui.mod_ilx.kauppa.button_10k"), e -> {
			int x = KauppaScreen.this.x;
			int y = KauppaScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new KauppaButtonMessage(2, x, y, z));
				KauppaButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}).bounds(this.leftPos + 58, this.topPos + 77, 45, 20).build();
		this.addRenderableWidget(button_10k);
		button_5 = Button.builder(Component.translatable("gui.mod_ilx.kauppa.button_5"), e -> {
			int x = KauppaScreen.this.x;
			int y = KauppaScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new KauppaButtonMessage(3, x, y, z));
				KauppaButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		}).bounds(this.leftPos + 155, this.topPos + 24, 35, 20).build();
		this.addRenderableWidget(button_5);
		button_1k = Button.builder(Component.translatable("gui.mod_ilx.kauppa.button_1k"), e -> {
			int x = KauppaScreen.this.x;
			int y = KauppaScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new KauppaButtonMessage(4, x, y, z));
				KauppaButtonMessage.handleButtonAction(entity, 4, x, y, z);
			}
		}).bounds(this.leftPos + 155, this.topPos + 48, 45, 20).build();
		this.addRenderableWidget(button_1k);
	}
}
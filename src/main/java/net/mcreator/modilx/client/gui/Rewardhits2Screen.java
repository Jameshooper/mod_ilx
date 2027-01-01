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

import net.mcreator.modilx.world.inventory.Rewardhits2Menu;
import net.mcreator.modilx.network.Rewardhits2ButtonMessage;
import net.mcreator.modilx.init.ModIlxModScreens;

import com.mojang.blaze3d.platform.InputConstants;

public class Rewardhits2Screen extends AbstractContainerScreen<Rewardhits2Menu> implements ModIlxModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_ultra;
	private Button button_gods_sword;
	private Button button_antimagnet;
	private Button button_confusion;
	private Button button_paine;
	private Button button_rage;
	private static final Identifier BACKGROUND = Identifier.parse("mod_ilx:textures/screens/rewardhits_2.png");

	public Rewardhits2Screen(Rewardhits2Menu container, Inventory inventory, Component title) {
		super(container, inventory, title, 286, 204);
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
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.rewardhits_2.label_8000"), 258, 34, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.rewardhits_2.label_10000"), 254, 58, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.rewardhits_2.label_7000"), 259, 13, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.rewardhits_2.label_6500"), 154, 82, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.rewardhits_2.label_4500"), 60, 10, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.rewardhits_2.label_5000"), 60, 36, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_ultra = Button.builder(Component.translatable("gui.mod_ilx.rewardhits_2.button_ultra"), e -> {
			int x = Rewardhits2Screen.this.x;
			int y = Rewardhits2Screen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new Rewardhits2ButtonMessage(0, x, y, z));
				Rewardhits2ButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 190, this.topPos + 28, 65, 20).build();
		this.addRenderableWidget(button_ultra);
		button_gods_sword = Button.builder(Component.translatable("gui.mod_ilx.rewardhits_2.button_gods_sword"), e -> {
			int x = Rewardhits2Screen.this.x;
			int y = Rewardhits2Screen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new Rewardhits2ButtonMessage(1, x, y, z));
				Rewardhits2ButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 179, this.topPos + 51, 75, 20).build();
		this.addRenderableWidget(button_gods_sword);
		button_antimagnet = Button.builder(Component.translatable("gui.mod_ilx.rewardhits_2.button_antimagnet"), e -> {
			int x = Rewardhits2Screen.this.x;
			int y = Rewardhits2Screen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new Rewardhits2ButtonMessage(2, x, y, z));
				Rewardhits2ButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}).bounds(this.leftPos + 181, this.topPos + 7, 75, 20).build();
		this.addRenderableWidget(button_antimagnet);
		button_confusion = Button.builder(Component.translatable("gui.mod_ilx.rewardhits_2.button_confusion"), e -> {
			int x = Rewardhits2Screen.this.x;
			int y = Rewardhits2Screen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new Rewardhits2ButtonMessage(3, x, y, z));
				Rewardhits2ButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		}).bounds(this.leftPos + 82, this.topPos + 77, 70, 20).build();
		this.addRenderableWidget(button_confusion);
		button_paine = Button.builder(Component.translatable("gui.mod_ilx.rewardhits_2.button_paine"), e -> {
			int x = Rewardhits2Screen.this.x;
			int y = Rewardhits2Screen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new Rewardhits2ButtonMessage(4, x, y, z));
				Rewardhits2ButtonMessage.handleButtonAction(entity, 4, x, y, z);
			}
		}).bounds(this.leftPos + 4, this.topPos + 6, 50, 20).build();
		this.addRenderableWidget(button_paine);
		button_rage = Button.builder(Component.translatable("gui.mod_ilx.rewardhits_2.button_rage"), e -> {
			int x = Rewardhits2Screen.this.x;
			int y = Rewardhits2Screen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new Rewardhits2ButtonMessage(5, x, y, z));
				Rewardhits2ButtonMessage.handleButtonAction(entity, 5, x, y, z);
			}
		}).bounds(this.leftPos + 7, this.topPos + 30, 45, 20).build();
		this.addRenderableWidget(button_rage);
	}
}
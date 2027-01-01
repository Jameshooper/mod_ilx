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

import net.mcreator.modilx.world.inventory.RewardhitsMenu;
import net.mcreator.modilx.network.RewardhitsButtonMessage;
import net.mcreator.modilx.init.ModIlxModScreens;

import com.mojang.blaze3d.platform.InputConstants;

public class RewardhitsScreen extends AbstractContainerScreen<RewardhitsMenu> implements ModIlxModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_flash;
	private Button button_dice;
	private Button button_stun;
	private Button button_magnet;
	private Button button_rng;
	private Button button_swapper;
	private Button button_empty;
	private Button button_slow;
	private Button button_stop;
	private Button button_up_or_down;
	private static final Identifier BACKGROUND = Identifier.parse("mod_ilx:textures/screens/rewardhits.png");

	public RewardhitsScreen(RewardhitsMenu container, Inventory inventory, Component title) {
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
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.rewardhits.label_1000"), 59, 66, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.rewardhits.label_1500"), 147, 14, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.rewardhits.label_2000"), 148, 40, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.rewardhits.label_250"), 61, 39, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.rewardhits.label_50"), 64, 13, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.rewardhits.label_2500"), 150, 63, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.rewardhits.label_3000"), 225, 11, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.rewardhits.label_4000"), 228, 65, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.rewardhits.label_3500"), 238, 40, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_flash = Button.builder(Component.translatable("gui.mod_ilx.rewardhits.button_flash"), e -> {
			int x = RewardhitsScreen.this.x;
			int y = RewardhitsScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardhitsButtonMessage(0, x, y, z));
				RewardhitsButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 3, this.topPos + 60, 50, 20).build();
		this.addRenderableWidget(button_flash);
		button_dice = Button.builder(Component.translatable("gui.mod_ilx.rewardhits.button_dice"), e -> {
			int x = RewardhitsScreen.this.x;
			int y = RewardhitsScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardhitsButtonMessage(1, x, y, z));
				RewardhitsButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 6, this.topPos + 35, 45, 20).build();
		this.addRenderableWidget(button_dice);
		button_stun = Button.builder(Component.translatable("gui.mod_ilx.rewardhits.button_stun"), e -> {
			int x = RewardhitsScreen.this.x;
			int y = RewardhitsScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardhitsButtonMessage(2, x, y, z));
				RewardhitsButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}).bounds(this.leftPos + 94, this.topPos + 9, 45, 20).build();
		this.addRenderableWidget(button_stun);
		button_magnet = Button.builder(Component.translatable("gui.mod_ilx.rewardhits.button_magnet"), e -> {
			int x = RewardhitsScreen.this.x;
			int y = RewardhitsScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardhitsButtonMessage(3, x, y, z));
				RewardhitsButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		}).bounds(this.leftPos + 3, this.topPos + 9, 55, 20).build();
		this.addRenderableWidget(button_magnet);
		button_rng = Button.builder(Component.translatable("gui.mod_ilx.rewardhits.button_rng"), e -> {
			int x = RewardhitsScreen.this.x;
			int y = RewardhitsScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardhitsButtonMessage(4, x, y, z));
				RewardhitsButtonMessage.handleButtonAction(entity, 4, x, y, z);
			}
		}).bounds(this.leftPos + 98, this.topPos + 35, 40, 20).build();
		this.addRenderableWidget(button_rng);
		button_swapper = Button.builder(Component.translatable("gui.mod_ilx.rewardhits.button_swapper"), e -> {
			int x = RewardhitsScreen.this.x;
			int y = RewardhitsScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardhitsButtonMessage(5, x, y, z));
				RewardhitsButtonMessage.handleButtonAction(entity, 5, x, y, z);
			}
		}).bounds(this.leftPos + 88, this.topPos + 60, 60, 20).build();
		this.addRenderableWidget(button_swapper);
		button_empty = Button.builder(Component.translatable("gui.mod_ilx.rewardhits.button_empty"), e -> {
			int x = RewardhitsScreen.this.x;
			int y = RewardhitsScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardhitsButtonMessage(6, x, y, z));
				RewardhitsButtonMessage.handleButtonAction(entity, 6, x, y, z);
			}
		}).bounds(this.leftPos + 274, this.topPos + 66, 30, 20).build();
		this.addRenderableWidget(button_empty);
		button_slow = Button.builder(Component.translatable("gui.mod_ilx.rewardhits.button_slow"), e -> {
			int x = RewardhitsScreen.this.x;
			int y = RewardhitsScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardhitsButtonMessage(7, x, y, z));
				RewardhitsButtonMessage.handleButtonAction(entity, 7, x, y, z);
			}
		}).bounds(this.leftPos + 178, this.topPos + 9, 45, 20).build();
		this.addRenderableWidget(button_slow);
		button_stop = Button.builder(Component.translatable("gui.mod_ilx.rewardhits.button_stop"), e -> {
			int x = RewardhitsScreen.this.x;
			int y = RewardhitsScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardhitsButtonMessage(8, x, y, z));
				RewardhitsButtonMessage.handleButtonAction(entity, 8, x, y, z);
			}
		}).bounds(this.leftPos + 180, this.topPos + 60, 45, 20).build();
		this.addRenderableWidget(button_stop);
		button_up_or_down = Button.builder(Component.translatable("gui.mod_ilx.rewardhits.button_up_or_down"), e -> {
			int x = RewardhitsScreen.this.x;
			int y = RewardhitsScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardhitsButtonMessage(9, x, y, z));
				RewardhitsButtonMessage.handleButtonAction(entity, 9, x, y, z);
			}
		}).bounds(this.leftPos + 170, this.topPos + 36, 65, 20).build();
		this.addRenderableWidget(button_up_or_down);
	}
}
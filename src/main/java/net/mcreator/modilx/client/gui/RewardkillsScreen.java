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

import net.mcreator.modilx.world.inventory.RewardkillsMenu;
import net.mcreator.modilx.network.RewardkillsButtonMessage;
import net.mcreator.modilx.init.ModIlxModScreens;

import com.mojang.blaze3d.platform.InputConstants;

public class RewardkillsScreen extends AbstractContainerScreen<RewardkillsMenu> implements ModIlxModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_larry;
	private Button button_reaper;
	private Button button_killstreak;
	private Button button_moon;
	private Button button_moai;
	private static final Identifier BACKGROUND = Identifier.parse("mod_ilx:textures/screens/rewardkills.png");

	public RewardkillsScreen(RewardkillsMenu container, Inventory inventory, Component title) {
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
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.rewardkills.label_1000"), 257, 80, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.rewardkills.label_reward_kills"), 111, 3, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.rewardkills.label_100"), 67, 32, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.rewardkills.label_200"), 85, 55, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.rewardkills.label_50"), 53, 8, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.rewardkills.label_500"), 162, 55, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_larry = Button.builder(Component.translatable("gui.mod_ilx.rewardkills.button_larry"), e -> {
			int x = RewardkillsScreen.this.x;
			int y = RewardkillsScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardkillsButtonMessage(0, x, y, z));
				RewardkillsButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 203, this.topPos + 75, 50, 20).build();
		this.addRenderableWidget(button_larry);
		button_reaper = Button.builder(Component.translatable("gui.mod_ilx.rewardkills.button_reaper"), e -> {
			int x = RewardkillsScreen.this.x;
			int y = RewardkillsScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardkillsButtonMessage(1, x, y, z));
				RewardkillsButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 5, this.topPos + 27, 55, 20).build();
		this.addRenderableWidget(button_reaper);
		button_killstreak = Button.builder(Component.translatable("gui.mod_ilx.rewardkills.button_killstreak"), e -> {
			int x = RewardkillsScreen.this.x;
			int y = RewardkillsScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardkillsButtonMessage(2, x, y, z));
				RewardkillsButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}).bounds(this.leftPos + 4, this.topPos + 50, 75, 20).build();
		this.addRenderableWidget(button_killstreak);
		button_moon = Button.builder(Component.translatable("gui.mod_ilx.rewardkills.button_moon"), e -> {
			int x = RewardkillsScreen.this.x;
			int y = RewardkillsScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardkillsButtonMessage(3, x, y, z));
				RewardkillsButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		}).bounds(this.leftPos + 5, this.topPos + 5, 45, 20).build();
		this.addRenderableWidget(button_moon);
		button_moai = Button.builder(Component.translatable("gui.mod_ilx.rewardkills.button_moai"), e -> {
			int x = RewardkillsScreen.this.x;
			int y = RewardkillsScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardkillsButtonMessage(4, x, y, z));
				RewardkillsButtonMessage.handleButtonAction(entity, 4, x, y, z);
			}
		}).bounds(this.leftPos + 109, this.topPos + 49, 45, 20).build();
		this.addRenderableWidget(button_moai);
	}
}
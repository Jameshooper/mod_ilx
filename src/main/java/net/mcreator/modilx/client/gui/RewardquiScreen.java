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

import net.mcreator.modilx.world.inventory.RewardquiMenu;
import net.mcreator.modilx.network.RewardquiButtonMessage;
import net.mcreator.modilx.init.ModIlxModScreens;

import com.mojang.blaze3d.platform.InputConstants;

public class RewardquiScreen extends AbstractContainerScreen<RewardquiMenu> implements ModIlxModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_ohnooo;
	private Button button_ultra_gold;
	private Button button_sus;
	private Button button_gasgas;
	private Button button_lolnoob;
	private Button button_streaker;
	private Button button_kills_50;
	private Button button_kills_100;
	private Button button_silmaaiqaaa;
	private Button button_empty;
	private static final Identifier BACKGROUND = Identifier.parse("mod_ilx:textures/screens/rewardqui.png");

	public RewardquiScreen(RewardquiMenu container, Inventory inventory, Component title) {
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
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.rewardqui.label_achiement_rewards"), 88, 6, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_ohnooo = Button.builder(Component.translatable("gui.mod_ilx.rewardqui.button_ohnooo"), e -> {
			int x = RewardquiScreen.this.x;
			int y = RewardquiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardquiButtonMessage(0, x, y, z));
				RewardquiButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 10, this.topPos + 17, 55, 20).build();
		this.addRenderableWidget(button_ohnooo);
		button_ultra_gold = Button.builder(Component.translatable("gui.mod_ilx.rewardqui.button_ultra_gold"), e -> {
			int x = RewardquiScreen.this.x;
			int y = RewardquiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardquiButtonMessage(1, x, y, z));
				RewardquiButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 10, this.topPos + 40, 75, 20).build();
		this.addRenderableWidget(button_ultra_gold);
		button_sus = Button.builder(Component.translatable("gui.mod_ilx.rewardqui.button_sus"), e -> {
			int x = RewardquiScreen.this.x;
			int y = RewardquiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardquiButtonMessage(2, x, y, z));
				RewardquiButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}).bounds(this.leftPos + 10, this.topPos + 63, 40, 20).build();
		this.addRenderableWidget(button_sus);
		button_gasgas = Button.builder(Component.translatable("gui.mod_ilx.rewardqui.button_gasgas"), e -> {
			int x = RewardquiScreen.this.x;
			int y = RewardquiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardquiButtonMessage(3, x, y, z));
				RewardquiButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		}).bounds(this.leftPos + 91, this.topPos + 17, 55, 20).build();
		this.addRenderableWidget(button_gasgas);
		button_lolnoob = Button.builder(Component.translatable("gui.mod_ilx.rewardqui.button_lolnoob"), e -> {
			int x = RewardquiScreen.this.x;
			int y = RewardquiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardquiButtonMessage(4, x, y, z));
				RewardquiButtonMessage.handleButtonAction(entity, 4, x, y, z);
			}
		}).bounds(this.leftPos + 91, this.topPos + 40, 60, 20).build();
		this.addRenderableWidget(button_lolnoob);
		button_streaker = Button.builder(Component.translatable("gui.mod_ilx.rewardqui.button_streaker"), e -> {
			int x = RewardquiScreen.this.x;
			int y = RewardquiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardquiButtonMessage(5, x, y, z));
				RewardquiButtonMessage.handleButtonAction(entity, 5, x, y, z);
			}
		}).bounds(this.leftPos + 91, this.topPos + 63, 65, 20).build();
		this.addRenderableWidget(button_streaker);
		button_kills_50 = Button.builder(Component.translatable("gui.mod_ilx.rewardqui.button_kills_50"), e -> {
			int x = RewardquiScreen.this.x;
			int y = RewardquiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardquiButtonMessage(6, x, y, z));
				RewardquiButtonMessage.handleButtonAction(entity, 6, x, y, z);
			}
		}).bounds(this.leftPos + 163, this.topPos + 18, 65, 20).build();
		this.addRenderableWidget(button_kills_50);
		button_kills_100 = Button.builder(Component.translatable("gui.mod_ilx.rewardqui.button_kills_100"), e -> {
			int x = RewardquiScreen.this.x;
			int y = RewardquiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardquiButtonMessage(7, x, y, z));
				RewardquiButtonMessage.handleButtonAction(entity, 7, x, y, z);
			}
		}).bounds(this.leftPos + 163, this.topPos + 41, 70, 20).build();
		this.addRenderableWidget(button_kills_100);
		button_silmaaiqaaa = Button.builder(Component.translatable("gui.mod_ilx.rewardqui.button_silmaaiqaaa"), e -> {
			int x = RewardquiScreen.this.x;
			int y = RewardquiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardquiButtonMessage(8, x, y, z));
				RewardquiButtonMessage.handleButtonAction(entity, 8, x, y, z);
			}
		}).bounds(this.leftPos + 163, this.topPos + 63, 95, 20).build();
		this.addRenderableWidget(button_silmaaiqaaa);
		button_empty = Button.builder(Component.translatable("gui.mod_ilx.rewardqui.button_empty"), e -> {
			int x = RewardquiScreen.this.x;
			int y = RewardquiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RewardquiButtonMessage(9, x, y, z));
				RewardquiButtonMessage.handleButtonAction(entity, 9, x, y, z);
			}
		}).bounds(this.leftPos + 275, this.topPos + 67, 30, 20).build();
		this.addRenderableWidget(button_empty);
	}
}
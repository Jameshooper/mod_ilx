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

import net.mcreator.modilx.world.inventory.VendingmachineguiMenu;
import net.mcreator.modilx.network.VendingmachineguiButtonMessage;
import net.mcreator.modilx.init.ModIlxModScreens;

import com.mojang.blaze3d.platform.InputConstants;

public class VendingmachineguiScreen extends AbstractContainerScreen<VendingmachineguiMenu> implements ModIlxModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_buy;
	private Button button_set_price;
	private Button button_set_item;
	private static final Identifier BACKGROUND = Identifier.parse("mod_ilx:textures/screens/vendingmachinegui.png");

	public VendingmachineguiScreen(VendingmachineguiMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 211, 201);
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
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.vendingmachinegui.label_price"), 149, 38, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.vendingmachinegui.label_item"), 156, 16, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_buy = Button.builder(Component.translatable("gui.mod_ilx.vendingmachinegui.button_buy"), e -> {
			int x = VendingmachineguiScreen.this.x;
			int y = VendingmachineguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new VendingmachineguiButtonMessage(0, x, y, z));
				VendingmachineguiButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 90, this.topPos + 73, 40, 20).build();
		this.addRenderableWidget(button_buy);
		button_set_price = Button.builder(Component.translatable("gui.mod_ilx.vendingmachinegui.button_set_price"), e -> {
			int x = VendingmachineguiScreen.this.x;
			int y = VendingmachineguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new VendingmachineguiButtonMessage(1, x, y, z));
				VendingmachineguiButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 5, this.topPos + 32, 70, 20).build();
		this.addRenderableWidget(button_set_price);
		button_set_item = Button.builder(Component.translatable("gui.mod_ilx.vendingmachinegui.button_set_item"), e -> {
			int x = VendingmachineguiScreen.this.x;
			int y = VendingmachineguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new VendingmachineguiButtonMessage(2, x, y, z));
				VendingmachineguiButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}).bounds(this.leftPos + 5, this.topPos + 8, 65, 20).build();
		this.addRenderableWidget(button_set_item);
	}
}
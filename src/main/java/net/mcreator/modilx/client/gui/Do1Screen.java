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

import net.mcreator.modilx.world.inventory.Do1Menu;
import net.mcreator.modilx.network.Do1ButtonMessage;
import net.mcreator.modilx.init.ModIlxModScreens;

import com.mojang.blaze3d.platform.InputConstants;

public class Do1Screen extends AbstractContainerScreen<Do1Menu> implements ModIlxModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_buy_more_credits;
	private Button button_cancel;
	private static final Identifier BACKGROUND = Identifier.parse("mod_ilx:textures/screens/do_1.png");

	public Do1Screen(Do1Menu container, Inventory inventory, Component title) {
		super(container, inventory, title, 150, 97);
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
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.do_1.label_not_enouch_credits"), 21, 5, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_buy_more_credits = Button.builder(Component.translatable("gui.mod_ilx.do_1.button_buy_more_credits"), e -> {
			int x = Do1Screen.this.x;
			int y = Do1Screen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new Do1ButtonMessage(0, x, y, z));
				Do1ButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 19, this.topPos + 42, 105, 20).build();
		this.addRenderableWidget(button_buy_more_credits);
		button_cancel = Button.builder(Component.translatable("gui.mod_ilx.do_1.button_cancel"), e -> {
			int x = Do1Screen.this.x;
			int y = Do1Screen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new Do1ButtonMessage(1, x, y, z));
				Do1ButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 25, this.topPos + 67, 95, 20).build();
		this.addRenderableWidget(button_cancel);
	}
}
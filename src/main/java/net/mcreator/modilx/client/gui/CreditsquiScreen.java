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

import net.mcreator.modilx.world.inventory.CreditsquiMenu;
import net.mcreator.modilx.network.CreditsquiButtonMessage;
import net.mcreator.modilx.init.ModIlxModScreens;

import com.mojang.blaze3d.platform.InputConstants;

public class CreditsquiScreen extends AbstractContainerScreen<CreditsquiMenu> implements ModIlxModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_buy_1_credit;
	private Button button_buy_10;
	private Button button_buy_50;
	private static final Identifier BACKGROUND = Identifier.parse("mod_ilx:textures/screens/creditsqui.png");

	public CreditsquiScreen(CreditsquiMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 255, 169);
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
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.creditsqui.label_costs_1000_gems"), 94, 28, -16777216, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.creditsqui.label_buy_credits_by_the_gems_or_from"), 8, 2, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.creditsqui.label_you_should_have_10_at_the_start"), 8, 11, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.creditsqui.label_ilx_tili"), 69, 98, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.creditsqui.label_ilx_tili1"), 68, 125, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.creditsqui.label_varintegergem_maara"), 213, 46, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.creditsqui.label_gems"), 186, 46, -13369345, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.creditsqui.label_credits"), 171, 57, -10027264, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.creditsqui.label_varintegercredits"), 213, 57, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_buy_1_credit = Button.builder(Component.translatable("gui.mod_ilx.creditsqui.button_buy_1_credit"), e -> {
		}).bounds(this.leftPos + 5, this.topPos + 23, 85, 20).build();
		this.addRenderableWidget(button_buy_1_credit);
		button_buy_10 = Button.builder(Component.translatable("gui.mod_ilx.creditsqui.button_buy_10"), e -> {
			int x = CreditsquiScreen.this.x;
			int y = CreditsquiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new CreditsquiButtonMessage(1, x, y, z));
				CreditsquiButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 7, this.topPos + 93, 60, 20).build();
		this.addRenderableWidget(button_buy_10);
		button_buy_50 = Button.builder(Component.translatable("gui.mod_ilx.creditsqui.button_buy_50"), e -> {
		}).bounds(this.leftPos + 6, this.topPos + 119, 55, 20).build();
		this.addRenderableWidget(button_buy_50);
	}
}
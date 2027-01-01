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

import net.mcreator.modilx.world.inventory.Suojel3Menu;
import net.mcreator.modilx.network.Suojel3ButtonMessage;
import net.mcreator.modilx.init.ModIlxModScreens;

import com.mojang.blaze3d.platform.InputConstants;

public class Suojel3Screen extends AbstractContainerScreen<Suojel3Menu> implements ModIlxModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_50k;
	private static final Identifier BACKGROUND = Identifier.parse("mod_ilx:textures/screens/suojel_3.png");

	public Suojel3Screen(Suojel3Menu container, Inventory inventory, Component title) {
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
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.suojel_3.label_ugrade"), 67, 40, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_50k = Button.builder(Component.translatable("gui.mod_ilx.suojel_3.button_50k"), e -> {
			int x = Suojel3Screen.this.x;
			int y = Suojel3Screen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new Suojel3ButtonMessage(0, x, y, z));
				Suojel3ButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 61, this.topPos + 61, 45, 20).build();
		this.addRenderableWidget(button_50k);
	}
}
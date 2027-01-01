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

import net.mcreator.modilx.world.inventory.Sellingqui1Menu;
import net.mcreator.modilx.network.Sellingqui1ButtonMessage;
import net.mcreator.modilx.init.ModIlxModScreens;

import com.mojang.blaze3d.platform.InputConstants;

public class Sellingqui1Screen extends AbstractContainerScreen<Sellingqui1Menu> implements ModIlxModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_sell;
	private static final Identifier BACKGROUND = Identifier.parse("mod_ilx:textures/screens/sellingqui_1.png");
	private static final Identifier IMAGE_0 = Identifier.parse("mod_ilx:textures/screens/erytreyh.png");
	private static final Identifier IMAGE_1 = Identifier.parse("mod_ilx:textures/screens/erytreyh.png");
	private static final Identifier IMAGE_2 = Identifier.parse("mod_ilx:textures/screens/erytreyh.png");
	private static final Identifier IMAGE_3 = Identifier.parse("mod_ilx:textures/screens/erytreyh.png");
	private static final Identifier IMAGE_4 = Identifier.parse("mod_ilx:textures/screens/fdgth.png");
	private static final Identifier IMAGE_5 = Identifier.parse("mod_ilx:textures/screens/fhgfh.png");
	private static final Identifier IMAGE_6 = Identifier.parse("mod_ilx:textures/screens/fghfghg.png");
	private static final Identifier IMAGE_7 = Identifier.parse("mod_ilx:textures/screens/retret.png");

	public Sellingqui1Screen(Sellingqui1Menu container, Inventory inventory, Component title) {
		super(container, inventory, title, 212, 166);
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
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + 44, this.topPos + 6, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_1, this.leftPos + 44, this.topPos + 26, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_2, this.leftPos + 44, this.topPos + 44, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_3, this.leftPos + 44, this.topPos + 63, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_4, this.leftPos + 4, this.topPos + 24, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_5, this.leftPos + 4, this.topPos + 5, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_6, this.leftPos + 4, this.topPos + 43, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_7, this.leftPos + 4, this.topPos + 63, 0, 0, 16, 16, 16, 16);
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
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.sellingqui_1.label_50_000"), 83, 28, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.sellingqui_1.label_1_000"), 83, 8, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.sellingqui_1.label_100"), 83, 46, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.sellingqui_1.label_110"), 102, 65, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_sell = Button.builder(Component.translatable("gui.mod_ilx.sellingqui_1.button_sell"), e -> {
			int x = Sellingqui1Screen.this.x;
			int y = Sellingqui1Screen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new Sellingqui1ButtonMessage(0, x, y, z));
				Sellingqui1ButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 126, this.topPos + 32, 45, 20).build();
		this.addRenderableWidget(button_sell);
	}
}
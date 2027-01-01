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

import net.mcreator.modilx.world.inventory.LuckMenu;
import net.mcreator.modilx.network.LuckButtonMessage;
import net.mcreator.modilx.init.ModIlxModScreens;

import com.mojang.blaze3d.platform.InputConstants;

public class LuckScreen extends AbstractContainerScreen<LuckMenu> implements ModIlxModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_try;
	private static final Identifier BACKGROUND = Identifier.parse("mod_ilx:textures/screens/luck.png");
	private static final Identifier IMAGE_0 = Identifier.parse("mod_ilx:textures/screens/erytreyh.png");
	private static final Identifier IMAGE_1 = Identifier.parse("mod_ilx:textures/screens/aaaaaaaaaaafff.png");
	private static final Identifier IMAGE_2 = Identifier.parse("mod_ilx:textures/screens/aaaaaaaargh.png");
	private static final Identifier IMAGE_3 = Identifier.parse("mod_ilx:textures/screens/aaaxxz.png");
	private static final Identifier IMAGE_4 = Identifier.parse("mod_ilx:textures/screens/asddd.png");
	private static final Identifier IMAGE_5 = Identifier.parse("mod_ilx:textures/screens/popiiiyy.png");
	private static final Identifier IMAGE_6 = Identifier.parse("mod_ilx:textures/screens/kringis.png");

	public LuckScreen(LuckMenu container, Inventory inventory, Component title) {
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
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + 59, this.topPos + 35, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_1, this.leftPos + 71, this.topPos + 19, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_2, this.leftPos + 131, this.topPos + 52, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_3, this.leftPos + 118, this.topPos + 11, 0, 0, 32, 32, 32, 32);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_4, this.leftPos + 91, this.topPos + 56, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_5, this.leftPos + 87, this.topPos + 7, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_6, this.leftPos + 26, this.topPos + 35, 0, 0, 16, 16, 16, 16);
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
	}

	@Override
	public void init() {
		super.init();
		button_try = Button.builder(Component.translatable("gui.mod_ilx.luck.button_try"), e -> {
			int x = LuckScreen.this.x;
			int y = LuckScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new LuckButtonMessage(0, x, y, z));
				LuckButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 47, this.topPos + 54, 40, 20).build();
		this.addRenderableWidget(button_try);
	}
}
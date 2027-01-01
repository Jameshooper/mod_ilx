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
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import net.mcreator.modilx.world.inventory.KommantMenu;
import net.mcreator.modilx.network.KommantButtonMessage;
import net.mcreator.modilx.init.ModIlxModScreens;

import com.mojang.blaze3d.platform.InputConstants;

public class KommantScreen extends AbstractContainerScreen<KommantMenu> implements ModIlxModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private EditBox loi;
	private Button button_rajah;
	private Button button_sala;
	private Button button_timi;
	private static final Identifier BACKGROUND = Identifier.parse("mod_ilx:textures/screens/kommant.png");

	public KommantScreen(KommantMenu container, Inventory inventory, Component title) {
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
		if (elementType == 0 && elementState instanceof String stringState) {
			if (name.equals("loi"))
				loi.setValue(stringState);
		}
		menuStateUpdateActive = false;
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
		loi.extractWidgetRenderState(guiGraphics, mouseX, mouseY, partialTicks);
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
		if (loi.isFocused())
			return loi.keyPressed(event);
		return super.keyPressed(event);
	}

	@Override
	public void resize(int width, int height) {
		String loiValue = loi.getValue();
		super.resize(width, height);
		loi.setValue(loiValue);
	}

	@Override
	protected void extractLabels(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY) {
	}

	@Override
	public void init() {
		super.init();
		loi = new EditBox(this.font, this.leftPos + 26, this.topPos + 96, 120, 20, Component.translatable("gui.mod_ilx.kommant.loi"));
		loi.setMaxLength(8192);
		loi.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "loi", content, false);
		});
		loi.setHint(Component.translatable("gui.mod_ilx.kommant.loi"));
		this.addWidget(this.loi);
		button_rajah = Button.builder(Component.translatable("gui.mod_ilx.kommant.button_rajah"), e -> {
			int x = KommantScreen.this.x;
			int y = KommantScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new KommantButtonMessage(0, x, y, z));
				KommantButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 11, this.topPos + 11, 50, 20).build();
		this.addRenderableWidget(button_rajah);
		button_sala = Button.builder(Component.translatable("gui.mod_ilx.kommant.button_sala"), e -> {
			int x = KommantScreen.this.x;
			int y = KommantScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new KommantButtonMessage(1, x, y, z));
				KommantButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 14, this.topPos + 38, 45, 20).build();
		this.addRenderableWidget(button_sala);
		button_timi = Button.builder(Component.translatable("gui.mod_ilx.kommant.button_timi"), e -> {
			int x = KommantScreen.this.x;
			int y = KommantScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new KommantButtonMessage(2, x, y, z));
				KommantButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}).bounds(this.leftPos + 14, this.topPos + 66, 45, 20).build();
		this.addRenderableWidget(button_timi);
	}
}
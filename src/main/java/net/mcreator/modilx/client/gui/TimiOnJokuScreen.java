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

import net.mcreator.modilx.world.inventory.TimiOnJokuMenu;
import net.mcreator.modilx.network.TimiOnJokuButtonMessage;
import net.mcreator.modilx.init.ModIlxModScreens;

import com.mojang.blaze3d.platform.InputConstants;

public class TimiOnJokuScreen extends AbstractContainerScreen<TimiOnJokuMenu> implements ModIlxModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private EditBox reply_here;
	private Button button_ok;
	private static final Identifier BACKGROUND = Identifier.parse("mod_ilx:textures/screens/timi_on_joku.png");

	public TimiOnJokuScreen(TimiOnJokuMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 200, 168);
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
			if (name.equals("reply_here"))
				reply_here.setValue(stringState);
		}
		menuStateUpdateActive = false;
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
		reply_here.extractWidgetRenderState(guiGraphics, mouseX, mouseY, partialTicks);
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
		if (reply_here.isFocused())
			return reply_here.keyPressed(event);
		return super.keyPressed(event);
	}

	@Override
	public void resize(int width, int height) {
		String reply_hereValue = reply_here.getValue();
		super.resize(width, height);
		reply_here.setValue(reply_hereValue);
	}

	@Override
	protected void extractLabels(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY) {
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.timi_on_joku.label_vartimion"), 63, 71, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		reply_here = new EditBox(this.font, this.leftPos + 36, this.topPos + 80, 120, 20, Component.translatable("gui.mod_ilx.timi_on_joku.reply_here"));
		reply_here.setMaxLength(8192);
		reply_here.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "reply_here", content, false);
		});
		reply_here.setHint(Component.translatable("gui.mod_ilx.timi_on_joku.reply_here"));
		this.addWidget(this.reply_here);
		button_ok = Button.builder(Component.translatable("gui.mod_ilx.timi_on_joku.button_ok"), e -> {
			int x = TimiOnJokuScreen.this.x;
			int y = TimiOnJokuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new TimiOnJokuButtonMessage(0, x, y, z));
				TimiOnJokuButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 54, this.topPos + 143, 85, 20).build();
		this.addRenderableWidget(button_ok);
	}
}
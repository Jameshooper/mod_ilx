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

import net.mcreator.modilx.world.inventory.Buycredits10Menu;
import net.mcreator.modilx.network.Buycredits10ButtonMessage;
import net.mcreator.modilx.init.ModIlxModScreens;

import com.mojang.blaze3d.platform.InputConstants;

public class Buycredits10Screen extends AbstractContainerScreen<Buycredits10Menu> implements ModIlxModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private EditBox sala_sana;
	private Button button_buy;
	private static final Identifier BACKGROUND = Identifier.parse("mod_ilx:textures/screens/buycredits_10.png");

	public Buycredits10Screen(Buycredits10Menu container, Inventory inventory, Component title) {
		super(container, inventory, title, 166, 100);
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
			if (name.equals("sala_sana"))
				sala_sana.setValue(stringState);
		}
		menuStateUpdateActive = false;
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
		sala_sana.extractWidgetRenderState(guiGraphics, mouseX, mouseY, partialTicks);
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
		if (sala_sana.isFocused())
			return sala_sana.keyPressed(event);
		return super.keyPressed(event);
	}

	@Override
	public void resize(int width, int height) {
		String sala_sanaValue = sala_sana.getValue();
		super.resize(width, height);
		sala_sana.setValue(sala_sanaValue);
	}

	@Override
	protected void extractLabels(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY) {
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.buycredits_10.label_laita_salasana"), 41, 15, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.buycredits_10.label_varintegercredits"), 57, 59, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		sala_sana = new EditBox(this.font, this.leftPos + 21, this.topPos + 37, 120, 20, Component.translatable("gui.mod_ilx.buycredits_10.sala_sana"));
		sala_sana.setMaxLength(8192);
		sala_sana.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "sala_sana", content, false);
		});
		sala_sana.setHint(Component.translatable("gui.mod_ilx.buycredits_10.sala_sana"));
		this.addWidget(this.sala_sana);
		button_buy = Button.builder(Component.translatable("gui.mod_ilx.buycredits_10.button_buy"), e -> {
			int x = Buycredits10Screen.this.x;
			int y = Buycredits10Screen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new Buycredits10ButtonMessage(0, x, y, z));
				Buycredits10ButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 58, this.topPos + 73, 40, 20).build();
		this.addRenderableWidget(button_buy);
	}
}
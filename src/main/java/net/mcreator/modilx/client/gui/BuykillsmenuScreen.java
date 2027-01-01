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

import net.mcreator.modilx.world.inventory.BuykillsmenuMenu;
import net.mcreator.modilx.network.BuykillsmenuButtonMessage;
import net.mcreator.modilx.init.ModIlxModScreens;

import com.mojang.blaze3d.platform.InputConstants;

public class BuykillsmenuScreen extends AbstractContainerScreen<BuykillsmenuMenu> implements ModIlxModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_back;
	private Button button_buy_50_kills;
	private Button button_buy_100_kills;
	private Button button_buy_1_kill;
	private Button button_buy_10_kills;
	private static final Identifier BACKGROUND = Identifier.parse("mod_ilx:textures/screens/buykillsmenu.png");

	public BuykillsmenuScreen(BuykillsmenuMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 173, 168);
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
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.buykillsmenu.label_2_credits"), 123, 15, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.buykillsmenu.label_10_credits"), 119, 39, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.buykillsmenu.label_40_credits"), 119, 62, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.buykillsmenu.label_75_credits"), 119, 88, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.buykillsmenu.label_varintegercredits"), 43, 125, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.buykillsmenu.label_credits"), 4, 125, -13369600, false);
	}

	@Override
	public void init() {
		super.init();
		button_back = Button.builder(Component.translatable("gui.mod_ilx.buykillsmenu.button_back"), e -> {
			int x = BuykillsmenuScreen.this.x;
			int y = BuykillsmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new BuykillsmenuButtonMessage(0, x, y, z));
				BuykillsmenuButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 60, this.topPos + 143, 45, 20).build();
		this.addRenderableWidget(button_back);
		button_buy_50_kills = Button.builder(Component.translatable("gui.mod_ilx.buykillsmenu.button_buy_50_kills"), e -> {
			int x = BuykillsmenuScreen.this.x;
			int y = BuykillsmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new BuykillsmenuButtonMessage(1, x, y, z));
				BuykillsmenuButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 5, this.topPos + 58, 85, 20).build();
		this.addRenderableWidget(button_buy_50_kills);
		button_buy_100_kills = Button.builder(Component.translatable("gui.mod_ilx.buykillsmenu.button_buy_100_kills"), e -> {
			int x = BuykillsmenuScreen.this.x;
			int y = BuykillsmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new BuykillsmenuButtonMessage(2, x, y, z));
				BuykillsmenuButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}).bounds(this.leftPos + 5, this.topPos + 82, 90, 20).build();
		this.addRenderableWidget(button_buy_100_kills);
		button_buy_1_kill = Button.builder(Component.translatable("gui.mod_ilx.buykillsmenu.button_buy_1_kill"), e -> {
			int x = BuykillsmenuScreen.this.x;
			int y = BuykillsmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new BuykillsmenuButtonMessage(3, x, y, z));
				BuykillsmenuButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		}).bounds(this.leftPos + 5, this.topPos + 11, 75, 20).build();
		this.addRenderableWidget(button_buy_1_kill);
		button_buy_10_kills = Button.builder(Component.translatable("gui.mod_ilx.buykillsmenu.button_buy_10_kills"), e -> {
			int x = BuykillsmenuScreen.this.x;
			int y = BuykillsmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new BuykillsmenuButtonMessage(4, x, y, z));
				BuykillsmenuButtonMessage.handleButtonAction(entity, 4, x, y, z);
			}
		}).bounds(this.leftPos + 5, this.topPos + 34, 85, 20).build();
		this.addRenderableWidget(button_buy_10_kills);
	}
}
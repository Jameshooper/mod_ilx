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

import net.mcreator.modilx.world.inventory.Modmenu2Menu;
import net.mcreator.modilx.procedures.GameruuulProcedure;
import net.mcreator.modilx.network.Modmenu2ButtonMessage;
import net.mcreator.modilx.init.ModIlxModScreens;

import com.mojang.blaze3d.platform.InputConstants;

public class Modmenu2Screen extends AbstractContainerScreen<Modmenu2Menu> implements ModIlxModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_more;
	private Button button_back;
	private Button button_can_steal_kills;
	private Button button_remove_items;
	private Button button_kill_nearby;
	private Button button_no_bad_effects;
	private Button button_psyco_alert;
	private Button button_more_players;
	private static final Identifier BACKGROUND = Identifier.parse("mod_ilx:textures/screens/modmenu_2.png");

	public Modmenu2Screen(Modmenu2Menu container, Inventory inventory, Component title) {
		super(container, inventory, title, 298, 193);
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
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.modmenu_2.label_varjoul"), 303, 13, -1, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.modmenu_2.label_joulu"), 304, 3, -1, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.modmenu_2.label_this_block_is_located_at_x_y"), -64, 198, -1, false);
		if (GameruuulProcedure.execute(world))
			guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.modmenu_2.label_true"), 179, 10, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.modmenu_2.label_from_ground"), 183, 35, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.modmenu_2.label_varkillnearbyentitities"), 182, 58, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.modmenu_2.label_never"), 68, 84, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.modmenu_2.label_not_working_yet"), 195, 85, -65536, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.modmenu_2.label_only_in_sr"), 185, 132, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_more = Button.builder(Component.translatable("gui.mod_ilx.modmenu_2.button_more"), e -> {
		}).bounds(this.leftPos + 230, this.topPos + 165, 60, 20).build();
		this.addRenderableWidget(button_more);
		button_back = Button.builder(Component.translatable("gui.mod_ilx.modmenu_2.button_back"), e -> {
			int x = Modmenu2Screen.this.x;
			int y = Modmenu2Screen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new Modmenu2ButtonMessage(1, x, y, z));
				Modmenu2ButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 6, this.topPos + 168, 45, 20).build();
		this.addRenderableWidget(button_back);
		button_can_steal_kills = Button.builder(Component.translatable("gui.mod_ilx.modmenu_2.button_can_steal_kills"), e -> {
			int x = Modmenu2Screen.this.x;
			int y = Modmenu2Screen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new Modmenu2ButtonMessage(2, x, y, z));
				Modmenu2ButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}).bounds(this.leftPos + 97, this.topPos + 6, 80, 20).build();
		this.addRenderableWidget(button_can_steal_kills);
		button_remove_items = Button.builder(Component.translatable("gui.mod_ilx.modmenu_2.button_remove_items"), e -> {
			int x = Modmenu2Screen.this.x;
			int y = Modmenu2Screen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new Modmenu2ButtonMessage(3, x, y, z));
				Modmenu2ButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		}).bounds(this.leftPos + 97, this.topPos + 29, 85, 20).build();
		this.addRenderableWidget(button_remove_items);
		button_kill_nearby = Button.builder(Component.translatable("gui.mod_ilx.modmenu_2.button_kill_nearby"), e -> {
			int x = Modmenu2Screen.this.x;
			int y = Modmenu2Screen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new Modmenu2ButtonMessage(4, x, y, z));
				Modmenu2ButtonMessage.handleButtonAction(entity, 4, x, y, z);
			}
		}).bounds(this.leftPos + 97, this.topPos + 54, 80, 20).build();
		this.addRenderableWidget(button_kill_nearby);
		button_no_bad_effects = Button.builder(Component.translatable("gui.mod_ilx.modmenu_2.button_no_bad_effects"), e -> {
		}).bounds(this.leftPos + 97, this.topPos + 79, 95, 20).build();
		this.addRenderableWidget(button_no_bad_effects);
		button_psyco_alert = Button.builder(Component.translatable("gui.mod_ilx.modmenu_2.button_psyco_alert"), e -> {
			int x = Modmenu2Screen.this.x;
			int y = Modmenu2Screen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new Modmenu2ButtonMessage(6, x, y, z));
				Modmenu2ButtonMessage.handleButtonAction(entity, 6, x, y, z);
			}
		}).bounds(this.leftPos + 97, this.topPos + 102, 80, 20).build();
		this.addRenderableWidget(button_psyco_alert);
		button_more_players = Button.builder(Component.translatable("gui.mod_ilx.modmenu_2.button_more_players"), e -> {
			int x = Modmenu2Screen.this.x;
			int y = Modmenu2Screen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new Modmenu2ButtonMessage(7, x, y, z));
				Modmenu2ButtonMessage.handleButtonAction(entity, 7, x, y, z);
			}
		}).bounds(this.leftPos + 98, this.topPos + 128, 85, 20).build();
		this.addRenderableWidget(button_more_players);
	}
}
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

import net.mcreator.modilx.world.inventory.ModmenuMenu;
import net.mcreator.modilx.network.ModmenuButtonMessage;
import net.mcreator.modilx.init.ModIlxModScreens;

import com.mojang.blaze3d.platform.InputConstants;

public class ModmenuScreen extends AbstractContainerScreen<ModmenuMenu> implements ModIlxModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private EditBox imput_mod_code;
	private Button button_spawn_zombie;
	private Button button_night;
	private Button button_give_structure_block;
	private Button button_woah;
	private Button button_creative_mode;
	private Button button_survival_mode;
	private Button button_kuula_piv;
	private Button button_day;
	private Button button_keep_inventory_on;
	private Button button_more;
	private Button button_off;
	private Button button_back;
	private Button button_bad_effects_off;
	private Button button_kill_all;
	private Button button_players_only;
	private Button button_fix_killstreak_music;
	private Button button_spawn_random_entity;
	private Button button_no_cooldown;
	private Button button_100_hits;
	private Button button_50_kills;
	private Button button_spawn;
	private Button button_empty;
	private Button button_set;
	private static final Identifier BACKGROUND = Identifier.parse("mod_ilx:textures/screens/modmenu.png");

	public ModmenuScreen(ModmenuMenu container, Inventory inventory, Component title) {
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
		if (elementType == 0 && elementState instanceof String stringState) {
			if (name.equals("imput_mod_code"))
				imput_mod_code.setValue(stringState);
		}
		menuStateUpdateActive = false;
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
		imput_mod_code.extractWidgetRenderState(guiGraphics, mouseX, mouseY, partialTicks);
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
		if (imput_mod_code.isFocused())
			return imput_mod_code.keyPressed(event);
		return super.keyPressed(event);
	}

	@Override
	public void resize(int width, int height) {
		String imput_mod_codeValue = imput_mod_code.getValue();
		super.resize(width, height);
		imput_mod_code.setValue(imput_mod_codeValue);
	}

	@Override
	protected void extractLabels(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY) {
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.modmenu.label_varnocooldownn"), 87, 148, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.modmenu.label_varjoul"), 303, 13, -1, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.modmenu.label_joulu"), 304, 3, -1, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.modmenu.label_this_block_is_located_at_x_y"), -64, 198, -1, false);
		guiGraphics.text(this.font, Component.translatable("gui.mod_ilx.modmenu.label_tp_to"), 65, 78, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		imput_mod_code = new EditBox(this.font, this.leftPos + 55, this.topPos + 167, 120, 20, Component.translatable("gui.mod_ilx.modmenu.imput_mod_code"));
		imput_mod_code.setMaxLength(8192);
		imput_mod_code.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "imput_mod_code", content, false);
		});
		imput_mod_code.setHint(Component.translatable("gui.mod_ilx.modmenu.imput_mod_code"));
		this.addWidget(this.imput_mod_code);
		button_spawn_zombie = Button.builder(Component.translatable("gui.mod_ilx.modmenu.button_spawn_zombie"), e -> {
			int x = ModmenuScreen.this.x;
			int y = ModmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ModmenuButtonMessage(0, x, y, z));
				ModmenuButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 25, this.topPos + 5, 85, 20).build();
		this.addRenderableWidget(button_spawn_zombie);
		button_night = Button.builder(Component.translatable("gui.mod_ilx.modmenu.button_night"), e -> {
			int x = ModmenuScreen.this.x;
			int y = ModmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ModmenuButtonMessage(1, x, y, z));
				ModmenuButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 18, this.topPos + 51, 50, 20).build();
		this.addRenderableWidget(button_night);
		button_give_structure_block = Button.builder(Component.translatable("gui.mod_ilx.modmenu.button_give_structure_block"), e -> {
			int x = ModmenuScreen.this.x;
			int y = ModmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ModmenuButtonMessage(2, x, y, z));
				ModmenuButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}).bounds(this.leftPos + 11, this.topPos + 28, 125, 20).build();
		this.addRenderableWidget(button_give_structure_block);
		button_woah = Button.builder(Component.translatable("gui.mod_ilx.modmenu.button_woah"), e -> {
			int x = ModmenuScreen.this.x;
			int y = ModmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ModmenuButtonMessage(3, x, y, z));
				ModmenuButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		}).bounds(this.leftPos + 4, this.topPos + 76, 45, 20).build();
		this.addRenderableWidget(button_woah);
		button_creative_mode = Button.builder(Component.translatable("gui.mod_ilx.modmenu.button_creative_mode"), e -> {
			int x = ModmenuScreen.this.x;
			int y = ModmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ModmenuButtonMessage(4, x, y, z));
				ModmenuButtonMessage.handleButtonAction(entity, 4, x, y, z);
			}
		}).bounds(this.leftPos + 20, this.topPos + 98, 90, 20).build();
		this.addRenderableWidget(button_creative_mode);
		button_survival_mode = Button.builder(Component.translatable("gui.mod_ilx.modmenu.button_survival_mode"), e -> {
			int x = ModmenuScreen.this.x;
			int y = ModmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ModmenuButtonMessage(5, x, y, z));
				ModmenuButtonMessage.handleButtonAction(entity, 5, x, y, z);
			}
		}).bounds(this.leftPos + 19, this.topPos + 121, 90, 20).build();
		this.addRenderableWidget(button_survival_mode);
		button_kuula_piv = Button.builder(Component.translatable("gui.mod_ilx.modmenu.button_kuula_piv"), e -> {
			int x = ModmenuScreen.this.x;
			int y = ModmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ModmenuButtonMessage(6, x, y, z));
				ModmenuButtonMessage.handleButtonAction(entity, 6, x, y, z);
			}
		}).bounds(this.leftPos + 176, this.topPos + 5, 80, 20).build();
		this.addRenderableWidget(button_kuula_piv);
		button_day = Button.builder(Component.translatable("gui.mod_ilx.modmenu.button_day"), e -> {
			int x = ModmenuScreen.this.x;
			int y = ModmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ModmenuButtonMessage(7, x, y, z));
				ModmenuButtonMessage.handleButtonAction(entity, 7, x, y, z);
			}
		}).bounds(this.leftPos + 72, this.topPos + 51, 40, 20).build();
		this.addRenderableWidget(button_day);
		button_keep_inventory_on = Button.builder(Component.translatable("gui.mod_ilx.modmenu.button_keep_inventory_on"), e -> {
			int x = ModmenuScreen.this.x;
			int y = ModmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ModmenuButtonMessage(8, x, y, z));
				ModmenuButtonMessage.handleButtonAction(entity, 8, x, y, z);
			}
		}).bounds(this.leftPos + 145, this.topPos + 28, 95, 20).build();
		this.addRenderableWidget(button_keep_inventory_on);
		button_more = Button.builder(Component.translatable("gui.mod_ilx.modmenu.button_more"), e -> {
		}).bounds(this.leftPos + 230, this.topPos + 165, 60, 20).build();
		this.addRenderableWidget(button_more);
		button_off = Button.builder(Component.translatable("gui.mod_ilx.modmenu.button_off"), e -> {
			int x = ModmenuScreen.this.x;
			int y = ModmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ModmenuButtonMessage(10, x, y, z));
				ModmenuButtonMessage.handleButtonAction(entity, 10, x, y, z);
			}
		}).bounds(this.leftPos + 244, this.topPos + 28, 40, 20).build();
		this.addRenderableWidget(button_off);
		button_back = Button.builder(Component.translatable("gui.mod_ilx.modmenu.button_back"), e -> {
			int x = ModmenuScreen.this.x;
			int y = ModmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ModmenuButtonMessage(11, x, y, z));
				ModmenuButtonMessage.handleButtonAction(entity, 11, x, y, z);
			}
		}).bounds(this.leftPos + 6, this.topPos + 168, 45, 20).build();
		this.addRenderableWidget(button_back);
		button_bad_effects_off = Button.builder(Component.translatable("gui.mod_ilx.modmenu.button_bad_effects_off"), e -> {
			int x = ModmenuScreen.this.x;
			int y = ModmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ModmenuButtonMessage(12, x, y, z));
				ModmenuButtonMessage.handleButtonAction(entity, 12, x, y, z);
			}
		}).bounds(this.leftPos + 163, this.topPos + 52, 100, 20).build();
		this.addRenderableWidget(button_bad_effects_off);
		button_kill_all = Button.builder(Component.translatable("gui.mod_ilx.modmenu.button_kill_all"), e -> {
			int x = ModmenuScreen.this.x;
			int y = ModmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ModmenuButtonMessage(13, x, y, z));
				ModmenuButtonMessage.handleButtonAction(entity, 13, x, y, z);
			}
		}).bounds(this.leftPos + 151, this.topPos + 75, 65, 20).build();
		this.addRenderableWidget(button_kill_all);
		button_players_only = Button.builder(Component.translatable("gui.mod_ilx.modmenu.button_players_only"), e -> {
			int x = ModmenuScreen.this.x;
			int y = ModmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ModmenuButtonMessage(14, x, y, z));
				ModmenuButtonMessage.handleButtonAction(entity, 14, x, y, z);
			}
		}).bounds(this.leftPos + 219, this.topPos + 75, 60, 20).build();
		this.addRenderableWidget(button_players_only);
		button_fix_killstreak_music = Button.builder(Component.translatable("gui.mod_ilx.modmenu.button_fix_killstreak_music"), e -> {
			int x = ModmenuScreen.this.x;
			int y = ModmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ModmenuButtonMessage(15, x, y, z));
				ModmenuButtonMessage.handleButtonAction(entity, 15, x, y, z);
			}
		}).bounds(this.leftPos + 151, this.topPos + 98, 130, 20).build();
		this.addRenderableWidget(button_fix_killstreak_music);
		button_spawn_random_entity = Button.builder(Component.translatable("gui.mod_ilx.modmenu.button_spawn_random_entity"), e -> {
			int x = ModmenuScreen.this.x;
			int y = ModmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ModmenuButtonMessage(16, x, y, z));
				ModmenuButtonMessage.handleButtonAction(entity, 16, x, y, z);
			}
		}).bounds(this.leftPos + 160, this.topPos + 121, 120, 20).build();
		this.addRenderableWidget(button_spawn_random_entity);
		button_no_cooldown = Button.builder(Component.translatable("gui.mod_ilx.modmenu.button_no_cooldown"), e -> {
			int x = ModmenuScreen.this.x;
			int y = ModmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ModmenuButtonMessage(17, x, y, z));
				ModmenuButtonMessage.handleButtonAction(entity, 17, x, y, z);
			}
		}).bounds(this.leftPos + 3, this.topPos + 143, 80, 20).build();
		this.addRenderableWidget(button_no_cooldown);
		button_100_hits = Button.builder(Component.translatable("gui.mod_ilx.modmenu.button_100_hits"), e -> {
			int x = ModmenuScreen.this.x;
			int y = ModmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ModmenuButtonMessage(18, x, y, z));
				ModmenuButtonMessage.handleButtonAction(entity, 18, x, y, z);
			}
		}).bounds(this.leftPos + 120, this.topPos + 143, 70, 20).build();
		this.addRenderableWidget(button_100_hits);
		button_50_kills = Button.builder(Component.translatable("gui.mod_ilx.modmenu.button_50_kills"), e -> {
			int x = ModmenuScreen.this.x;
			int y = ModmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ModmenuButtonMessage(19, x, y, z));
				ModmenuButtonMessage.handleButtonAction(entity, 19, x, y, z);
			}
		}).bounds(this.leftPos + 199, this.topPos + 143, 70, 20).build();
		this.addRenderableWidget(button_50_kills);
		button_spawn = Button.builder(Component.translatable("gui.mod_ilx.modmenu.button_spawn"), e -> {
			int x = ModmenuScreen.this.x;
			int y = ModmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ModmenuButtonMessage(20, x, y, z));
				ModmenuButtonMessage.handleButtonAction(entity, 20, x, y, z);
			}
		}).bounds(this.leftPos + 93, this.topPos + 74, 50, 20).build();
		this.addRenderableWidget(button_spawn);
		button_empty = Button.builder(Component.translatable("gui.mod_ilx.modmenu.button_empty"), e -> {
			int x = ModmenuScreen.this.x;
			int y = ModmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ModmenuButtonMessage(21, x, y, z));
				ModmenuButtonMessage.handleButtonAction(entity, 21, x, y, z);
			}
		}).bounds(this.leftPos + 309, this.topPos + 81, 30, 20).build();
		this.addRenderableWidget(button_empty);
		button_set = Button.builder(Component.translatable("gui.mod_ilx.modmenu.button_set"), e -> {
			int x = ModmenuScreen.this.x;
			int y = ModmenuScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new ModmenuButtonMessage(22, x, y, z));
				ModmenuButtonMessage.handleButtonAction(entity, 22, x, y, z);
			}
		}).bounds(this.leftPos + 182, this.topPos + 166, 40, 20).build();
		this.addRenderableWidget(button_set);
	}
}
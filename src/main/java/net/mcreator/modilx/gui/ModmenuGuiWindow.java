
package net.mcreator.modilx.gui;

import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.World;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.client.gui.widget.button.Button;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.gui.screen.inventory.ContainerScreen;
import net.minecraft.client.Minecraft;

import net.mcreator.modilx.ModIlxModVariables;
import net.mcreator.modilx.ModIlxMod;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.matrix.MatrixStack;

@OnlyIn(Dist.CLIENT)
public class ModmenuGuiWindow extends ContainerScreen<ModmenuGui.GuiContainerMod> {
	private World world;
	private int x, y, z;
	private PlayerEntity entity;
	private final static HashMap guistate = ModmenuGui.guistate;
	TextFieldWidget imput_mod_code;

	public ModmenuGuiWindow(ModmenuGui.GuiContainerMod container, PlayerInventory inventory, ITextComponent text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.xSize = 298;
		this.ySize = 193;
	}

	private static final ResourceLocation texture = new ResourceLocation("mod_ilx:textures/modmenu.png");

	@Override
	public void render(MatrixStack ms, int mouseX, int mouseY, float partialTicks) {
		this.renderBackground(ms);
		super.render(ms, mouseX, mouseY, partialTicks);
		this.renderHoveredTooltip(ms, mouseX, mouseY);
		imput_mod_code.render(ms, mouseX, mouseY, partialTicks);
	}

	@Override
	protected void drawGuiContainerBackgroundLayer(MatrixStack ms, float partialTicks, int gx, int gy) {
		RenderSystem.color4f(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		Minecraft.getInstance().getTextureManager().bindTexture(texture);
		int k = (this.width - this.xSize) / 2;
		int l = (this.height - this.ySize) / 2;
		this.blit(ms, k, l, 0, 0, this.xSize, this.ySize, this.xSize, this.ySize);
		RenderSystem.disableBlend();
	}

	@Override
	public boolean keyPressed(int key, int b, int c) {
		if (key == 256) {
			this.minecraft.player.closeScreen();
			return true;
		}
		if (imput_mod_code.isFocused())
			return imput_mod_code.keyPressed(key, b, c);
		return super.keyPressed(key, b, c);
	}

	@Override
	public void tick() {
		super.tick();
		imput_mod_code.tick();
	}

	@Override
	protected void drawGuiContainerForegroundLayer(MatrixStack ms, int mouseX, int mouseY) {
		this.font.drawString(ms, "" + ((entity.getCapability(ModIlxModVariables.PLAYER_VARIABLES_CAPABILITY, null)
				.orElse(new ModIlxModVariables.PlayerVariables())).nocooldownn) + "", 87, 148, -12829636);
		this.font.drawString(ms, "" + (ModIlxModVariables.WorldVariables.get(world).joul) + "", 303, 13, -1);
		this.font.drawString(ms, "joulu:", 304, 3, -1);
		this.font.drawString(ms, "This block is located at " + x + " " + y + " and " + z + ".", -63, 198, -1);
		this.font.drawString(ms, "tp to", 65, 78, -12829636);
	}

	@Override
	public void onClose() {
		super.onClose();
		Minecraft.getInstance().keyboardListener.enableRepeatEvents(false);
	}

	@Override
	public void init(Minecraft minecraft, int width, int height) {
		super.init(minecraft, width, height);
		minecraft.keyboardListener.enableRepeatEvents(true);
		this.addButton(new Button(this.guiLeft + 25, this.guiTop + 5, 85, 20, new StringTextComponent("spawn_zombie"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new ModmenuGui.ButtonPressedMessage(0, x, y, z));
				ModmenuGui.handleButtonAction(entity, 0, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 18, this.guiTop + 51, 50, 20, new StringTextComponent("night"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new ModmenuGui.ButtonPressedMessage(1, x, y, z));
				ModmenuGui.handleButtonAction(entity, 1, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 11, this.guiTop + 28, 125, 20, new StringTextComponent("give structure_block"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new ModmenuGui.ButtonPressedMessage(2, x, y, z));
				ModmenuGui.handleButtonAction(entity, 2, x, y, z);
			}
		}));
		imput_mod_code = new TextFieldWidget(this.font, this.guiLeft + 55, this.guiTop + 167, 120, 20,
				new StringTextComponent("mod_code             ")) {
			{
				setSuggestion("mod_code             ");
			}

			@Override
			public void writeText(String text) {
				super.writeText(text);
				if (getText().isEmpty())
					setSuggestion("mod_code             ");
				else
					setSuggestion(null);
			}

			@Override
			public void setCursorPosition(int pos) {
				super.setCursorPosition(pos);
				if (getText().isEmpty())
					setSuggestion("mod_code             ");
				else
					setSuggestion(null);
			}
		};
		guistate.put("text:imput_mod_code", imput_mod_code);
		imput_mod_code.setMaxStringLength(32767);
		this.children.add(this.imput_mod_code);
		this.addButton(new Button(this.guiLeft + 4, this.guiTop + 76, 45, 20, new StringTextComponent("woah"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new ModmenuGui.ButtonPressedMessage(3, x, y, z));
				ModmenuGui.handleButtonAction(entity, 3, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 20, this.guiTop + 98, 90, 20, new StringTextComponent("creative_mode"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new ModmenuGui.ButtonPressedMessage(4, x, y, z));
				ModmenuGui.handleButtonAction(entity, 4, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 19, this.guiTop + 121, 90, 20, new StringTextComponent("survival_mode"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new ModmenuGui.ButtonPressedMessage(5, x, y, z));
				ModmenuGui.handleButtonAction(entity, 5, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 176, this.guiTop + 5, 80, 20, new StringTextComponent("kuula_p�iv�"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new ModmenuGui.ButtonPressedMessage(6, x, y, z));
				ModmenuGui.handleButtonAction(entity, 6, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 72, this.guiTop + 51, 40, 20, new StringTextComponent("day"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new ModmenuGui.ButtonPressedMessage(7, x, y, z));
				ModmenuGui.handleButtonAction(entity, 7, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 145, this.guiTop + 28, 95, 20, new StringTextComponent("keep_inventory on"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new ModmenuGui.ButtonPressedMessage(8, x, y, z));
				ModmenuGui.handleButtonAction(entity, 8, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 230, this.guiTop + 165, 60, 20, new StringTextComponent("more..."), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new ModmenuGui.ButtonPressedMessage(9, x, y, z));
				ModmenuGui.handleButtonAction(entity, 9, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 244, this.guiTop + 28, 40, 20, new StringTextComponent("off"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new ModmenuGui.ButtonPressedMessage(10, x, y, z));
				ModmenuGui.handleButtonAction(entity, 10, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 6, this.guiTop + 168, 45, 20, new StringTextComponent("back"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new ModmenuGui.ButtonPressedMessage(11, x, y, z));
				ModmenuGui.handleButtonAction(entity, 11, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 163, this.guiTop + 52, 100, 20, new StringTextComponent("bad_effects off"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new ModmenuGui.ButtonPressedMessage(12, x, y, z));
				ModmenuGui.handleButtonAction(entity, 12, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 151, this.guiTop + 75, 65, 20, new StringTextComponent("kill_all"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new ModmenuGui.ButtonPressedMessage(13, x, y, z));
				ModmenuGui.handleButtonAction(entity, 13, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 219, this.guiTop + 75, 60, 20, new StringTextComponent("players only"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new ModmenuGui.ButtonPressedMessage(14, x, y, z));
				ModmenuGui.handleButtonAction(entity, 14, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 151, this.guiTop + 98, 130, 20, new StringTextComponent("fix killstreak music"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new ModmenuGui.ButtonPressedMessage(15, x, y, z));
				ModmenuGui.handleButtonAction(entity, 15, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 160, this.guiTop + 121, 120, 20, new StringTextComponent("spawn random entity"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new ModmenuGui.ButtonPressedMessage(16, x, y, z));
				ModmenuGui.handleButtonAction(entity, 16, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 3, this.guiTop + 143, 80, 20, new StringTextComponent("no cooldown"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new ModmenuGui.ButtonPressedMessage(17, x, y, z));
				ModmenuGui.handleButtonAction(entity, 17, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 120, this.guiTop + 143, 70, 20, new StringTextComponent("+100 hits"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new ModmenuGui.ButtonPressedMessage(18, x, y, z));
				ModmenuGui.handleButtonAction(entity, 18, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 199, this.guiTop + 143, 70, 20, new StringTextComponent("+50 kills"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new ModmenuGui.ButtonPressedMessage(19, x, y, z));
				ModmenuGui.handleButtonAction(entity, 19, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 93, this.guiTop + 74, 50, 20, new StringTextComponent("spawn"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new ModmenuGui.ButtonPressedMessage(20, x, y, z));
				ModmenuGui.handleButtonAction(entity, 20, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 309, this.guiTop + 81, 30, 20, new StringTextComponent(">"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new ModmenuGui.ButtonPressedMessage(21, x, y, z));
				ModmenuGui.handleButtonAction(entity, 21, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 182, this.guiTop + 166, 40, 20, new StringTextComponent("set"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new ModmenuGui.ButtonPressedMessage(22, x, y, z));
				ModmenuGui.handleButtonAction(entity, 22, x, y, z);
			}
		}));
	}
}

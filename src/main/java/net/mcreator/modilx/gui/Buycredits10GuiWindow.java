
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
public class Buycredits10GuiWindow extends ContainerScreen<Buycredits10Gui.GuiContainerMod> {
	private World world;
	private int x, y, z;
	private PlayerEntity entity;
	private final static HashMap guistate = Buycredits10Gui.guistate;
	TextFieldWidget sala_sana;

	public Buycredits10GuiWindow(Buycredits10Gui.GuiContainerMod container, PlayerInventory inventory, ITextComponent text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.xSize = 166;
		this.ySize = 100;
	}

	private static final ResourceLocation texture = new ResourceLocation("mod_ilx:textures/buycredits_10.png");

	@Override
	public void render(MatrixStack ms, int mouseX, int mouseY, float partialTicks) {
		this.renderBackground(ms);
		super.render(ms, mouseX, mouseY, partialTicks);
		this.renderHoveredTooltip(ms, mouseX, mouseY);
		sala_sana.render(ms, mouseX, mouseY, partialTicks);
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
		if (sala_sana.isFocused())
			return sala_sana.keyPressed(key, b, c);
		return super.keyPressed(key, b, c);
	}

	@Override
	public void tick() {
		super.tick();
		sala_sana.tick();
	}

	@Override
	protected void drawGuiContainerForegroundLayer(MatrixStack ms, int mouseX, int mouseY) {
		this.font.drawString(ms, "laita salasana", 41, 15, -12829636);
		this.font.drawString(ms, "" + (int) ((entity.getCapability(ModIlxModVariables.PLAYER_VARIABLES_CAPABILITY, null)
				.orElse(new ModIlxModVariables.PlayerVariables())).credits) + "", 57, 59, -12829636);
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
		this.addButton(new Button(this.guiLeft + 58, this.guiTop + 73, 40, 20, new StringTextComponent("buy"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new Buycredits10Gui.ButtonPressedMessage(0, x, y, z));
				Buycredits10Gui.handleButtonAction(entity, 0, x, y, z);
			}
		}));
		sala_sana = new TextFieldWidget(this.font, this.guiLeft + 21, this.guiTop + 37, 120, 20, new StringTextComponent("enter PIN")) {
			{
				setSuggestion("enter PIN");
			}

			@Override
			public void writeText(String text) {
				super.writeText(text);
				if (getText().isEmpty())
					setSuggestion("enter PIN");
				else
					setSuggestion(null);
			}

			@Override
			public void setCursorPosition(int pos) {
				super.setCursorPosition(pos);
				if (getText().isEmpty())
					setSuggestion("enter PIN");
				else
					setSuggestion(null);
			}
		};
		guistate.put("text:sala_sana", sala_sana);
		sala_sana.setMaxStringLength(32767);
		this.children.add(this.sala_sana);
	}
}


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
import net.minecraft.client.gui.screen.inventory.ContainerScreen;
import net.minecraft.client.Minecraft;

import net.mcreator.modilx.ModIlxMod;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.matrix.MatrixStack;

@OnlyIn(Dist.CLIENT)
public class Sellingqui1GuiWindow extends ContainerScreen<Sellingqui1Gui.GuiContainerMod> {
	private World world;
	private int x, y, z;
	private PlayerEntity entity;
	private final static HashMap guistate = Sellingqui1Gui.guistate;

	public Sellingqui1GuiWindow(Sellingqui1Gui.GuiContainerMod container, PlayerInventory inventory, ITextComponent text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.xSize = 212;
		this.ySize = 166;
	}

	private static final ResourceLocation texture = new ResourceLocation("mod_ilx:textures/sellingqui_1.png");

	@Override
	public void render(MatrixStack ms, int mouseX, int mouseY, float partialTicks) {
		this.renderBackground(ms);
		super.render(ms, mouseX, mouseY, partialTicks);
		this.renderHoveredTooltip(ms, mouseX, mouseY);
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

		Minecraft.getInstance().getTextureManager().bindTexture(new ResourceLocation("mod_ilx:textures/erytreyh.png"));
		this.blit(ms, this.guiLeft + 44, this.guiTop + 6, 0, 0, 16, 16, 16, 16);

		Minecraft.getInstance().getTextureManager().bindTexture(new ResourceLocation("mod_ilx:textures/erytreyh.png"));
		this.blit(ms, this.guiLeft + 44, this.guiTop + 26, 0, 0, 16, 16, 16, 16);

		Minecraft.getInstance().getTextureManager().bindTexture(new ResourceLocation("mod_ilx:textures/erytreyh.png"));
		this.blit(ms, this.guiLeft + 44, this.guiTop + 44, 0, 0, 16, 16, 16, 16);

		Minecraft.getInstance().getTextureManager().bindTexture(new ResourceLocation("mod_ilx:textures/erytreyh.png"));
		this.blit(ms, this.guiLeft + 44, this.guiTop + 63, 0, 0, 16, 16, 16, 16);

		Minecraft.getInstance().getTextureManager().bindTexture(new ResourceLocation("mod_ilx:textures/fdgth.png"));
		this.blit(ms, this.guiLeft + 4, this.guiTop + 24, 0, 0, 16, 16, 16, 16);

		Minecraft.getInstance().getTextureManager().bindTexture(new ResourceLocation("mod_ilx:textures/fhgfh.png"));
		this.blit(ms, this.guiLeft + 4, this.guiTop + 5, 0, 0, 16, 16, 16, 16);

		Minecraft.getInstance().getTextureManager().bindTexture(new ResourceLocation("mod_ilx:textures/fghfghg.png"));
		this.blit(ms, this.guiLeft + 4, this.guiTop + 43, 0, 0, 16, 16, 16, 16);

		Minecraft.getInstance().getTextureManager().bindTexture(new ResourceLocation("mod_ilx:textures/retret.png"));
		this.blit(ms, this.guiLeft + 4, this.guiTop + 63, 0, 0, 16, 16, 16, 16);

		RenderSystem.disableBlend();
	}

	@Override
	public boolean keyPressed(int key, int b, int c) {
		if (key == 256) {
			this.minecraft.player.closeScreen();
			return true;
		}
		return super.keyPressed(key, b, c);
	}

	@Override
	public void tick() {
		super.tick();
	}

	@Override
	protected void drawGuiContainerForegroundLayer(MatrixStack ms, int mouseX, int mouseY) {
		this.font.drawString(ms, "50 000", 83, 28, -12829636);
		this.font.drawString(ms, "1 000", 83, 8, -12829636);
		this.font.drawString(ms, "100", 83, 46, -12829636);
		this.font.drawString(ms, "110", 102, 65, -12829636);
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
		this.addButton(new Button(this.guiLeft + 126, this.guiTop + 32, 45, 20, new StringTextComponent("sell"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new Sellingqui1Gui.ButtonPressedMessage(0, x, y, z));
				Sellingqui1Gui.handleButtonAction(entity, 0, x, y, z);
			}
		}));
	}
}

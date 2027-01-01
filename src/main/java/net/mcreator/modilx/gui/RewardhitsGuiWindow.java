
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
public class RewardhitsGuiWindow extends ContainerScreen<RewardhitsGui.GuiContainerMod> {
	private World world;
	private int x, y, z;
	private PlayerEntity entity;
	private final static HashMap guistate = RewardhitsGui.guistate;

	public RewardhitsGuiWindow(RewardhitsGui.GuiContainerMod container, PlayerInventory inventory, ITextComponent text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.xSize = 264;
		this.ySize = 170;
	}

	private static final ResourceLocation texture = new ResourceLocation("mod_ilx:textures/rewardhits.png");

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
		this.font.drawString(ms, "1000", 59, 66, -12829636);
		this.font.drawString(ms, "1500", 147, 14, -12829636);
		this.font.drawString(ms, "2000", 148, 40, -12829636);
		this.font.drawString(ms, "250", 61, 39, -12829636);
		this.font.drawString(ms, "50", 64, 13, -12829636);
		this.font.drawString(ms, "2500", 150, 63, -12829636);
		this.font.drawString(ms, "3000", 225, 11, -12829636);
		this.font.drawString(ms, "4000", 228, 65, -12829636);
		this.font.drawString(ms, "3500", 238, 40, -12829636);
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
		this.addButton(new Button(this.guiLeft + 3, this.guiTop + 60, 50, 20, new StringTextComponent("flash"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new RewardhitsGui.ButtonPressedMessage(0, x, y, z));
				RewardhitsGui.handleButtonAction(entity, 0, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 6, this.guiTop + 35, 45, 20, new StringTextComponent("dice"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new RewardhitsGui.ButtonPressedMessage(1, x, y, z));
				RewardhitsGui.handleButtonAction(entity, 1, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 94, this.guiTop + 9, 45, 20, new StringTextComponent("stun"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new RewardhitsGui.ButtonPressedMessage(2, x, y, z));
				RewardhitsGui.handleButtonAction(entity, 2, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 3, this.guiTop + 9, 55, 20, new StringTextComponent("magnet"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new RewardhitsGui.ButtonPressedMessage(3, x, y, z));
				RewardhitsGui.handleButtonAction(entity, 3, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 98, this.guiTop + 35, 40, 20, new StringTextComponent("RNG"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new RewardhitsGui.ButtonPressedMessage(4, x, y, z));
				RewardhitsGui.handleButtonAction(entity, 4, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 88, this.guiTop + 60, 60, 20, new StringTextComponent("swapper"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new RewardhitsGui.ButtonPressedMessage(5, x, y, z));
				RewardhitsGui.handleButtonAction(entity, 5, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 274, this.guiTop + 66, 30, 20, new StringTextComponent(">"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new RewardhitsGui.ButtonPressedMessage(6, x, y, z));
				RewardhitsGui.handleButtonAction(entity, 6, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 178, this.guiTop + 9, 45, 20, new StringTextComponent("slow"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new RewardhitsGui.ButtonPressedMessage(7, x, y, z));
				RewardhitsGui.handleButtonAction(entity, 7, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 180, this.guiTop + 60, 45, 20, new StringTextComponent("stop"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new RewardhitsGui.ButtonPressedMessage(8, x, y, z));
				RewardhitsGui.handleButtonAction(entity, 8, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 170, this.guiTop + 36, 65, 20, new StringTextComponent("up or down"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new RewardhitsGui.ButtonPressedMessage(9, x, y, z));
				RewardhitsGui.handleButtonAction(entity, 9, x, y, z);
			}
		}));
	}
}

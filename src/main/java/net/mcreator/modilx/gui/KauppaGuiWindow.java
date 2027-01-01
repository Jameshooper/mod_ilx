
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
public class KauppaGuiWindow extends ContainerScreen<KauppaGui.GuiContainerMod> {
	private World world;
	private int x, y, z;
	private PlayerEntity entity;
	private final static HashMap guistate = KauppaGui.guistate;

	public KauppaGuiWindow(KauppaGui.GuiContainerMod container, PlayerInventory inventory, ITextComponent text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.xSize = 341;
		this.ySize = 210;
	}

	private static final ResourceLocation texture = new ResourceLocation("mod_ilx:textures/kauppa.png");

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

		Minecraft.getInstance().getTextureManager().bindTexture(new ResourceLocation("mod_ilx:textures/fgthhth.png"));
		this.blit(ms, this.guiLeft + 123, this.guiTop + 28, 0, 0, 16, 16, 16, 16);

		Minecraft.getInstance().getTextureManager().bindTexture(new ResourceLocation("mod_ilx:textures/hgf.png"));
		this.blit(ms, this.guiLeft + 212, this.guiTop + 25, 0, 0, 16, 16, 16, 16);

		Minecraft.getInstance().getTextureManager().bindTexture(new ResourceLocation("mod_ilx:textures/fdgfdghy.png"));
		this.blit(ms, this.guiLeft + 223, this.guiTop + 50, 0, 0, 16, 16, 16, 16);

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
		this.font.drawString(ms, "uranus", 125, 54, -12829636);
		this.font.drawString(ms, "solar", 123, 75, -12829636);
		this.font.drawString(ms, "tomato", 122, 82, -12829636);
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
		this.addButton(new Button(this.guiLeft + 63, this.guiTop + 27, 40, 20, new StringTextComponent("50$"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new KauppaGui.ButtonPressedMessage(0, x, y, z));
				KauppaGui.handleButtonAction(entity, 0, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 58, this.guiTop + 51, 45, 20, new StringTextComponent("5k$"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new KauppaGui.ButtonPressedMessage(1, x, y, z));
				KauppaGui.handleButtonAction(entity, 1, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 58, this.guiTop + 77, 45, 20, new StringTextComponent("10k$"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new KauppaGui.ButtonPressedMessage(2, x, y, z));
				KauppaGui.handleButtonAction(entity, 2, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 155, this.guiTop + 24, 35, 20, new StringTextComponent("5$"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new KauppaGui.ButtonPressedMessage(3, x, y, z));
				KauppaGui.handleButtonAction(entity, 3, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 155, this.guiTop + 48, 45, 20, new StringTextComponent("1k$"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new KauppaGui.ButtonPressedMessage(4, x, y, z));
				KauppaGui.handleButtonAction(entity, 4, x, y, z);
			}
		}));
	}
}

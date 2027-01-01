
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

import net.mcreator.modilx.procedures.GameruuulProcedure;
import net.mcreator.modilx.ModIlxModVariables;
import net.mcreator.modilx.ModIlxMod;

import java.util.stream.Stream;
import java.util.Map;
import java.util.HashMap;
import java.util.AbstractMap;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.matrix.MatrixStack;

@OnlyIn(Dist.CLIENT)
public class Modmenu2GuiWindow extends ContainerScreen<Modmenu2Gui.GuiContainerMod> {
	private World world;
	private int x, y, z;
	private PlayerEntity entity;
	private final static HashMap guistate = Modmenu2Gui.guistate;

	public Modmenu2GuiWindow(Modmenu2Gui.GuiContainerMod container, PlayerInventory inventory, ITextComponent text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.xSize = 298;
		this.ySize = 193;
	}

	private static final ResourceLocation texture = new ResourceLocation("mod_ilx:textures/modmenu_2.png");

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
		this.font.drawString(ms, "" + (ModIlxModVariables.WorldVariables.get(world).joul) + "", 303, 13, -1);
		this.font.drawString(ms, "joulu:", 304, 3, -1);
		this.font.drawString(ms, "This block is located at " + x + " " + y + " and " + z + ".", -63, 198, -1);
		if (GameruuulProcedure.executeProcedure(Stream.of(new AbstractMap.SimpleEntry<>("world", world)).collect(HashMap::new,
				(_m, _e) -> _m.put(_e.getKey(), _e.getValue()), Map::putAll)))
			this.font.drawString(ms, "true", 179, 10, -12829636);
		this.font.drawString(ms, "from ground", 183, 35, -12829636);
		this.font.drawString(ms, "" + ((entity.getCapability(ModIlxModVariables.PLAYER_VARIABLES_CAPABILITY, null)
				.orElse(new ModIlxModVariables.PlayerVariables())).killnearbyentitities) + "", 182, 58, -12829636);
		this.font.drawString(ms, "never", 68, 84, -12829636);
		this.font.drawString(ms, "not working, yet...", 195, 85, -65536);
		this.font.drawString(ms, "only in sr", 185, 132, -12829636);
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
		this.addButton(new Button(this.guiLeft + 230, this.guiTop + 165, 60, 20, new StringTextComponent("more..."), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new Modmenu2Gui.ButtonPressedMessage(0, x, y, z));
				Modmenu2Gui.handleButtonAction(entity, 0, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 6, this.guiTop + 168, 45, 20, new StringTextComponent("back"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new Modmenu2Gui.ButtonPressedMessage(1, x, y, z));
				Modmenu2Gui.handleButtonAction(entity, 1, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 97, this.guiTop + 6, 80, 20, new StringTextComponent("can steal kills"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new Modmenu2Gui.ButtonPressedMessage(2, x, y, z));
				Modmenu2Gui.handleButtonAction(entity, 2, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 97, this.guiTop + 29, 85, 20, new StringTextComponent("remove items"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new Modmenu2Gui.ButtonPressedMessage(3, x, y, z));
				Modmenu2Gui.handleButtonAction(entity, 3, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 97, this.guiTop + 54, 80, 20, new StringTextComponent("kill nearby"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new Modmenu2Gui.ButtonPressedMessage(4, x, y, z));
				Modmenu2Gui.handleButtonAction(entity, 4, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 97, this.guiTop + 79, 95, 20, new StringTextComponent("no bad effects"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new Modmenu2Gui.ButtonPressedMessage(5, x, y, z));
				Modmenu2Gui.handleButtonAction(entity, 5, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 97, this.guiTop + 102, 80, 20, new StringTextComponent("psyco alert"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new Modmenu2Gui.ButtonPressedMessage(6, x, y, z));
				Modmenu2Gui.handleButtonAction(entity, 6, x, y, z);
			}
		}));
		this.addButton(new Button(this.guiLeft + 98, this.guiTop + 128, 85, 20, new StringTextComponent("more players"), e -> {
			if (true) {
				ModIlxMod.PACKET_HANDLER.sendToServer(new Modmenu2Gui.ButtonPressedMessage(7, x, y, z));
				Modmenu2Gui.handleButtonAction(entity, 7, x, y, z);
			}
		}));
	}
}

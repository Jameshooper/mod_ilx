package net.mcreator.modilx.network;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.Identifier;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.chat.Component;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.core.SectionPos;

import net.mcreator.modilx.procedures.*;
import net.mcreator.modilx.ModIlxMod;

@EventBusSubscriber
public record Modmenu2ButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {
	public static final Type<Modmenu2ButtonMessage> TYPE = new Type<>(Identifier.fromNamespaceAndPath(ModIlxMod.MODID, "modmenu_2_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, Modmenu2ButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, Modmenu2ButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new Modmenu2ButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));

	@Override
	public Type<Modmenu2ButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final Modmenu2ButtonMessage message, final IPayloadContext context) {
		if (context.flow() == PacketFlow.SERVERBOUND) {
			context.enqueueWork(() -> handleButtonAction(context.player(), message.buttonID, message.x, message.y, message.z)).exceptionally(e -> {
				context.connection().disconnect(Component.literal(e.getMessage()));
				return null;
			});
		}
	}

	public static void handleButtonAction(Player entity, int buttonID, int x, int y, int z) {
		Level world = entity.level();
		// security measure to prevent arbitrary chunk generation
		if (!world.getChunkSource().hasChunk(SectionPos.blockToSectionCoord(x), SectionPos.blockToSectionCoord(z)))
			return;
		if (buttonID == 1) {

			OhbackProcedure.execute(entity);
		}
		if (buttonID == 2) {

			GameruuulProcedure.execute(world);
		}
		if (buttonID == 3) {

			ItemremoverProcedure.execute(world, x, y, z);
		}
		if (buttonID == 4) {

			KillsnearProcedure.execute(entity);
		}
		if (buttonID == 6) {

			PsycoaleeeeeeeeeeeeertProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 7) {

			MoreplayersProcedure.execute(world, x, y, z);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		ModIlxMod.addNetworkMessage(Modmenu2ButtonMessage.TYPE, Modmenu2ButtonMessage.STREAM_CODEC, Modmenu2ButtonMessage::handleData);
	}
}
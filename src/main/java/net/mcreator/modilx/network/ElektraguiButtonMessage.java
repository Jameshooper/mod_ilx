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

import net.mcreator.modilx.procedures.Elektroproko3Procedure;
import net.mcreator.modilx.procedures.Elektroproko2Procedure;
import net.mcreator.modilx.procedures.ElektraprokoProcedure;
import net.mcreator.modilx.ModIlxMod;

@EventBusSubscriber
public record ElektraguiButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {
	public static final Type<ElektraguiButtonMessage> TYPE = new Type<>(Identifier.fromNamespaceAndPath(ModIlxMod.MODID, "elektragui_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, ElektraguiButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, ElektraguiButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new ElektraguiButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));

	@Override
	public Type<ElektraguiButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final ElektraguiButtonMessage message, final IPayloadContext context) {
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
		if (buttonID == 0) {

			ElektraprokoProcedure.execute(entity);
		}
		if (buttonID == 1) {

			Elektroproko2Procedure.execute(entity);
		}
		if (buttonID == 2) {

			Elektroproko3Procedure.execute(entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		ModIlxMod.addNetworkMessage(ElektraguiButtonMessage.TYPE, ElektraguiButtonMessage.STREAM_CODEC, ElektraguiButtonMessage::handleData);
	}
}
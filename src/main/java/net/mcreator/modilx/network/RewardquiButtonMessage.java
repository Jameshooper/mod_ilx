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
public record RewardquiButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {
	public static final Type<RewardquiButtonMessage> TYPE = new Type<>(Identifier.fromNamespaceAndPath(ModIlxMod.MODID, "rewardqui_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, RewardquiButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, RewardquiButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new RewardquiButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));

	@Override
	public Type<RewardquiButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final RewardquiButtonMessage message, final IPayloadContext context) {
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

			Badge1Procedure.execute(entity);
		}
		if (buttonID == 1) {

			Badge2Procedure.execute(entity);
		}
		if (buttonID == 2) {

			Badge3Procedure.execute(entity);
		}
		if (buttonID == 3) {

			Badge4Procedure.execute(entity);
		}
		if (buttonID == 4) {

			Badge5Procedure.execute(entity);
		}
		if (buttonID == 5) {

			Badge6Procedure.execute(entity);
		}
		if (buttonID == 6) {

			Badge7Procedure.execute(entity);
		}
		if (buttonID == 7) {

			Badge8Procedure.execute(entity);
		}
		if (buttonID == 8) {

			Badge9Procedure.execute(entity);
		}
		if (buttonID == 9) {

			NextquiProcedure.execute(world, x, y, z, entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		ModIlxMod.addNetworkMessage(RewardquiButtonMessage.TYPE, RewardquiButtonMessage.STREAM_CODEC, RewardquiButtonMessage::handleData);
	}
}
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
public record RewardhitsButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {
	public static final Type<RewardhitsButtonMessage> TYPE = new Type<>(Identifier.fromNamespaceAndPath(ModIlxMod.MODID, "rewardhits_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, RewardhitsButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, RewardhitsButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new RewardhitsButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));

	@Override
	public Type<RewardhitsButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final RewardhitsButtonMessage message, final IPayloadContext context) {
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

			Onhits1000Procedure.execute(entity);
		}
		if (buttonID == 1) {

			Onhits250Procedure.execute(entity);
		}
		if (buttonID == 2) {

			Onhit1500Procedure.execute(entity);
		}
		if (buttonID == 3) {

			Onhit50Procedure.execute(entity);
		}
		if (buttonID == 4) {

			Onhit2000Procedure.execute(entity);
		}
		if (buttonID == 5) {

			Onhit2500Procedure.execute(entity);
		}
		if (buttonID == 6) {

			Nextqui2Procedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 7) {

			Onhit3000Procedure.execute(entity);
		}
		if (buttonID == 8) {

			Onhit4000Procedure.execute(entity);
		}
		if (buttonID == 9) {

			Onhit3500Procedure.execute(entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		ModIlxMod.addNetworkMessage(RewardhitsButtonMessage.TYPE, RewardhitsButtonMessage.STREAM_CODEC, RewardhitsButtonMessage::handleData);
	}
}
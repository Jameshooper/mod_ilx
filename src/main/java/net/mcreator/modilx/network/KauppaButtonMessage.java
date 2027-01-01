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

import net.mcreator.modilx.procedures.KauppauranusprProcedure;
import net.mcreator.modilx.procedures.KauppatomatoprProcedure;
import net.mcreator.modilx.procedures.KauppaskreprokotureProcedure;
import net.mcreator.modilx.procedures.KauppapettiruokaProcedure;
import net.mcreator.modilx.procedures.KaupajutuProcedure;
import net.mcreator.modilx.ModIlxMod;

@EventBusSubscriber
public record KauppaButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {
	public static final Type<KauppaButtonMessage> TYPE = new Type<>(Identifier.fromNamespaceAndPath(ModIlxMod.MODID, "kauppa_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, KauppaButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, KauppaButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new KauppaButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));

	@Override
	public Type<KauppaButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final KauppaButtonMessage message, final IPayloadContext context) {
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

			KauppaskreprokotureProcedure.execute(entity);
		}
		if (buttonID == 1) {

			KauppauranusprProcedure.execute(entity);
		}
		if (buttonID == 2) {

			KauppatomatoprProcedure.execute(entity);
		}
		if (buttonID == 3) {

			KauppapettiruokaProcedure.execute(entity);
		}
		if (buttonID == 4) {

			KaupajutuProcedure.execute(entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		ModIlxMod.addNetworkMessage(KauppaButtonMessage.TYPE, KauppaButtonMessage.STREAM_CODEC, KauppaButtonMessage::handleData);
	}
}
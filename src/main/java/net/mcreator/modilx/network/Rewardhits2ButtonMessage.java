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
public record Rewardhits2ButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {
	public static final Type<Rewardhits2ButtonMessage> TYPE = new Type<>(Identifier.fromNamespaceAndPath(ModIlxMod.MODID, "rewardhits_2_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, Rewardhits2ButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, Rewardhits2ButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new Rewardhits2ButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));

	@Override
	public Type<Rewardhits2ButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final Rewardhits2ButtonMessage message, final IPayloadContext context) {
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

			Onhit8000Procedure.execute(entity);
		}
		if (buttonID == 1) {

			Onhit10000Procedure.execute(entity);
		}
		if (buttonID == 2) {

			Onhit7000Procedure.execute(entity);
		}
		if (buttonID == 3) {

			Onhit6500Procedure.execute(entity);
		}
		if (buttonID == 4) {

			Onhit4500Procedure.execute(entity);
		}
		if (buttonID == 5) {

			Onhit5000Procedure.execute(entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		ModIlxMod.addNetworkMessage(Rewardhits2ButtonMessage.TYPE, Rewardhits2ButtonMessage.STREAM_CODEC, Rewardhits2ButtonMessage::handleData);
	}
}
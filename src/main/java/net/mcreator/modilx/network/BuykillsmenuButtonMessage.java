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

import net.mcreator.modilx.procedures.OhbackProcedure;
import net.mcreator.modilx.procedures.Buy50killahdusProcedure;
import net.mcreator.modilx.procedures.Buy1killahdusProcedure;
import net.mcreator.modilx.procedures.Buy10killahdusProcedure;
import net.mcreator.modilx.procedures.Buy100killsahdusProcedure;
import net.mcreator.modilx.ModIlxMod;

@EventBusSubscriber
public record BuykillsmenuButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {
	public static final Type<BuykillsmenuButtonMessage> TYPE = new Type<>(Identifier.fromNamespaceAndPath(ModIlxMod.MODID, "buykillsmenu_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, BuykillsmenuButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, BuykillsmenuButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new BuykillsmenuButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));

	@Override
	public Type<BuykillsmenuButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final BuykillsmenuButtonMessage message, final IPayloadContext context) {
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

			OhbackProcedure.execute(entity);
		}
		if (buttonID == 1) {

			Buy50killahdusProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 2) {

			Buy100killsahdusProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 3) {

			Buy1killahdusProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 4) {

			Buy10killahdusProcedure.execute(world, x, y, z, entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		ModIlxMod.addNetworkMessage(BuykillsmenuButtonMessage.TYPE, BuykillsmenuButtonMessage.STREAM_CODEC, BuykillsmenuButtonMessage::handleData);
	}
}
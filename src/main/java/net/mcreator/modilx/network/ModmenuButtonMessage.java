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
public record ModmenuButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {
	public static final Type<ModmenuButtonMessage> TYPE = new Type<>(Identifier.fromNamespaceAndPath(ModIlxMod.MODID, "modmenu_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, ModmenuButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, ModmenuButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new ModmenuButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));

	@Override
	public Type<ModmenuButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final ModmenuButtonMessage message, final IPayloadContext context) {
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

			Modmenu1zombieProcedure.execute(world, x, y, z);
		}
		if (buttonID == 1) {

			NighhtProcedure.execute(world);
		}
		if (buttonID == 2) {

			GivestrbkckProcedure.execute(entity);
		}
		if (buttonID == 3) {

			WoahRightClickedInAirProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 4) {

			CreativeyrProcedure.execute(entity);
		}
		if (buttonID == 5) {

			SurvivoryrProcedure.execute(entity);
		}
		if (buttonID == 6) {

			OivoieitaasProcedure.execute(entity);
		}
		if (buttonID == 7) {

			DdayProcedure.execute(world);
		}
		if (buttonID == 8) {

			KeepingyesProcedure.execute(world);
		}
		if (buttonID == 10) {

			KeepnotProcedure.execute(world);
		}
		if (buttonID == 11) {

			OhbackProcedure.execute(entity);
		}
		if (buttonID == 12) {

			NobadeffProcedure.execute(entity);
		}
		if (buttonID == 13) {

			XRightClickedInAirProcedure.execute(world, x, y, z);
		}
		if (buttonID == 14) {

			KillalllolProcedure.execute(world);
		}
		if (buttonID == 15) {

			FixkillstreakProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 16) {

			SpawnrandomentityProcedure.execute(world, x, y, z);
		}
		if (buttonID == 17) {

			NocooldownProcedure.execute(entity);
		}
		if (buttonID == 18) {

			Plus100Procedure.execute(entity);
		}
		if (buttonID == 19) {

			Plus50Procedure.execute(entity);
		}
		if (buttonID == 20) {

			TothespawnProcedure.execute(world, entity);
		}
		if (buttonID == 21) {

			ModnextProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 22) {

			SetmodcodeProcedure.execute(entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		ModIlxMod.addNetworkMessage(ModmenuButtonMessage.TYPE, ModmenuButtonMessage.STREAM_CODEC, ModmenuButtonMessage::handleData);
	}
}
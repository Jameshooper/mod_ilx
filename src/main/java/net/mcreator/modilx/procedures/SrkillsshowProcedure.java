package net.mcreator.modilx.procedures;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModMobEffects;

import javax.annotation.Nullable;

@EventBusSubscriber
public class SrkillsshowProcedure {
	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		execute(event, event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getEntity());
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		execute(null, world, x, y, z, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (world.getBiome(BlockPos.containing(x, y, z)).is(Identifier.parse("mod_ilx:slaproyalebiome"))) {
			if (entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(ModIlxModMobEffects.SLAPROYALEIN)) {
				if (entity instanceof LivingEntity _livEnt2 && _livEnt2.hasEffect(ModIlxModMobEffects.SRKILLS)) {
					if (entity instanceof ServerPlayer _player)
						_player.sendSystemMessage(
								Component.literal(
										(new java.text.DecimalFormat("##.##").format(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.SRKILLS) ? _livEnt.getEffect(ModIlxModMobEffects.SRKILLS).getAmplifier() : 0))),
								true);
				} else {
					if (entity instanceof ServerPlayer _player)
						_player.sendSystemMessage(Component.literal("0"), true);
				}
			}
		}
	}
}
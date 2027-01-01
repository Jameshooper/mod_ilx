package net.mcreator.modilx.procedures;

import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.modilx.init.ModIlxModItems;

import javax.annotation.Nullable;

@EventBusSubscriber
public class AnimalclonerabilityProcedure {
	@SubscribeEvent
	public static void onRightClickEntity(PlayerInteractEvent.EntityInteract event) {
		if (event.getHand() != InteractionHand.MAIN_HAND)
			return;
		execute(event, event.getLevel(), event.getTarget(), event.getEntity());
		if (event.isCanceled() && event.getLevel().isClientSide())
			event.setCancellationResult(InteractionResult.CONSUME);
	}

	public static void execute(LevelAccessor world, Entity entity, Entity sourceentity) {
		execute(null, world, entity, sourceentity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity, Entity sourceentity) {
		if (entity == null || sourceentity == null)
			return;
		if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.ANIMALCLONERITEM.get()) {
			if (!(entity instanceof Player || entity instanceof ServerPlayer)) {
				if (entity instanceof Animal) {
					if (world instanceof ServerLevel _level) {
						(sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).hurtAndBreak(1, _level, null, _stkprov -> {
						});
					}
					if (entity != null && world instanceof net.minecraft.server.level.ServerLevel _sl && !(entity instanceof net.minecraft.world.entity.player.Player)) {
						net.minecraft.world.entity.Entity clone = entity.getType().create(_sl, net.minecraft.world.entity.EntitySpawnReason.MOB_SUMMONED);
						if (clone != null) {
							net.minecraft.world.level.storage.TagValueOutput out = net.minecraft.world.level.storage.TagValueOutput.createWithContext(net.minecraft.util.ProblemReporter.DISCARDING, _sl.registryAccess());
							entity.saveWithoutId(out);
							net.minecraft.nbt.CompoundTag nbt = out.buildResult();
							nbt.remove("UUID");
							clone.load(net.minecraft.world.level.storage.TagValueInput.create(net.minecraft.util.ProblemReporter.DISCARDING, _sl.registryAccess(), nbt));
							clone.snapTo(entity.getX() + 1, entity.getY(), entity.getZ(), entity.getYRot(), entity.getXRot());
							_sl.addFreshEntity(clone);
						}
					}
				}
			}
		} else if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.MOBCLONERITEM.get()) {
			if (!(entity instanceof Player || entity instanceof ServerPlayer)) {
				if (entity instanceof Mob) {
					if (world instanceof ServerLevel _level) {
						(sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).hurtAndBreak(1, _level, null, _stkprov -> {
						});
					}
					if (entity != null && world instanceof net.minecraft.server.level.ServerLevel _sl && !(entity instanceof net.minecraft.world.entity.player.Player)) {
						net.minecraft.world.entity.Entity clone = entity.getType().create(_sl, net.minecraft.world.entity.EntitySpawnReason.MOB_SUMMONED);
						if (clone != null) {
							net.minecraft.world.level.storage.TagValueOutput out = net.minecraft.world.level.storage.TagValueOutput.createWithContext(net.minecraft.util.ProblemReporter.DISCARDING, _sl.registryAccess());
							entity.saveWithoutId(out);
							net.minecraft.nbt.CompoundTag nbt = out.buildResult();
							nbt.remove("UUID");
							clone.load(net.minecraft.world.level.storage.TagValueInput.create(net.minecraft.util.ProblemReporter.DISCARDING, _sl.registryAccess(), nbt));
							clone.snapTo(entity.getX() + 1, entity.getY(), entity.getZ(), entity.getYRot(), entity.getXRot());
							_sl.addFreshEntity(clone);
						}
					}
				}
			}
		}
	}
}
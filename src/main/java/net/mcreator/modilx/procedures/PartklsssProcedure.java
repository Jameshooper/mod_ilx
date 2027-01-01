package net.mcreator.modilx.procedures;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.clock.WorldClock;
import net.minecraft.world.clock.ServerClockManager;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.Holder;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.AdvancementHolder;

import net.mcreator.modilx.init.ModIlxModParticleTypes;
import net.mcreator.modilx.init.ModIlxModMobEffects;

import javax.annotation.Nullable;

import java.util.Optional;

@EventBusSubscriber
public class PartklsssProcedure {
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
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(ModIlxModMobEffects.KILLS)) {
			if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) > 4
					&& (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) < 10) {
				world.addParticle((SimpleParticleType) (ModIlxModParticleTypes.REDAURA.get()), x, (y + 0.9), z, 0, 0, 0);
				world.addParticle((SimpleParticleType) (ModIlxModParticleTypes.REDAURA.get()), x, (y + 0.4), z, 0, 0, 0);
				world.addParticle((SimpleParticleType) (ModIlxModParticleTypes.REDAURA.get()), x, y, z, 0, 0, 0);
			}
			if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) > 4
					&& (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) < 10) {
				world.addParticle((SimpleParticleType) (ModIlxModParticleTypes.T_4KILLLS.get()), x, (y + 1), z, 0, 0, 0);
			}
			if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) > 9
					&& (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) < 25) {
				if (world instanceof ServerLevel _level)
					_level.sendParticles((SimpleParticleType) (ModIlxModParticleTypes.FLAMESS.get()), x, y, z, 4, 0.4, 0.4, 0.4, 1);
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.FLAME, x, y, z, 5, 2, 2, 2, 0);
			}
			if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) > 25
					&& (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) < 50) {
				if (entity instanceof LivingEntity _livEnt15 && _livEnt15.hasEffect(MobEffects.GLOWING)) {
					if (world instanceof ServerLevel _level)
						_level.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, x, y, z, 12, 2, 2, 2, 0);
					if (world instanceof ServerLevel _level)
						_level.sendParticles(ParticleTypes.SOUL, x, y, z, 8, 2, 2, 2, 0.1);
					if (world instanceof ServerLevel _level)
						_level.sendParticles((SimpleParticleType) (ModIlxModParticleTypes.PARTICLE_25X.get()), x, y, z, 5, 0.4, 0.4, 0.4, 0.2);
				}
			}
			if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) > 49
					&& (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) < 75) {
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.LAVA, x, y, z, 20, 2, 2, 2, 0);
				if (world instanceof ServerLevel _level)
					_level.sendParticles((SimpleParticleType) (ModIlxModParticleTypes.HOTOTOTOT.get()), x, y, z, 5, 0.4, 0.4, 0.4, 0.2);
				if (world instanceof ServerLevel _level) {
					ServerClockManager _clockManager = _level.getServer().clockManager();
					Optional<Holder<WorldClock>> _clock = _level.dimensionType().defaultClock();
					if (_clock.isPresent())
						_clockManager.setTotalTicks(_clock.get(), 6500);
				}
			}
			if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) > 74
					&& (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) < 100) {
				if (world instanceof ServerLevel _level)
					_level.sendParticles((SimpleParticleType) (ModIlxModParticleTypes.S_75555555555.get()), x, y, z, 6, 0.5, 0.5, 0.5, 0.2);
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.PORTAL, x, y, z, 6, 1.8, 1.8, 1.8, 0.6);
				world.addParticle((SimpleParticleType) (ModIlxModParticleTypes.AURAA_75.get()), x, (y + 0.9), z, 0, 0, 0);
				world.addParticle((SimpleParticleType) (ModIlxModParticleTypes.AURAA_75.get()), x, (y + 0.4), z, 0, 0, 0);
				world.addParticle((SimpleParticleType) (ModIlxModParticleTypes.AURAA_75.get()), x, y, z, 0, 0, 0);
			}
			if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) > 99
					&& (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) < 250) {
				if (world instanceof ServerLevel _level)
					_level.sendParticles((SimpleParticleType) (ModIlxModParticleTypes.GOLDENLAYOUT.get()), x, y, z, 8, 0.5, 0.5, 0.5, 0.2);
				if (world instanceof ServerLevel _level)
					_level.sendParticles((SimpleParticleType) (ModIlxModParticleTypes.GOLDEN.get()), x, y, z, 5, 0.5, 0.5, 0.5, 0.2);
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.LANDING_HONEY, x, y, z, 4, 3, 3, 3, 0);
			}
			if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) > 249
					&& (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) < 1000) {
				if (world instanceof ServerLevel _level)
					_level.sendParticles((SimpleParticleType) (ModIlxModParticleTypes.KILLSTREAK_250KILLS_2.get()), x, y, z, 14, 0.5, 1.5, 0.5, 0.2);
				if (world instanceof ServerLevel _level)
					_level.sendParticles((SimpleParticleType) (ModIlxModParticleTypes.KILLSTREAK_250KILLS.get()), x, y, z, 2, 0.5, 1.5, 0.5, 0.2);
				if (!(entity instanceof ServerPlayer _plr40 && _plr40.level() instanceof ServerLevel _serverLevel40
						&& _plr40.getAdvancements().getOrStartProgress(_serverLevel40.getServer().getAdvancements().get(Identifier.parse("mod_ilx:kills_250"))).isDone())) {
					if (entity instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _level) {
						AdvancementHolder _adv = _level.getServer().getAdvancements().get(Identifier.parse("mod_ilx:kills_250"));
						if (_adv != null) {
							AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
							if (!_ap.isDone()) {
								for (String criteria : _ap.getRemainingCriteria())
									_player.getAdvancements().award(_adv, criteria);
							}
						}
					}
				}
			}
			if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) >= 1000 && entity instanceof LivingEntity _livEnt43
					&& _livEnt43.hasEffect(MobEffects.GLOWING)) {
				if (world instanceof ServerLevel _level)
					_level.sendParticles((SimpleParticleType) (ModIlxModParticleTypes.KILLS_1000PARTICLE.get()), x, y, z, 3, 0.5, 2, 0.5, 0.1);
				world.addParticle((SimpleParticleType) (ModIlxModParticleTypes.KILLS_1000WINGS.get()), x, (y + 0.7), z, 0, 0, 0);
			}
		}
	}
}
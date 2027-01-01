package net.mcreator.modilx.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.init.ModIlxModEntities;
import net.mcreator.modilx.entity.*;
import net.mcreator.modilx.ModIlxMod;

import java.util.Comparator;

public class TheflexEntitySwingsItemProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		boolean unoreverseishere = false;
		{
			final Vec3 _center = new Vec3(
					(entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(3)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).getBlockPos().getX()),
					(entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(3)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).getBlockPos().getY()),
					(entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(2)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).getBlockPos().getZ()));
			for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(3 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
				ModIlxMod.queueServerWork(1, () -> {
					if (!(entityiterator == entity)) {
						if (!(entityiterator instanceof Goldenentity1Entity)) {
							if (!(entityiterator instanceof LivingEntity _livEnt5 && _livEnt5.hasEffect(ModIlxModMobEffects.UNOREVERSEPOTION))) {
								if (entityiterator instanceof IngriEntity) {
									if (world instanceof ServerLevel _level) {
										Entity entityToSpawn = ModIlxModEntities.GOLDENINGRI.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
										if (entityToSpawn != null) {
										}
									}
								} else if (entityiterator instanceof OofiesEntity || entityiterator instanceof OhoEntity || entityiterator instanceof KaksnamEntity || entityiterator instanceof NamnamkuulaEntity
										|| entityiterator instanceof Silma3dEntity || entityiterator instanceof TnttykkiEntity || entityiterator instanceof SauleusEntity || entityiterator instanceof NaamapettiEntity
										|| entityiterator instanceof VihaemojiEntity || entityiterator instanceof ProemojiiEntity || entityiterator instanceof PalikkaEntity || entityiterator instanceof KatraEntity
										|| entityiterator instanceof HETAEntity || entityiterator instanceof MuurkanutEntity) {
									if (world instanceof ServerLevel _level) {
										Entity entityToSpawn = ModIlxModEntities.GOLDENENTITY_2.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
										if (entityToSpawn != null) {
										}
									}
								} else {
									if (world instanceof ServerLevel _level) {
										Entity entityToSpawn = ModIlxModEntities.GOLDENENTITY_1.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
										if (entityToSpawn != null) {
										}
									}
								}
								{
									Entity _ent = entityiterator;
									if (_ent.level() instanceof ServerLevel _serverLevel) {
										_ent.hurtServer(_serverLevel, new DamageSource(world.holderOrThrow(DamageTypes.GENERIC)), 500);
									}
								}
								if (entityiterator.isAlive()) {
									{
										Entity _ent = entityiterator;
										if (_ent.level() instanceof ServerLevel _serverLevel) {
											_ent.hurtServer(_serverLevel, new DamageSource(world.holderOrThrow(DamageTypes.FELL_OUT_OF_WORLD)), 500);
										}
									}
								}
								if (!(entityiterator instanceof Player)) {
									if (!entityiterator.level().isClientSide())
										entityiterator.discard();
								}
							}
						}
					}
				});
			}
		}
	}
}
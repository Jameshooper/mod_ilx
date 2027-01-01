package net.mcreator.modilx.procedures;

import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.modilx.init.ModIlxModMobEffects;

public class MegarockRightClickedInAirProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (!(entity.getDisplayName().getString()).equals("timit38")) {
			if (entity.getPersistentData().getBooleanOr("stoned", false)) {
				{
					Entity _ent = entity;
					if (!_ent.level().isClientSide() && _ent.level().getServer() != null) {
						_ent.level().getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null,
								LevelBasedPermissionSet.OWNER, _ent.level().getServer(), _ent), "fill ~1 ~1 ~1 ~-4 ~-4 ~-4 air");
					}
				}
				if (entity instanceof LivingEntity _entity)
					_entity.removeEffect(ModIlxModMobEffects.IMMUNETOMEGAROCK);
				entity.getPersistentData().putBoolean("stoned", false);
			} else {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.IMMUNETOMEGAROCK, 999999999, 1, false, false));
				if (world instanceof ServerLevel _serverworld) {
					StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "megarock"));
					if (template != null) {
						template.placeInWorld(_serverworld, BlockPos.containing(x + 1, y + 1, z + 1), BlockPos.containing(x + 1, y + 1, z + 1), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
								_serverworld.getRandom(), 3);
					}
				}
				entity.getPersistentData().putBoolean("stoned", true);
			}
		} else {
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:aiiooohohoooo")), SoundSource.NEUTRAL, 1, (float) 0.6);
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:aiiooohohoooo")), SoundSource.NEUTRAL, 1, (float) 0.6, false);
				}
			}
			{
				Entity _ent = entity;
				if (_ent.level() instanceof ServerLevel _serverLevel) {
					_ent.hurtServer(_serverLevel, new DamageSource(world.holderOrThrow(DamageTypes.FELL_OUT_OF_WORLD)), 30);
				}
			}
		}
	}
}
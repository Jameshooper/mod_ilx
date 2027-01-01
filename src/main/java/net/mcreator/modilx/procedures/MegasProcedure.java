package net.mcreator.modilx.procedures;

import net.minecraft.world.server.ServerWorld;
import net.minecraft.world.gen.feature.template.Template;
import net.minecraft.world.gen.feature.template.PlacementSettings;
import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.Rotation;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Mirror;
import net.minecraft.potion.EffectInstance;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.potion.ImmunetomegarockPotionEffect;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class MegasProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure Megas!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure Megas!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure Megas!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure Megas!");
			return;
		}
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure Megas!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		Entity entity = (Entity) dependencies.get("entity");
		if (entity.getPersistentData().getBoolean("stoned")) {
			if (Math.random() < 0.00001) {
				if (entity.getPersistentData().getBoolean("stoned")) {
					{
						Entity _ent = entity;
						if (!_ent.world.isRemote && _ent.world.getServer() != null) {
							_ent.world.getServer().getCommandManager().handleCommand(
									_ent.getCommandSource().withFeedbackDisabled().withPermissionLevel(4), "fill ~1 ~1 ~1 ~-4 ~-4 ~-4 air");
						}
					}
					if (entity instanceof LivingEntity) {
						((LivingEntity) entity).removePotionEffect(ImmunetomegarockPotionEffect.potion);
					}
					entity.getPersistentData().putBoolean("stoned", (false));
				} else {
					if (entity instanceof LivingEntity)
						((LivingEntity) entity)
								.addPotionEffect(new EffectInstance(ImmunetomegarockPotionEffect.potion, (int) 999999999, (int) 1, (false), (false)));
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "megarock"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y + 1, z + 1),
									new PlacementSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
					entity.getPersistentData().putBoolean("stoned", (true));
				}
			}
		} else {
			if (Math.random() < 0.0002) {
				if (entity.getPersistentData().getBoolean("stoned")) {
					{
						Entity _ent = entity;
						if (!_ent.world.isRemote && _ent.world.getServer() != null) {
							_ent.world.getServer().getCommandManager().handleCommand(
									_ent.getCommandSource().withFeedbackDisabled().withPermissionLevel(4), "fill ~1 ~1 ~1 ~-4 ~-4 ~-4 air");
						}
					}
					if (entity instanceof LivingEntity) {
						((LivingEntity) entity).removePotionEffect(ImmunetomegarockPotionEffect.potion);
					}
					entity.getPersistentData().putBoolean("stoned", (false));
				} else {
					if (entity instanceof LivingEntity)
						((LivingEntity) entity)
								.addPotionEffect(new EffectInstance(ImmunetomegarockPotionEffect.potion, (int) 999999999, (int) 1, (false), (false)));
					if (world instanceof ServerWorld) {
						Template template = ((ServerWorld) world).getStructureTemplateManager()
								.getTemplateDefaulted(new ResourceLocation("mod_ilx", "megarock"));
						if (template != null) {
							template.func_237144_a_((ServerWorld) world, new BlockPos(x + 1, y + 1, z + 1),
									new PlacementSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setChunk(null).setIgnoreEntities(false),
									((World) world).rand);
						}
					}
					entity.getPersistentData().putBoolean("stoned", (true));
				}
			}
		}
	}
}

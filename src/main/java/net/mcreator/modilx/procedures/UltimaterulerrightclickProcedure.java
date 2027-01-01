package net.mcreator.modilx.procedures;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.gen.Heightmap;
import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.util.math.RayTraceContext;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.DamageSource;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.entity.item.ItemEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.ModIlxMod;

import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Random;
import java.util.Map;
import java.util.List;
import java.util.Comparator;
import java.util.Collections;

public class UltimaterulerrightclickProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure Ultimaterulerrightclick!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure Ultimaterulerrightclick!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure Ultimaterulerrightclick!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure Ultimaterulerrightclick!");
			return;
		}
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure Ultimaterulerrightclick!");
			return;
		}
		if (dependencies.get("itemstack") == null) {
			if (!dependencies.containsKey("itemstack"))
				ModIlxMod.LOGGER.warn("Failed to load dependency itemstack for procedure Ultimaterulerrightclick!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		Entity entity = (Entity) dependencies.get("entity");
		ItemStack itemstack = (ItemStack) dependencies.get("itemstack");
		double X_POS = 0;
		double Z_POS = 0;
		X_POS = (entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
				entity.getEyePosition(1f).add(entity.getLook(1f).x * 3, entity.getLook(1f).y * 3, entity.getLook(1f).z * 3),
				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX());
		Z_POS = (entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
				entity.getEyePosition(1f).add(entity.getLook(1f).x * 5, entity.getLook(1f).y * 5, entity.getLook(1f).z * 5),
				RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ());
		if (world.isAirBlock(new BlockPos(X_POS, y, Z_POS))) {
			{
				Entity _ent = entity;
				_ent.setPositionAndUpdate(X_POS, y, Z_POS);
				if (_ent instanceof ServerPlayerEntity) {
					((ServerPlayerEntity) _ent).connection.setPlayerLocation(X_POS, y, Z_POS, _ent.rotationYaw, _ent.rotationPitch,
							Collections.emptySet());
				}
			}
			{
				List<Entity> _entfound = world.getEntitiesWithinAABB(Entity.class,
						new AxisAlignedBB(X_POS - (4 / 2d), y - (4 / 2d), Z_POS - (4 / 2d), X_POS + (4 / 2d), y + (4 / 2d), Z_POS + (4 / 2d)), null)
						.stream().sorted(new Object() {
							Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
								return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
							}
						}.compareDistOf(X_POS, y, Z_POS)).collect(Collectors.toList());
				for (Entity entityiterator : _entfound) {
					if (!(entity == entityiterator) && !(entityiterator instanceof ItemEntity)) {
						entityiterator.attackEntityFrom(DamageSource.GENERIC, (float) 5);
					}
				}
			}
		} else {
			{
				Entity _ent = entity;
				_ent.setPositionAndUpdate(X_POS, (world.getHeight(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, (int) X_POS, (int) Z_POS)), Z_POS);
				if (_ent instanceof ServerPlayerEntity) {
					((ServerPlayerEntity) _ent).connection.setPlayerLocation(X_POS,
							(world.getHeight(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, (int) X_POS, (int) Z_POS)), Z_POS, _ent.rotationYaw,
							_ent.rotationPitch, Collections.emptySet());
				}
			}
			{
				List<Entity> _entfound = world.getEntitiesWithinAABB(Entity.class,
						new AxisAlignedBB(X_POS - (4 / 2d),
								(world.getHeight(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, (int) X_POS, (int) Z_POS)) - (4 / 2d), Z_POS - (4 / 2d),
								X_POS + (4 / 2d), (world.getHeight(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, (int) X_POS, (int) Z_POS)) + (4 / 2d),
								Z_POS + (4 / 2d)),
						null).stream().sorted(new Object() {
							Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
								return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
							}
						}.compareDistOf(X_POS, (world.getHeight(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, (int) X_POS, (int) Z_POS)), Z_POS))
						.collect(Collectors.toList());
				for (Entity entityiterator : _entfound) {
					if (!(entity == entityiterator) && !(entityiterator instanceof ItemEntity)) {
						entityiterator.attackEntityFrom(DamageSource.GENERIC, (float) 5);
					}
				}
			}
		}
		if (world instanceof World && !world.isRemote()) {
			((World) world).playSound(null, new BlockPos(x, y, z),
					(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:ruler_snap")),
					SoundCategory.NEUTRAL, (float) 1, (float) 1);
		} else {
			((World) world).playSound(x, y, z,
					(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:ruler_snap")),
					SoundCategory.NEUTRAL, (float) 1, (float) 1, false);
		}
		{
			ItemStack _ist = itemstack;
			if (_ist.attemptDamageItem((int) 1, new Random(), null)) {
				_ist.shrink(1);
				_ist.setDamage(0);
			}
		}
	}
}

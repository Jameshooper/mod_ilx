package net.mcreator.modilx.procedures;

import net.minecraftforge.registries.ForgeRegistries;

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
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.MobEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.ModIlxMod;

import java.util.function.Function;
import java.util.Map;
import java.util.Comparator;
import java.util.Collections;

public class GetOutRightClickedInAirProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure GetOutRightClickedInAir!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure GetOutRightClickedInAir!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure GetOutRightClickedInAir!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure GetOutRightClickedInAir!");
			return;
		}
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure GetOutRightClickedInAir!");
			return;
		}
		if (dependencies.get("itemstack") == null) {
			if (!dependencies.containsKey("itemstack"))
				ModIlxMod.LOGGER.warn("Failed to load dependency itemstack for procedure GetOutRightClickedInAir!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		Entity entity = (Entity) dependencies.get("entity");
		ItemStack itemstack = (ItemStack) dependencies.get("itemstack");
		double POS_X = 0;
		double POS_Y = 0;
		double POS_Z = 0;
		if (entity instanceof PlayerEntity && !((PlayerEntity) entity).getCooldownTracker().hasCooldown(itemstack.getItem())) {
			POS_X = (entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
					entity.getEyePosition(1f).add(entity.getLook(1f).x * 3, entity.getLook(1f).y * 3, entity.getLook(1f).z * 3),
					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getX());
			POS_Y = (entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
					entity.getEyePosition(1f).add(entity.getLook(1f).x * 3, entity.getLook(1f).y * 3, entity.getLook(1f).z * 3),
					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getY());
			POS_Z = (entity.world.rayTraceBlocks(new RayTraceContext(entity.getEyePosition(1f),
					entity.getEyePosition(1f).add(entity.getLook(1f).x * 3, entity.getLook(1f).y * 3, entity.getLook(1f).z * 3),
					RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, entity)).getPos().getZ());
			if (((Entity) world.getEntitiesWithinAABB(MobEntity.class,
					new AxisAlignedBB(POS_X - (5 / 2d), POS_Y - (5 / 2d), POS_Z - (5 / 2d), POS_X + (5 / 2d), POS_Y + (5 / 2d), POS_Z + (5 / 2d)),
					null).stream().sorted(new Object() {
						Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
							return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
						}
					}.compareDistOf(POS_X, POS_Y, POS_Z)).findFirst().orElse(null)) != null) {
				if (entity instanceof PlayerEntity)
					((PlayerEntity) entity).getCooldownTracker().setCooldown(itemstack.getItem(), (int) 200);
				if (world instanceof World && !world.isRemote()) {
					((World) world).playSound(null, new BlockPos(x, y, z),
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:get_out")),
							SoundCategory.NEUTRAL, (float) 1, (float) 1);
				} else {
					((World) world).playSound(x, y, z,
							(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:get_out")),
							SoundCategory.NEUTRAL, (float) 1, (float) 1, false);
				}
				{
					Entity _ent = entity;
					_ent.setPositionAndUpdate(
							(((Entity) world.getEntitiesWithinAABB(MobEntity.class, new AxisAlignedBB(POS_X - (5 / 2d), POS_Y - (5 / 2d),
									POS_Z - (5 / 2d), POS_X + (5 / 2d), POS_Y + (5 / 2d), POS_Z + (5 / 2d)), null).stream().sorted(new Object() {
										Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
											return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
										}
									}.compareDistOf(POS_X, POS_Y, POS_Z)).findFirst().orElse(null)).getPosX()),
							(((Entity) world.getEntitiesWithinAABB(MobEntity.class, new AxisAlignedBB(POS_X - (5 / 2d), POS_Y - (5 / 2d),
									POS_Z - (5 / 2d), POS_X + (5 / 2d), POS_Y + (5 / 2d), POS_Z + (5 / 2d)), null).stream().sorted(new Object() {
										Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
											return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
										}
									}.compareDistOf(POS_X, POS_Y, POS_Z)).findFirst().orElse(null)).getPosY()),
							(((Entity) world.getEntitiesWithinAABB(MobEntity.class, new AxisAlignedBB(POS_X - (5 / 2d), POS_Y - (5 / 2d),
									POS_Z - (5 / 2d), POS_X + (5 / 2d), POS_Y + (5 / 2d), POS_Z + (5 / 2d)), null).stream().sorted(new Object() {
										Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
											return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
										}
									}.compareDistOf(POS_X, POS_Y, POS_Z)).findFirst().orElse(null)).getPosZ()));
					if (_ent instanceof ServerPlayerEntity) {
						((ServerPlayerEntity) _ent).connection
								.setPlayerLocation((((Entity) world
										.getEntitiesWithinAABB(MobEntity.class, new AxisAlignedBB(POS_X - (5 / 2d), POS_Y - (5 / 2d),
												POS_Z - (5 / 2d), POS_X + (5 / 2d), POS_Y + (5 / 2d), POS_Z + (5 / 2d)), null)
										.stream().sorted(new Object() {
											Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
												return Comparator
														.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
											}
										}.compareDistOf(POS_X, POS_Y, POS_Z)).findFirst().orElse(null)).getPosX()),
										(((Entity) world
												.getEntitiesWithinAABB(MobEntity.class, new AxisAlignedBB(POS_X - (5 / 2d), POS_Y - (5 / 2d),
														POS_Z - (5 / 2d), POS_X + (5 / 2d), POS_Y + (5 / 2d), POS_Z + (5 / 2d)), null)
												.stream().sorted(new Object() {
													Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
														return Comparator
																.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
													}
												}.compareDistOf(POS_X, POS_Y, POS_Z)).findFirst().orElse(null)).getPosY()),
										(((Entity) world
												.getEntitiesWithinAABB(MobEntity.class, new AxisAlignedBB(POS_X - (5 / 2d), POS_Y - (5 / 2d),
														POS_Z - (5 / 2d), POS_X + (5 / 2d), POS_Y + (5 / 2d), POS_Z + (5 / 2d)), null)
												.stream().sorted(new Object() {
													Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
														return Comparator
																.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
													}
												}.compareDistOf(POS_X, POS_Y, POS_Z)).findFirst().orElse(null)).getPosZ()),
										_ent.rotationYaw, _ent.rotationPitch, Collections.emptySet());
					}
				}
				((Entity) world.getEntitiesWithinAABB(MobEntity.class,
						new AxisAlignedBB(POS_X - (5 / 2d), POS_Y - (5 / 2d), POS_Z - (5 / 2d), POS_X + (5 / 2d), POS_Y + (5 / 2d), POS_Z + (5 / 2d)),
						null).stream().sorted(new Object() {
							Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
								return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
							}
						}.compareDistOf(POS_X, POS_Y, POS_Z)).findFirst().orElse(null)).setMotion(0, 1, 0);
				((Entity) world.getEntitiesWithinAABB(MobEntity.class,
						new AxisAlignedBB(POS_X - (5 / 2d), POS_Y - (5 / 2d), POS_Z - (5 / 2d), POS_X + (5 / 2d), POS_Y + (5 / 2d), POS_Z + (5 / 2d)),
						null).stream().sorted(new Object() {
							Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
								return Comparator.comparing((Function<Entity, Double>) (_entcnd -> _entcnd.getDistanceSq(_x, _y, _z)));
							}
						}.compareDistOf(POS_X, POS_Y, POS_Z)).findFirst().orElse(null)).attackEntityFrom(DamageSource.ANVIL, (float) 20);
			}
		}
	}
}

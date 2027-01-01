package net.mcreator.modilx.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.fml.server.ServerLifecycleHooks;

import net.minecraft.world.server.ServerWorld;
import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.util.text.ChatType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.Util;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.server.MinecraftServer;

import net.mcreator.modilx.particle.LommoParticle;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class LoooooooooooooooooooooooooooooooooooolRightClickedInAirProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure LoooooooooooooooooooooooooooooooooooolRightClickedInAir!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure LoooooooooooooooooooooooooooooooooooolRightClickedInAir!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure LoooooooooooooooooooooooooooooooooooolRightClickedInAir!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure LoooooooooooooooooooooooooooooooooooolRightClickedInAir!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		if (world instanceof World && !world.isRemote()) {
			((World) world).playSound(null, new BlockPos(x, y, z),
					(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:lol_sounds_xd")),
					SoundCategory.NEUTRAL, (float) 6, (float) 1);
		} else {
			((World) world).playSound(x, y, z,
					(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("mod_ilx:lol_sounds_xd")),
					SoundCategory.NEUTRAL, (float) 6, (float) 1, false);
		}
		if (world instanceof ServerWorld) {
			((ServerWorld) world).spawnParticle(LommoParticle.particle, x, y, z, (int) 5, 3, 3, 3, 1);
		}
		if (!world.isRemote()) {
			MinecraftServer mcserv = ServerLifecycleHooks.getCurrentServer();
			if (mcserv != null)
				mcserv.getPlayerList().func_232641_a_(new StringTextComponent(
						"aaaaaaaaaaaaswssffloloololololololololololololololloololloolloolololollaahahahhahhhhahaahhahahahahahhahahaduyrtkhfgoiglhrteiohgtrhrthjotrdgihrdiughrtiughtreiugkhheurhgfotiugdgthrpaskajryeuagfr8i7wtyieuhftreuygghhjhcbvdsjayhgdewqdgwjdevdqufygrefgrehfgahjvittusdvfukghjgfvkhjsdfgbvhskjfudvhvhgbbjsytreeuwtgfjjjjjjjuregfsthosighukiusgheii\uFFFDitil\uFFFDyhk\uFFFD\uFFFDgrfjftgturikbvhj lsertgw\uFFFDpre\uFFFDeblg\uFFFDrestjthlkgfk,jbnvjv"),
						ChatType.SYSTEM, Util.DUMMY_UUID);
		}
	}
}

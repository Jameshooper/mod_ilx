package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModParticleTypes;

public class LoooooooooooooooooooooooooooooooooooolRightClickedInAirProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (world instanceof Level _level) {
			if (!_level.isClientSide()) {
				_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:lol_sounds_xd")), SoundSource.NEUTRAL, 6, 1);
			} else {
				_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:lol_sounds_xd")), SoundSource.NEUTRAL, 6, 1, false);
			}
		}
		if (world instanceof ServerLevel _level)
			_level.sendParticles((SimpleParticleType) (ModIlxModParticleTypes.LOMMO.get()), x, y, z, 5, 3, 3, 3, 1);
		if (world instanceof ServerLevel _level) {
			_level.getServer().getPlayerList().broadcastSystemMessage(Component.literal(
					"aaaaaaaaaaaaswssffloloololololololololololololololloololloolloolololollaahahahhahhhhahaahhahahahahahhahahaduyrtkhfgoiglhrteiohgtrhrthjotrdgihrdiughrtiughtreiugkhheurhgfotiugdgthrpaskajryeuagfr8i7wtyieuhftreuygghhjhcbvdsjayhgdewqdgwjdevdqufygrefgrehfgahjvittusdvfukghjgfvkhjsdfgbvhskjfudvhvhgbbjsytreeuwtgfjjjjjjjuregfsthosighukiusgheii\uFFFDitil\uFFFDyhk\uFFFD\uFFFDgrfjftgturikbvhj lsertgw\uFFFDpre\uFFFDeblg\uFFFDrestjthlkgfk,jbnvjv"),
					false);
		}
	}
}
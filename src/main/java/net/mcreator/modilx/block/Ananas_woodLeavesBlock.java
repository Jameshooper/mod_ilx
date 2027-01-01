package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.sounds.AmbientLeavesBlockSoundPlayer;
import net.minecraft.world.level.block.UntintedParticleLeavesBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.ColorParticleOption;

public class Ananas_woodLeavesBlock extends UntintedParticleLeavesBlock {
	public Ananas_woodLeavesBlock(BlockBehaviour.Properties properties) {
		super(0f, ColorParticleOption.create(ParticleTypes.TINTED_LEAVES, -11437680), AmbientLeavesBlockSoundPlayer.noAmbientSound(),
				properties.sound(SoundType.GRASS).strength(1.04f).noOcclusion().ignitedByLava().isSuffocating((bs, br, bp) -> false).isViewBlocking((bs, br, bp, aabb) -> false));
	}
}
package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class RorrerBlock extends Block {
	public RorrerBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.GLASS).strength(1.3f, 12.5f).friction(2.6f).speedFactor(4.1f).jumpFactor(0f));
	}
}
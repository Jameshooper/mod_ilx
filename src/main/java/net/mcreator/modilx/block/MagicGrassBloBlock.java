package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class MagicGrassBloBlock extends Block {
	public MagicGrassBloBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.SAND).strength(0.5f, 10f).speedFactor(1.5f).jumpFactor(1.1f));
	}
}
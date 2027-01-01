package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class WanderingSoulBlockBlock extends Block {
	public WanderingSoulBlockBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.SOUL_SAND).strength(0.8f, 10f).requiresCorrectToolForDrops());
	}
}
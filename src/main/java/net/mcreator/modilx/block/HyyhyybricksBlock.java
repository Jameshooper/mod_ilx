package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class HyyhyybricksBlock extends Block {
	public HyyhyybricksBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.GLASS).strength(1.2f, 10f).requiresCorrectToolForDrops());
	}
}
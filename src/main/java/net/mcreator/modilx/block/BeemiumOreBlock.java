package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class BeemiumOreBlock extends Block {
	public BeemiumOreBlock(BlockBehaviour.Properties properties) {
		super(properties.strength(6f, 8.705505633f).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASEDRUM));
	}
}
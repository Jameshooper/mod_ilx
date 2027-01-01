package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class BloodbricksBlock extends Block {
	public BloodbricksBlock(BlockBehaviour.Properties properties) {
		super(properties.strength(1.25f, 14f).instrument(NoteBlockInstrument.BASEDRUM));
	}
}
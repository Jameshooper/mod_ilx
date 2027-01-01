package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class HyyheliBlock extends Block {
	public HyyheliBlock(BlockBehaviour.Properties properties) {
		super(properties.strength(1.3f, 12f).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASEDRUM));
	}
}
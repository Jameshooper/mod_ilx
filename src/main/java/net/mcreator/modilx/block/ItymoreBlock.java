package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class ItymoreBlock extends Block {
	public ItymoreBlock(BlockBehaviour.Properties properties) {
		super(properties.strength(1f, 19f).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASEDRUM));
	}
}
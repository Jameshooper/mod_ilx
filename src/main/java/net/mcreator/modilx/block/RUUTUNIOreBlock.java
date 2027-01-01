package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class RUUTUNIOreBlock extends Block {
	public RUUTUNIOreBlock(BlockBehaviour.Properties properties) {
		super(properties.strength(4.5f, 6.9158093361f).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASEDRUM));
	}
}
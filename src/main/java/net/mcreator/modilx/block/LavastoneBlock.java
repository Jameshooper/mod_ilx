package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class LavastoneBlock extends Block {
	public LavastoneBlock(BlockBehaviour.Properties properties) {
		super(properties.strength(2f, 13f).instrument(NoteBlockInstrument.BASEDRUM));
	}
}
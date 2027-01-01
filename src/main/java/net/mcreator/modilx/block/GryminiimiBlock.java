package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class GryminiimiBlock extends Block {
	public GryminiimiBlock(BlockBehaviour.Properties properties) {
		super(properties.strength(4f, 10f).instrument(NoteBlockInstrument.BASEDRUM));
	}
}
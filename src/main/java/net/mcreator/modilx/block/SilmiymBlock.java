package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class SilmiymBlock extends Block {
	public SilmiymBlock(BlockBehaviour.Properties properties) {
		super(properties.strength(1.8f, 15.5f).instrument(NoteBlockInstrument.BASEDRUM));
	}
}
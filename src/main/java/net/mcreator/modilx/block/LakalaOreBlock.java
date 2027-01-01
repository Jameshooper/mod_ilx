package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class LakalaOreBlock extends Block {
	public LakalaOreBlock(BlockBehaviour.Properties properties) {
		super(properties.strength(3f, 1051.5f).instrument(NoteBlockInstrument.HAT));
	}
}
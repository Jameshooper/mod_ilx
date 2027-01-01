package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class RakaniislikruBlock extends Block {
	public RakaniislikruBlock(BlockBehaviour.Properties properties) {
		super(properties.strength(-1, 3600000).instrument(NoteBlockInstrument.BASEDRUM));
	}
}
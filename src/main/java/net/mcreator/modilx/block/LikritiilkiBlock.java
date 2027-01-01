package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class LikritiilkiBlock extends Block {
	public LikritiilkiBlock(BlockBehaviour.Properties properties) {
		super(properties.strength(2.55f, 10.5f).instrument(NoteBlockInstrument.BASEDRUM));
	}
}
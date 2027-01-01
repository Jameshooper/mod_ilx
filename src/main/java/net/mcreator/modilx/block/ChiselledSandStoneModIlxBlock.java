package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class ChiselledSandStoneModIlxBlock extends Block {
	public ChiselledSandStoneModIlxBlock(BlockBehaviour.Properties properties) {
		super(properties.strength(0.5f, 5f).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASEDRUM));
	}
}
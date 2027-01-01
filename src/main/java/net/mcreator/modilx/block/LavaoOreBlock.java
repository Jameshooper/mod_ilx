package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class LavaoOreBlock extends Block {
	public LavaoOreBlock(BlockBehaviour.Properties properties) {
		super(properties.strength(3.3f, 5.3961517265f).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASEDRUM));
	}
}
package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class Naily1234Block extends Block {
	public Naily1234Block(BlockBehaviour.Properties properties) {
		super(properties.strength(0.05f, 0.5f).instrument(NoteBlockInstrument.BASEDRUM));
	}
}
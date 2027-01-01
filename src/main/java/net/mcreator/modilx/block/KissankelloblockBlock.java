package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class KissankelloblockBlock extends Block {
	public KissankelloblockBlock(BlockBehaviour.Properties properties) {
		super(properties.strength(1.05f, 10f).noCollision().postProcess((bs, br, bp) -> bp).emissiveRendering(bs -> true).instrument(NoteBlockInstrument.BASEDRUM));
	}

	@Override
	public int getLightDampening(BlockState state) {
		return 15;
	}
}
package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class VaarakivirandomoffsetBlock extends Block {
	public VaarakivirandomoffsetBlock(BlockBehaviour.Properties properties) {
		super(properties.strength(1.05f, 10f).requiresCorrectToolForDrops().dynamicShape().offsetType(Block.OffsetType.XYZ).instrument(NoteBlockInstrument.BASEDRUM));
	}
}
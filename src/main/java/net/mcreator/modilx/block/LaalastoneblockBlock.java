package net.mcreator.modilx.block;

import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class LaalastoneblockBlock extends Block {
	public LaalastoneblockBlock(BlockBehaviour.Properties properties) {
		super(properties.mapColor(MapColor.STONE).strength(1.5f, 12f).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASEDRUM));
	}
}
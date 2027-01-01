package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class NerdblockBlock extends Block {
	public NerdblockBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.CHAIN).strength(1f, 10f).instrument(NoteBlockInstrument.BASEDRUM));
	}
}
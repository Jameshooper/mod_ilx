package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.SlabBlock;

public class SilmasSlabBlock extends SlabBlock {
	public SilmasSlabBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.WOOD).strength(9.2f, 13.8f).ignitedByLava().instrument(NoteBlockInstrument.BASS));
	}
}
package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.SlabBlock;

public class Ananas_woodSlabBlock extends SlabBlock {
	public Ananas_woodSlabBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.WOOD).strength(10.4f, 15.6f).ignitedByLava().instrument(NoteBlockInstrument.BASS));
	}
}
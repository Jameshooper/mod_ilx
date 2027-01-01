package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FenceBlock;

public class Ananas_woodFenceBlock extends FenceBlock {
	public Ananas_woodFenceBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.WOOD).strength(10.4f, 15.6f).ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn());
	}
}
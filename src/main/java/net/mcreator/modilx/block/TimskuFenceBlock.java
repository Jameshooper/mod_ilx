package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FenceBlock;

public class TimskuFenceBlock extends FenceBlock {
	public TimskuFenceBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.WOOD).strength(8f, 12f).ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn());
	}
}
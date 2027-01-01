package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FenceBlock;

public class VaaraFenceBlock extends FenceBlock {
	public VaaraFenceBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.WOOD).strength(0.8f, 1.2f).ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn());
	}
}
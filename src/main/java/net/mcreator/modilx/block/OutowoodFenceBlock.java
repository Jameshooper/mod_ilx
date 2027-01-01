package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FenceBlock;

public class OutowoodFenceBlock extends FenceBlock {
	public OutowoodFenceBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.WOOD).strength(8.6f, 12.9f).ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn());
	}
}
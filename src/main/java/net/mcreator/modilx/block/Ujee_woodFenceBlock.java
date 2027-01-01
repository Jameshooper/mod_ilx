package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FenceBlock;

public class Ujee_woodFenceBlock extends FenceBlock {
	public Ujee_woodFenceBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.WOOD).strength(2.2f, 3.3f).ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn());
	}
}
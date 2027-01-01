package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FenceBlock;

public class LallyFenceBlock extends FenceBlock {
	public LallyFenceBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.WOOD).strength(0.6f, 0.9f).ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn());
	}
}
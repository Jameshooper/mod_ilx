package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FenceGateBlock;

public class LallyFenceGateBlock extends FenceGateBlock {
	public LallyFenceGateBlock(BlockBehaviour.Properties properties) {
		super(WoodType.OAK, properties.sound(SoundType.WOOD).strength(0.6f, 0.9f).ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn());
	}
}
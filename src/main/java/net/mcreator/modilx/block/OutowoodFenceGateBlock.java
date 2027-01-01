package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FenceGateBlock;

public class OutowoodFenceGateBlock extends FenceGateBlock {
	public OutowoodFenceGateBlock(BlockBehaviour.Properties properties) {
		super(WoodType.OAK, properties.sound(SoundType.WOOD).strength(8.6f, 12.9f).ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn());
	}
}
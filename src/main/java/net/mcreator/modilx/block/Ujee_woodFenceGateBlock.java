package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FenceGateBlock;

public class Ujee_woodFenceGateBlock extends FenceGateBlock {
	public Ujee_woodFenceGateBlock(BlockBehaviour.Properties properties) {
		super(WoodType.OAK, properties.sound(SoundType.WOOD).strength(2.2f, 3.3f).ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn());
	}
}
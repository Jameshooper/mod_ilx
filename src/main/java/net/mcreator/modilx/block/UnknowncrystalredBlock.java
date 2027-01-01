package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class UnknowncrystalredBlock extends Block {
	public UnknowncrystalredBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.GLASS).strength(3f, 20f).lightLevel(blockstate -> 5).requiresCorrectToolForDrops().postProcess((bs, br, bp) -> bp).emissiveRendering(bs -> true).instrument(NoteBlockInstrument.BASEDRUM));
	}
}
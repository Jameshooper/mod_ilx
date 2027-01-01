package net.mcreator.modilx.block;

import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;
import net.minecraft.client.color.block.BlockTintSources;

import net.mcreator.modilx.init.ModIlxModBlocks;

import java.util.List;

public class MandariinileavesBlock extends Block {
	public MandariinileavesBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.GRASS).strength(0.6f, 6.5f));
	}

	public static void blockColorLoad(RegisterColorHandlersEvent.BlockTintSources event) {
		event.getBlockColors().register(List.of(BlockTintSources.foliage()), ModIlxModBlocks.MANDARIINILEAVES.get());
	}
}
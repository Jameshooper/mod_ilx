package net.mcreator.modilx.block;

import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.TintedParticleLeavesBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.client.color.block.BlockTintSources;

import net.mcreator.modilx.init.ModIlxModBlocks;

import java.util.List;

public class SusleavesBlock extends TintedParticleLeavesBlock {
	public SusleavesBlock(BlockBehaviour.Properties properties) {
		super(0f, properties.sound(SoundType.GRASS).strength(1f, 10f).noOcclusion().ignitedByLava().isSuffocating((bs, br, bp) -> false).isViewBlocking((bs, br, bp, aabb) -> false));
	}

	public static void blockColorLoad(RegisterColorHandlersEvent.BlockTintSources event) {
		event.getBlockColors().register(List.of(BlockTintSources.foliage()), ModIlxModBlocks.SUSLEAVES.get());
	}
}
package net.mcreator.modilx.block;

import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.entity.Mob;
import net.minecraft.util.ARGB;
import net.minecraft.core.BlockPos;

public class ErrorBlock extends Block {
	public ErrorBlock(BlockBehaviour.Properties properties) {
		super(properties.mapColor(MapColor.COLOR_PINK).strength(1000.8f, 1010f).noCollision().friction(3f).speedFactor(3f).jumpFactor(2.4f).pushReaction(PushReaction.IGNORE_ENTITY).postProcess((bs, br, bp) -> bp).emissiveRendering(bs -> true)
				.offsetType(Block.OffsetType.XYZ).instrument(NoteBlockInstrument.BASEDRUM));
	}

	@Override
	public Integer getBeaconColorMultiplier(BlockState state, LevelReader world, BlockPos pos, BlockPos beaconPos) {
		return ARGB.opaque(-524033);
	}

	@Override
	public int getLightDampening(BlockState state) {
		return 15;
	}

	@Override
	public PathType getBlockPathType(BlockState state, BlockGetter world, BlockPos pos, Mob entity) {
		return PathType.OPEN;
	}
}
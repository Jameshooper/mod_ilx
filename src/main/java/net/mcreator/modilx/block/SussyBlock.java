package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.util.RandomSource;
import net.minecraft.util.ARGB;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.procedures.SussyClientDisplayRandomTickProcedure;
import net.mcreator.modilx.procedures.SussyBlockAddedProcedure;

public class SussyBlock extends Block {
	public SussyBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.WOOL).strength(0.95f, 13.5f).lightLevel(blockstate -> 3).friction(1.3f).speedFactor(1.3f).jumpFactor(1.4f).randomTicks().instrument(NoteBlockInstrument.BASEDRUM));
	}

	@Override
	public Integer getBeaconColorMultiplier(BlockState state, LevelReader world, BlockPos pos, BlockPos beaconPos) {
		return ARGB.opaque(-16777216);
	}

	@Override
	public float getEnchantPowerBonus(BlockState state, BlockGetter world, BlockPos pos) {
		return 1.3f;
	}

	@Override
	public void onPlace(BlockState blockstate, Level world, BlockPos pos, BlockState oldState, boolean moving) {
		super.onPlace(blockstate, world, pos, oldState, moving);
		SussyBlockAddedProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ());
	}

	@Override
	public void animateTick(BlockState blockstate, Level world, BlockPos pos, RandomSource random) {
		super.animateTick(blockstate, world, pos, random);
		SussyClientDisplayRandomTickProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ());
	}
}
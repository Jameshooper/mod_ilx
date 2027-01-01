package net.mcreator.modilx.block;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.util.RandomSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.procedures.JumppadUpdateTickProcedure;
import net.mcreator.modilx.procedures.JumppadMobplayerCollidesWithPlantProcedure;
import net.mcreator.modilx.init.ModIlxModBlocks;

public class JumppadBlock extends FlowerBlock {
	private static final VoxelShape SHAPE = box(0, 0, 0, 16, 3, 16);

	public JumppadBlock(BlockBehaviour.Properties properties) {
		super(MobEffects.SATURATION, 0, properties.mapColor(MapColor.PLANT).sound(SoundType.SAND).instabreak().jumpFactor(2.2f).noCollision().pushReaction(PushReaction.POPPED));
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return SHAPE;
	}

	@Override
	public PathType getBlockPathType(BlockState state, BlockGetter world, BlockPos pos, Mob entity) {
		return PathType.WALKABLE;
	}

	@Override
	public boolean mayPlaceOn(BlockState groundState, BlockGetter worldIn, BlockPos pos) {
		return groundState.is(ModIlxModBlocks.LOLA.get()) || groundState.is(ModIlxModBlocks.LOLASTAIRS.get()) || groundState.is(Blocks.STONE) || groundState.is(ModIlxModBlocks.GDPALIKKA.get()) || groundState.is(Blocks.GRANITE)
				|| groundState.is(ModIlxModBlocks.LAKALA_ORE.get()) || groundState.is(ModIlxModBlocks.TITAN_BLOCK.get()) || groundState.is(ModIlxModBlocks.KYLMA_PLANKS.get()) || groundState.is(ModIlxModBlocks.KYLMA_LOG.get())
				|| groundState.is(Blocks.GRASS_BLOCK) || groundState.is(Blocks.COARSE_DIRT) || groundState.is(Blocks.DIRT) || groundState.is(Blocks.OAK_PLANKS) || groundState.is(ModIlxModBlocks.COMMONBLOCK.get())
				|| groundState.is(ModIlxModBlocks.LAALADIMSIBLOKA.get()) || groundState.is(Blocks.WOOL.black()) || groundState.is(ModIlxModBlocks.HYHHY.get());
	}

	@Override
	public boolean canSurvive(BlockState blockstate, LevelReader worldIn, BlockPos pos) {
		BlockPos blockpos = pos.below();
		BlockState groundState = worldIn.getBlockState(blockpos);
		return this.mayPlaceOn(groundState, worldIn, blockpos);
	}

	@Override
	public void randomTick(BlockState blockstate, ServerLevel world, BlockPos pos, RandomSource random) {
		JumppadUpdateTickProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ());
	}

	@Override
	public void entityInside(BlockState blockstate, Level world, BlockPos pos, Entity entity, InsideBlockEffectApplier insideBlockEffectApplier, boolean isPrecise) {
		super.entityInside(blockstate, world, pos, entity, insideBlockEffectApplier, isPrecise);
		JumppadMobplayerCollidesWithPlantProcedure.execute(entity);
	}
}
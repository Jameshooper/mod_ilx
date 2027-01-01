package net.mcreator.modilx.block;

import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.procedures.UnoreverseblockPlayerStartsToDestroyProcedure;
import net.mcreator.modilx.procedures.UnoreverseblockBlockDestroyedByPlayerProcedure;

public class UnoreverseblockBlock extends Block {
	public UnoreverseblockBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.WOOL).strength(2f, 9999f));
	}

	@Override
	public boolean onDestroyedByPlayer(BlockState blockstate, Level world, BlockPos pos, Player entity, ItemStack toolStack, boolean willHarvest, FluidState fluid) {
		boolean retval = super.onDestroyedByPlayer(blockstate, world, pos, entity, toolStack, willHarvest, fluid);
		UnoreverseblockBlockDestroyedByPlayerProcedure.execute(world, entity);
		return retval;
	}

	@Override
	public void attack(BlockState blockstate, Level world, BlockPos pos, Player entity) {
		super.attack(blockstate, world, pos, entity);
		UnoreverseblockPlayerStartsToDestroyProcedure.execute(world, entity);
	}
}
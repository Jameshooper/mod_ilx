package net.mcreator.modilx.fluid;

import org.apache.logging.log4j.core.util.Source;

import net.neoforged.neoforge.fluids.BaseFlowingFluid;

import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.LiquidBlock;

import net.mcreator.modilx.init.ModIlxModItems;
import net.mcreator.modilx.init.ModIlxModFluids;
import net.mcreator.modilx.init.ModIlxModFluidTypes;
import net.mcreator.modilx.init.ModIlxModBlocks;

public abstract class AlmontWaterFluid extends BaseFlowingFluid {
	public static final BaseFlowingFluid.Properties PROPERTIES = new BaseFlowingFluid.Properties(() -> ModIlxModFluidTypes.ALMONT_WATER_TYPE.get(), () -> ModIlxModFluids.ALMONT_WATER.get(), () -> ModIlxModFluids.FLOWING_ALMONT_WATER.get())
			.explosionResistance(100f).bucket(() -> ModIlxModItems.ALMONT_WATER_BUCKET.get()).block(() -> (LiquidBlock) ModIlxModBlocks.ALMONT_WATER.get());

	private AlmontWaterFluid() {
		super(PROPERTIES);
	}

	public static class Source extends AlmontWaterFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends AlmontWaterFluid {
		protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
			super.createFluidStateDefinition(builder);
			builder.add(LEVEL);
		}

		public int getAmount(FluidState state) {
			return state.getValue(LEVEL);
		}

		public boolean isSource(FluidState state) {
			return false;
		}
	}
}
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

public abstract class LooloiFluid extends BaseFlowingFluid {
	public static final BaseFlowingFluid.Properties PROPERTIES = new BaseFlowingFluid.Properties(() -> ModIlxModFluidTypes.LOOLOI_TYPE.get(), () -> ModIlxModFluids.LOOLOI.get(), () -> ModIlxModFluids.FLOWING_LOOLOI.get()).explosionResistance(100f)
			.bucket(() -> ModIlxModItems.LOOLOI_BUCKET.get()).block(() -> (LiquidBlock) ModIlxModBlocks.LOOLOI.get());

	private LooloiFluid() {
		super(PROPERTIES);
	}

	public static class Source extends LooloiFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends LooloiFluid {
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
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

public abstract class VeriFluid extends BaseFlowingFluid {
	public static final BaseFlowingFluid.Properties PROPERTIES = new BaseFlowingFluid.Properties(() -> ModIlxModFluidTypes.VERI_TYPE.get(), () -> ModIlxModFluids.VERI.get(), () -> ModIlxModFluids.FLOWING_VERI.get()).explosionResistance(100f)
			.bucket(() -> ModIlxModItems.VERI_BUCKET.get()).block(() -> (LiquidBlock) ModIlxModBlocks.VERI.get());

	private VeriFluid() {
		super(PROPERTIES);
	}

	public static class Source extends VeriFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends VeriFluid {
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
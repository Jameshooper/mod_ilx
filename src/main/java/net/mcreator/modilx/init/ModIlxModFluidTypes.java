/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.modilx.init;

import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.fluids.FluidType;

import net.mcreator.modilx.fluid.types.*;
import net.mcreator.modilx.ModIlxMod;

public class ModIlxModFluidTypes {
	public static final DeferredRegister<FluidType> REGISTRY = DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, ModIlxMod.MODID);
	public static final DeferredHolder<FluidType, FluidType> LOOLOI_TYPE = REGISTRY.register("looloi", LooloiFluidType::new);
	public static final DeferredHolder<FluidType, FluidType> VERI_TYPE = REGISTRY.register("veri", VeriFluidType::new);
	public static final DeferredHolder<FluidType, FluidType> YYRIYM_TYPE = REGISTRY.register("yyriym", YyriymFluidType::new);
	public static final DeferredHolder<FluidType, FluidType> DARKWATER_TYPE = REGISTRY.register("darkwater", DarkwaterFluidType::new);
	public static final DeferredHolder<FluidType, FluidType> ACIDPOOL_TYPE = REGISTRY.register("acidpool", AcidpoolFluidType::new);
	public static final DeferredHolder<FluidType, FluidType> CATLIQUID_TYPE = REGISTRY.register("catliquid", CatliquidFluidType::new);
	public static final DeferredHolder<FluidType, FluidType> ALMONT_WATER_TYPE = REGISTRY.register("almont_water", AlmontWaterFluidType::new);
}
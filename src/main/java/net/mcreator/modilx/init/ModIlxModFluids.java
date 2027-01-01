/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.modilx.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.modilx.fluid.*;
import net.mcreator.modilx.ModIlxMod;

public class ModIlxModFluids {
	public static final DeferredRegister<Fluid> REGISTRY = DeferredRegister.create(BuiltInRegistries.FLUID, ModIlxMod.MODID);
	public static final DeferredHolder<Fluid, FlowingFluid> LOOLOI = REGISTRY.register("looloi", LooloiFluid.Source::new);
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_LOOLOI = REGISTRY.register("flowing_looloi", LooloiFluid.Flowing::new);
	public static final DeferredHolder<Fluid, FlowingFluid> VERI = REGISTRY.register("veri", VeriFluid.Source::new);
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_VERI = REGISTRY.register("flowing_veri", VeriFluid.Flowing::new);
	public static final DeferredHolder<Fluid, FlowingFluid> YYRIYM = REGISTRY.register("yyriym", YyriymFluid.Source::new);
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_YYRIYM = REGISTRY.register("flowing_yyriym", YyriymFluid.Flowing::new);
	public static final DeferredHolder<Fluid, FlowingFluid> DARKWATER = REGISTRY.register("darkwater", DarkwaterFluid.Source::new);
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_DARKWATER = REGISTRY.register("flowing_darkwater", DarkwaterFluid.Flowing::new);
	public static final DeferredHolder<Fluid, FlowingFluid> ACIDPOOL = REGISTRY.register("acidpool", AcidpoolFluid.Source::new);
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_ACIDPOOL = REGISTRY.register("flowing_acidpool", AcidpoolFluid.Flowing::new);
	public static final DeferredHolder<Fluid, FlowingFluid> CATLIQUID = REGISTRY.register("catliquid", CatliquidFluid.Source::new);
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_CATLIQUID = REGISTRY.register("flowing_catliquid", CatliquidFluid.Flowing::new);
	public static final DeferredHolder<Fluid, FlowingFluid> ALMONT_WATER = REGISTRY.register("almont_water", AlmontWaterFluid.Source::new);
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_ALMONT_WATER = REGISTRY.register("flowing_almont_water", AlmontWaterFluid.Flowing::new);
}
package net.mcreator.modilx.client.fluid;

import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.resources.Identifier;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.client.renderer.block.FluidModel;

import net.mcreator.modilx.init.ModIlxModFluids;
import net.mcreator.modilx.init.ModIlxModFluidTypes;

@EventBusSubscriber(Dist.CLIENT)
public class LooloiFluidExtension {
	@SubscribeEvent
	public static void registerRegisterFluidModels(RegisterFluidModelsEvent event) {
		event.register(new FluidModel.Unbaked(new Material(Identifier.parse("mod_ilx:block/trhgthn")), new Material(Identifier.parse("mod_ilx:block/45t4regf")), null, null), ModIlxModFluids.LOOLOI, ModIlxModFluids.FLOWING_LOOLOI);
	}

	@SubscribeEvent
	public static void registerFluidTypeExtensions(RegisterClientExtensionsEvent event) {
		event.registerFluidType(new IClientFluidTypeExtensions() {
		}, ModIlxModFluidTypes.LOOLOI_TYPE);
	}
}
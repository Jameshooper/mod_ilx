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
public class YyriymFluidExtension {
	@SubscribeEvent
	public static void registerRegisterFluidModels(RegisterFluidModelsEvent event) {
		event.register(new FluidModel.Unbaked(new Material(Identifier.parse("mod_ilx:block/1aaaas")), new Material(Identifier.parse("mod_ilx:block/1aaaas")), null, null), ModIlxModFluids.YYRIYM, ModIlxModFluids.FLOWING_YYRIYM);
	}

	@SubscribeEvent
	public static void registerFluidTypeExtensions(RegisterClientExtensionsEvent event) {
		event.registerFluidType(new IClientFluidTypeExtensions() {
		}, ModIlxModFluidTypes.YYRIYM_TYPE);
	}
}
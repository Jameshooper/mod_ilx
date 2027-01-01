/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.modilx.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.modilx.client.model.*;

@EventBusSubscriber(Dist.CLIENT)
public class ModIlxModModels {
	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(Modellarry2.LAYER_LOCATION, Modellarry2::createBodyLayer);
		event.registerLayerDefinition(Modelgoldenball.LAYER_LOCATION, Modelgoldenball::createBodyLayer);
		event.registerLayerDefinition(Modelkarhunrautaclose.LAYER_LOCATION, Modelkarhunrautaclose::createBodyLayer);
		event.registerLayerDefinition(Modelviolet_ball.LAYER_LOCATION, Modelviolet_ball::createBodyLayer);
		event.registerLayerDefinition(Modelthomas_da_tank.LAYER_LOCATION, Modelthomas_da_tank::createBodyLayer);
		event.registerLayerDefinition(Modeloofies.LAYER_LOCATION, Modeloofies::createBodyLayer);
		event.registerLayerDefinition(Modeltripmine6.LAYER_LOCATION, Modeltripmine6::createBodyLayer);
		event.registerLayerDefinition(Modelambush.LAYER_LOCATION, Modelambush::createBodyLayer);
		event.registerLayerDefinition(Modelvessapytypuorii.LAYER_LOCATION, Modelvessapytypuorii::createBodyLayer);
		event.registerLayerDefinition(Modelstiv.LAYER_LOCATION, Modelstiv::createBodyLayer);
		event.registerLayerDefinition(Modelvessapyty.LAYER_LOCATION, Modelvessapyty::createBodyLayer);
		event.registerLayerDefinition(Modelaedude.LAYER_LOCATION, Modelaedude::createBodyLayer);
		event.registerLayerDefinition(Modelopmeteor.LAYER_LOCATION, Modelopmeteor::createBodyLayer);
		event.registerLayerDefinition(Modelbeachballentity.LAYER_LOCATION, Modelbeachballentity::createBodyLayer);
		event.registerLayerDefinition(Modelelectricground.LAYER_LOCATION, Modelelectricground::createBodyLayer);
		event.registerLayerDefinition(Modeltripmine3.LAYER_LOCATION, Modeltripmine3::createBodyLayer);
		event.registerLayerDefinition(Modelhorrorhand.LAYER_LOCATION, Modelhorrorhand::createBodyLayer);
		event.registerLayerDefinition(Modelgooooolmbutpro.LAYER_LOCATION, Modelgooooolmbutpro::createBodyLayer);
		event.registerLayerDefinition(Modeldocc.LAYER_LOCATION, Modeldocc::createBodyLayer);
		event.registerLayerDefinition(Modeltaple.LAYER_LOCATION, Modeltaple::createBodyLayer);
		event.registerLayerDefinition(Modelneon_marble.LAYER_LOCATION, Modelneon_marble::createBodyLayer);
		event.registerLayerDefinition(Modeltripmine2.LAYER_LOCATION, Modeltripmine2::createBodyLayer);
		event.registerLayerDefinition(Modelgerbiilit.LAYER_LOCATION, Modelgerbiilit::createBodyLayer);
		event.registerLayerDefinition(Modelsquare50.LAYER_LOCATION, Modelsquare50::createBodyLayer);
		event.registerLayerDefinition(Modelsaku.LAYER_LOCATION, Modelsaku::createBodyLayer);
		event.registerLayerDefinition(Modelamogus.LAYER_LOCATION, Modelamogus::createBodyLayer);
		event.registerLayerDefinition(Modelgemi.LAYER_LOCATION, Modelgemi::createBodyLayer);
		event.registerLayerDefinition(Modellongpoop.LAYER_LOCATION, Modellongpoop::createBodyLayer);
		event.registerLayerDefinition(Modelingri.LAYER_LOCATION, Modelingri::createBodyLayer);
		event.registerLayerDefinition(Modelbubble.LAYER_LOCATION, Modelbubble::createBodyLayer);
		event.registerLayerDefinition(Modelkarhunrauta.LAYER_LOCATION, Modelkarhunrauta::createBodyLayer);
		event.registerLayerDefinition(Modelhiihi.LAYER_LOCATION, Modelhiihi::createBodyLayer);
		event.registerLayerDefinition(Modeldeearretro.LAYER_LOCATION, Modeldeearretro::createBodyLayer);
		event.registerLayerDefinition(Modeluoltraaaa.LAYER_LOCATION, Modeluoltraaaa::createBodyLayer);
		event.registerLayerDefinition(Modelpipe_entity.LAYER_LOCATION, Modelpipe_entity::createBodyLayer);
		event.registerLayerDefinition(Modelbus13.LAYER_LOCATION, Modelbus13::createBodyLayer);
		event.registerLayerDefinition(Modellahja.LAYER_LOCATION, Modellahja::createBodyLayer);
		event.registerLayerDefinition(Modeldominance_ability.LAYER_LOCATION, Modeldominance_ability::createBodyLayer);
		event.registerLayerDefinition(Modelpikkuriivio.LAYER_LOCATION, Modelpikkuriivio::createBodyLayer);
	}
}
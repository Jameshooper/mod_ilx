/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.modilx.init;

import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.modilx.client.particle.*;

@EventBusSubscriber(Dist.CLIENT)
public class ModIlxModParticles {
	@SubscribeEvent
	public static void registerParticles(RegisterParticleProvidersEvent event) {
		event.registerSpriteSet(ModIlxModParticleTypes.KYLMYJAA.get(), KylmyjaaParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.BLOF.get(), BlofParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.KELTA.get(), KeltaParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.LOLLO.get(), LolloParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.PARTLKUL.get(), PartlkulParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.LOMMO.get(), LommoParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.ERRORPARTICLE.get(), ErrorparticleParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.POOPPARTICLE.get(), PoopparticleParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.PAINE.get(), PaineParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.FLAMESS.get(), FlamessParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.PARTICLE_25X.get(), Particle25xParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.HOTOTOTOT.get(), HototototParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.S_75555555555.get(), S75555555555Particle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.GOLDEN.get(), GoldenParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.GOLDENLAYOUT.get(), GoldenlayoutParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.EFEFEFECTRED.get(), EfefefectredParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.KILLSTREAK_250KILLS.get(), Killstreak250killsParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.KILLSTREAK_250KILLS_2.get(), Killstreak250kills2Particle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.BONES.get(), BonesParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.REDRAGE.get(), RedrageParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.T_4KILLLS.get(), T4killlsParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.REDAURA.get(), RedauraParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.UNOPARTICLE.get(), UnoparticleParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.TARGETPARTICLE.get(), TargetparticleParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.DIRCT.get(), DirctParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.BOBPARTICLE.get(), BobparticleParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.ROBPARTICLE.get(), RobparticleParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.BOBGOING.get(), BobgoingParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.ROBGOING.get(), RobgoingParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.AURAA_75.get(), Auraa75Particle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.OM_GPARTICLES.get(), OMGparticlesParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.NORMAALIPARTICLE.get(), NormaaliparticleParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.VAHANVAIKEEPARTICLE.get(), VahanvaikeeparticleParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.ENHELPOLLAUNOHDAASIOITAPARTICLE.get(), EnhelpollaunohdaasioitaparticleParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.TAAONNIINHELPPOO.get(), TaaonniinhelppooParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.APARTICLE.get(), AparticleParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.ELECTRICPARTICLES.get(), ElectricparticlesParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.KILLS_1000PARTICLE.get(), Kills1000particleParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.KILLS_1000WINGS.get(), Kills1000wingsParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.ONETHOUSANDKILLSABILITYEFFECT.get(), OnethousandkillsabilityeffectParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.ULTRA_INSTRICT_PARTICLE.get(), UltraInstrictParticleParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.ARSYPARTIKLA.get(), ArsypartiklaParticle::provider);
		event.registerSpriteSet(ModIlxModParticleTypes.HOKKOI.get(), HokkoiParticle::provider);
	}
}
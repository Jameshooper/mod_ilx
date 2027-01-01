/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.modilx.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.core.registries.Registries;

import net.mcreator.modilx.procedures.*;
import net.mcreator.modilx.potion.*;
import net.mcreator.modilx.ModIlxMod;

@EventBusSubscriber
public class ModIlxModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(Registries.MOB_EFFECT, ModIlxMod.MODID);
	public static final DeferredHolder<MobEffect, MobEffect> HELMET = REGISTRY.register("helmet", HelmetMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> LEG = REGISTRY.register("leg", LegMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> BOOT = REGISTRY.register("boot", BootMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> CHEST = REGISTRY.register("chest", ChestMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> HUMALA = REGISTRY.register("humala", HumalaMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> HUMALA_2 = REGISTRY.register("humala_2", Humala2MobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> KEEPING = REGISTRY.register("keeping", KeepingMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> NOGRAVITY = REGISTRY.register("nogravity", NogravityMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> SAKULUS = REGISTRY.register("sakulus", SakulusMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> DRAWNESS = REGISTRY.register("drawness", DrawnessMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> SAULAISUUS = REGISTRY.register("saulaisuus", SaulaisuusMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> HELMETTT = REGISTRY.register("helmettt", HelmetttMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> LEGGINSS = REGISTRY.register("legginss", LegginssMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> JALAT = REGISTRY.register("jalat", JalatMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> RATSKUREPTSKU = REGISTRY.register("ratskureptsku", RatskureptskuMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> KUULAPAIVA = REGISTRY.register("kuulapaiva", KuulapaivaMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> LENTAMIS = REGISTRY.register("lentamis", LentamisMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> KORIPLLOSAFE = REGISTRY.register("koripllosafe", KoripllosafeMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> NOSAKU = REGISTRY.register("nosaku", NosakuMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> OOFKIROUS = REGISTRY.register("oofkirous", OofkirousMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> GASGAS = REGISTRY.register("gasgas", GasgasMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> KILLS = REGISTRY.register("kills", KillsMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> SOTESTPOTION = REGISTRY.register("sotestpotion", SotestpotionMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> STRK_10 = REGISTRY.register("strk_10", Strk10MobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> STRK_25 = REGISTRY.register("strk_25", Strk25MobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> STRK_50 = REGISTRY.register("strk_50", Strk50MobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> COOLDOWN = REGISTRY.register("cooldown", CooldownMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> GOLDENPOTION = REGISTRY.register("goldenpotion", GoldenpotionMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> IMMUNETOMEGAROCK = REGISTRY.register("immunetomegarock", ImmunetomegarockMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> YOURGONNAEXPLODE = REGISTRY.register("yourgonnaexplode", YourgonnaexplodeMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> CONFUSHION = REGISTRY.register("confushion", ConfushionMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> K_250ILL = REGISTRY.register("k_250ill", K250illMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> STOP = REGISTRY.register("stop", StopMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> MAILEDPOTION = REGISTRY.register("mailedpotion", MailedpotionMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> REAPERPOTION = REGISTRY.register("reaperpotion", ReaperpotionMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> DESPAWN = REGISTRY.register("despawn", DespawnMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> RAGEPOTION = REGISTRY.register("ragepotion", RagepotionMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> SLAPCOOLDOWN = REGISTRY.register("slapcooldown", SlapcooldownMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> NEWKILL = REGISTRY.register("newkill", NewkillMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> NEWKILL_2 = REGISTRY.register("newkill_2", Newkill2MobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> HITTED = REGISTRY.register("hitted", HittedMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> KILLSPAM = REGISTRY.register("killspam", KillspamMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> KILLSPAM_2 = REGISTRY.register("killspam_2", Killspam2MobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> NEWGEM = REGISTRY.register("newgem", NewgemMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> NEWGEM_2 = REGISTRY.register("newgem_2", Newgem2MobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> NEWGEM_3 = REGISTRY.register("newgem_3", Newgem3MobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> UNOREVERSEPOTION = REGISTRY.register("unoreversepotion", UnoreversepotionMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> TARGETPOTION = REGISTRY.register("targetpotion", TargetpotionMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> GOOFYSPIN = REGISTRY.register("goofyspin", GoofyspinMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> COOLDOWN_2 = REGISTRY.register("cooldown_2", Cooldown2MobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> BOBEFFECT = REGISTRY.register("bobeffect", BobeffectMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> ROBEFFECT = REGISTRY.register("robeffect", RobeffectMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> PSYCOALERT = REGISTRY.register("psycoalert", PsycoalertMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> GRABMOMENT = REGISTRY.register("grabmoment", GRABMOMENTMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> NEWKILL_3 = REGISTRY.register("newkill_3", Newkill3MobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> KILLSPAM_3 = REGISTRY.register("killspam_3", Killspam3MobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> SRKILLS = REGISTRY.register("srkills", SrkillsMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> SLAPROYALEIN = REGISTRY.register("slaproyalein", SlaproyaleinMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> HITTED_2 = REGISTRY.register("hitted_2", Hitted2MobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> ITEMS = REGISTRY.register("items", ItemsMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> LEGENDARYEFFECT = REGISTRY.register("legendaryeffect", LegendaryeffectMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> SUSSSYYY = REGISTRY.register("susssyyy", SusssyyyMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> ANVILRAIN = REGISTRY.register("anvilrain", AnvilrainMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> KILLSGET_5 = REGISTRY.register("killsget_5", Killsget5MobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> NEWKILL_6 = REGISTRY.register("newkill_6", Newkill6MobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> COUNTERPOTION = REGISTRY.register("counterpotion", CounterpotionMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> INVINCIBILITY = REGISTRY.register("invincibility", InvincibilityMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> BEACHBALLMAD = REGISTRY.register("beachballmad", BeachballmadMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> ICEFEET = REGISTRY.register("icefeet", IcefeetMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> TELEKINESIS = REGISTRY.register("telekinesis", TelekinesisMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> TELEKINESIS_ON = REGISTRY.register("telekinesis_on", TelekinesisOnMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> NEWKILL_7 = REGISTRY.register("newkill_7", Newkill7MobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> ANTITIMIEFFECT = REGISTRY.register("antitimieffect", AntitimieffectMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> ARACHNOPHOBIA = REGISTRY.register("arachnophobia", ArachnophobiaMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> ACHLUOPHOBIA = REGISTRY.register("achluophobia", AchluophobiaMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> CLAUSTROPHOBIA = REGISTRY.register("claustrophobia", ClaustrophobiaMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> ODONTOPHOBIA = REGISTRY.register("odontophobia", OdontophobiaMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> GELOTOPHOBIA = REGISTRY.register("gelotophobia", GelotophobiaMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> PHARMACOPHOBIA = REGISTRY.register("pharmacophobia", PharmacophobiaMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> PYROPHOBIA = REGISTRY.register("pyrophobia", PyrophobiaMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> TOXIPHOBIA = REGISTRY.register("toxiphobia", ToxiphobiaMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> UNDETECTABLE = REGISTRY.register("undetectable", UndetectableMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> GOOFYSPINMASTERY = REGISTRY.register("goofyspinmastery", GoofyspinmasteryMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> EXPLOSION = REGISTRY.register("explosion", ExplosionPotionEffectMobEffect::new);

	@SubscribeEvent
	public static void onEffectRemoved(MobEffectEvent.Remove event) {
		MobEffectInstance effectInstance = event.getEffectInstance();
		if (effectInstance != null) {
			expireEffects(event.getEntity(), effectInstance);
		}
	}

	@SubscribeEvent
	public static void onEffectExpired(MobEffectEvent.Expired event) {
		MobEffectInstance effectInstance = event.getEffectInstance();
		if (effectInstance != null) {
			expireEffects(event.getEntity(), effectInstance);
		}
	}

	private static void expireEffects(Entity entity, MobEffectInstance effectInstance) {
		if (effectInstance.is(KEEPING)) {
			KeepingPotionExpiresProcedure.execute(entity.level());
		} else if (effectInstance.is(NOGRAVITY)) {
			NogravityPotionExpiresProcedure.execute(entity);
		} else if (effectInstance.is(KUULAPAIVA)) {
			KuulapaivaPotionExpiresProcedure.execute(entity.level());
		} else if (effectInstance.is(LENTAMIS)) {
			LentamisPotionExpiresProcedure.execute(entity);
		} else if (effectInstance.is(SOTESTPOTION)) {
			SotestpotionPotionExpiresProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
		} else if (effectInstance.is(STRK_10)) {
			Strk10PotionExpiresProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
		} else if (effectInstance.is(STRK_25)) {
			Strk25PotionExpiresProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
		} else if (effectInstance.is(STRK_50)) {
			Strk50PotionExpiresProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
		} else if (effectInstance.is(COOLDOWN)) {
			CooldownPotionExpiresProcedure.execute(entity);
		} else if (effectInstance.is(K_250ILL)) {
			K250illPotionExpiresProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
		} else if (effectInstance.is(STOP)) {
			StopPotionExpiresProcedure.execute(entity);
		} else if (effectInstance.is(DESPAWN)) {
			DespawnPotionExpiresProcedure.execute(entity);
		} else if (effectInstance.is(RAGEPOTION)) {
			RagepotionPotionExpiresProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
		} else if (effectInstance.is(TARGETPOTION)) {
			TargetpotionPotionExpiresProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
		} else if (effectInstance.is(INVINCIBILITY)) {
			InvincibilityPotionExpiresProcedure.execute(entity);
		} else if (effectInstance.is(ACHLUOPHOBIA)) {
			AchluophobiaPotionExpiresProcedure.execute(entity);
		} else if (effectInstance.is(TOXIPHOBIA)) {
			ToxiphobiaPotionExpiresProcedure.execute(entity);
		} else if (effectInstance.is(EXPLOSION)) {
			ExplosionPotionStartedappliedProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ());
		}
	}
}
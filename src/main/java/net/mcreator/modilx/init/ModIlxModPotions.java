/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.modilx.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.core.registries.Registries;

import net.mcreator.modilx.ModIlxMod;

public class ModIlxModPotions {
	public static final DeferredRegister<Potion> REGISTRY = DeferredRegister.create(Registries.POTION, ModIlxMod.MODID);
	public static final DeferredHolder<Potion, Potion> HELMET = REGISTRY.register("helmet", () -> new Potion("helmet", new MobEffectInstance(ModIlxModMobEffects.HELMET, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> LEG = REGISTRY.register("leg", () -> new Potion("leg", new MobEffectInstance(ModIlxModMobEffects.LEG, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> BOOT = REGISTRY.register("boot", () -> new Potion("boot", new MobEffectInstance(ModIlxModMobEffects.BOOT, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> CHEST = REGISTRY.register("chest", () -> new Potion("chest", new MobEffectInstance(ModIlxModMobEffects.CHEST, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> HUMALA = REGISTRY.register("humala", () -> new Potion("humala", new MobEffectInstance(ModIlxModMobEffects.HUMALA, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> HUMALA_2 = REGISTRY.register("humala_2", () -> new Potion("humala_2", new MobEffectInstance(ModIlxModMobEffects.HUMALA_2, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> KEEPING = REGISTRY.register("keeping", () -> new Potion("keeping", new MobEffectInstance(ModIlxModMobEffects.KEEPING, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> NOGRAVITY = REGISTRY.register("nogravity", () -> new Potion("nogravity", new MobEffectInstance(ModIlxModMobEffects.NOGRAVITY, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> SAKULUS = REGISTRY.register("sakulus", () -> new Potion("sakulus", new MobEffectInstance(ModIlxModMobEffects.SAKULUS, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> DRAWNESS = REGISTRY.register("drawness", () -> new Potion("drawness", new MobEffectInstance(ModIlxModMobEffects.DRAWNESS, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> SAULAISUUS = REGISTRY.register("saulaisuus", () -> new Potion("saulaisuus", new MobEffectInstance(ModIlxModMobEffects.SAULAISUUS, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> HELMETTT = REGISTRY.register("helmettt", () -> new Potion("helmettt", new MobEffectInstance(ModIlxModMobEffects.HELMETTT, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> LEGGINSS = REGISTRY.register("legginss", () -> new Potion("legginss", new MobEffectInstance(ModIlxModMobEffects.LEGGINSS, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> JALAT = REGISTRY.register("jalat", () -> new Potion("jalat", new MobEffectInstance(ModIlxModMobEffects.JALAT, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> RATSKUREPTSKU = REGISTRY.register("ratskureptsku", () -> new Potion("ratskureptsku", new MobEffectInstance(ModIlxModMobEffects.RATSKUREPTSKU, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> KUULAPAIVA = REGISTRY.register("kuulapaiva", () -> new Potion("kuulapaiva", new MobEffectInstance(ModIlxModMobEffects.KUULAPAIVA, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> LENTAMIS = REGISTRY.register("lentamis", () -> new Potion("lentamis", new MobEffectInstance(ModIlxModMobEffects.LENTAMIS, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> KORIPLLOSAFE = REGISTRY.register("koripllosafe", () -> new Potion("koripllosafe", new MobEffectInstance(ModIlxModMobEffects.KORIPLLOSAFE, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> NOSAKU = REGISTRY.register("nosaku", () -> new Potion("nosaku", new MobEffectInstance(ModIlxModMobEffects.NOSAKU, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> OOFKIROUS = REGISTRY.register("oofkirous", () -> new Potion("oofkirous", new MobEffectInstance(ModIlxModMobEffects.OOFKIROUS, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> GASGAS = REGISTRY.register("gasgas", () -> new Potion("gasgas", new MobEffectInstance(ModIlxModMobEffects.GASGAS, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> KILLS = REGISTRY.register("kills", () -> new Potion("kills", new MobEffectInstance(ModIlxModMobEffects.KILLS, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> SOTESTPOTION = REGISTRY.register("sotestpotion", () -> new Potion("sotestpotion", new MobEffectInstance(ModIlxModMobEffects.SOTESTPOTION, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> STRK_10 = REGISTRY.register("strk_10", () -> new Potion("strk_10", new MobEffectInstance(ModIlxModMobEffects.STRK_10, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> STRK_25 = REGISTRY.register("strk_25", () -> new Potion("strk_25", new MobEffectInstance(ModIlxModMobEffects.STRK_25, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> STRK_50 = REGISTRY.register("strk_50", () -> new Potion("strk_50", new MobEffectInstance(ModIlxModMobEffects.STRK_50, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> COOLDOWN = REGISTRY.register("cooldown", () -> new Potion("cooldown", new MobEffectInstance(ModIlxModMobEffects.COOLDOWN, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> GOLDENPOTION = REGISTRY.register("goldenpotion", () -> new Potion("goldenpotion", new MobEffectInstance(ModIlxModMobEffects.GOLDENPOTION, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> IMMUNETOMEGAROCK = REGISTRY.register("immunetomegarock", () -> new Potion("immunetomegarock", new MobEffectInstance(ModIlxModMobEffects.IMMUNETOMEGAROCK, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> YOURGONNAEXPLODE = REGISTRY.register("yourgonnaexplode", () -> new Potion("yourgonnaexplode", new MobEffectInstance(ModIlxModMobEffects.YOURGONNAEXPLODE, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> CONFUSHION = REGISTRY.register("confushion", () -> new Potion("confushion", new MobEffectInstance(ModIlxModMobEffects.CONFUSHION, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> K_250ILL = REGISTRY.register("k_250ill", () -> new Potion("k_250ill", new MobEffectInstance(ModIlxModMobEffects.K_250ILL, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> STOP = REGISTRY.register("stop", () -> new Potion("stop", new MobEffectInstance(ModIlxModMobEffects.STOP, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> MAILEDPOTION = REGISTRY.register("mailedpotion", () -> new Potion("mailedpotion", new MobEffectInstance(ModIlxModMobEffects.MAILEDPOTION, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> REAPERPOTION = REGISTRY.register("reaperpotion", () -> new Potion("reaperpotion", new MobEffectInstance(ModIlxModMobEffects.REAPERPOTION, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> DESPAWN = REGISTRY.register("despawn", () -> new Potion("despawn", new MobEffectInstance(ModIlxModMobEffects.DESPAWN, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> RAGEPOTION = REGISTRY.register("ragepotion", () -> new Potion("ragepotion", new MobEffectInstance(ModIlxModMobEffects.RAGEPOTION, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> SLAPCOOLDOWN = REGISTRY.register("slapcooldown", () -> new Potion("slapcooldown", new MobEffectInstance(ModIlxModMobEffects.SLAPCOOLDOWN, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> NEWKILL = REGISTRY.register("newkill", () -> new Potion("newkill", new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> NEWKILL_2 = REGISTRY.register("newkill_2", () -> new Potion("newkill_2", new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> HITTED = REGISTRY.register("hitted", () -> new Potion("hitted", new MobEffectInstance(ModIlxModMobEffects.HITTED, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> KILLSPAM = REGISTRY.register("killspam", () -> new Potion("killspam", new MobEffectInstance(ModIlxModMobEffects.KILLSPAM, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> KILLSPAM_2 = REGISTRY.register("killspam_2", () -> new Potion("killspam_2", new MobEffectInstance(ModIlxModMobEffects.KILLSPAM_2, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> NEWGEM = REGISTRY.register("newgem", () -> new Potion("newgem", new MobEffectInstance(ModIlxModMobEffects.NEWGEM, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> NEWGEM_2 = REGISTRY.register("newgem_2", () -> new Potion("newgem_2", new MobEffectInstance(ModIlxModMobEffects.NEWGEM_2, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> NEWGEM_3 = REGISTRY.register("newgem_3", () -> new Potion("newgem_3", new MobEffectInstance(ModIlxModMobEffects.NEWGEM_3, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> UNOREVERSEPOTION = REGISTRY.register("unoreversepotion", () -> new Potion("unoreversepotion", new MobEffectInstance(ModIlxModMobEffects.UNOREVERSEPOTION, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> TARGETPOTION = REGISTRY.register("targetpotion", () -> new Potion("targetpotion", new MobEffectInstance(ModIlxModMobEffects.TARGETPOTION, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> GOOFYSPIN = REGISTRY.register("goofyspin", () -> new Potion("goofyspin", new MobEffectInstance(ModIlxModMobEffects.GOOFYSPIN, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> COOLDOWN_2 = REGISTRY.register("cooldown_2", () -> new Potion("cooldown_2", new MobEffectInstance(ModIlxModMobEffects.COOLDOWN_2, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> BOBEFFECT = REGISTRY.register("bobeffect", () -> new Potion("bobeffect", new MobEffectInstance(ModIlxModMobEffects.BOBEFFECT, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> ROBEFFECT = REGISTRY.register("robeffect", () -> new Potion("robeffect", new MobEffectInstance(ModIlxModMobEffects.ROBEFFECT, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> PSYCOALERT = REGISTRY.register("psycoalert", () -> new Potion("psycoalert", new MobEffectInstance(ModIlxModMobEffects.PSYCOALERT, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> GRABMOMENT = REGISTRY.register("grabmoment", () -> new Potion("grabmoment", new MobEffectInstance(ModIlxModMobEffects.GRABMOMENT, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> NEWKILL_3 = REGISTRY.register("newkill_3", () -> new Potion("newkill_3", new MobEffectInstance(ModIlxModMobEffects.NEWKILL_3, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> KILLSPAM_3 = REGISTRY.register("killspam_3", () -> new Potion("killspam_3", new MobEffectInstance(ModIlxModMobEffects.KILLSPAM_3, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> SRKILLS = REGISTRY.register("srkills", () -> new Potion("srkills", new MobEffectInstance(ModIlxModMobEffects.SRKILLS, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> SLAPROYALEIN = REGISTRY.register("slaproyalein", () -> new Potion("slaproyalein", new MobEffectInstance(ModIlxModMobEffects.SLAPROYALEIN, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> HITTED_2 = REGISTRY.register("hitted_2", () -> new Potion("hitted_2", new MobEffectInstance(ModIlxModMobEffects.HITTED_2, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> ITEMS = REGISTRY.register("items", () -> new Potion("items", new MobEffectInstance(ModIlxModMobEffects.ITEMS, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> LEGENDARYEFFECT = REGISTRY.register("legendaryeffect", () -> new Potion("legendaryeffect", new MobEffectInstance(ModIlxModMobEffects.LEGENDARYEFFECT, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> SUSSSYYY = REGISTRY.register("susssyyy", () -> new Potion("susssyyy", new MobEffectInstance(ModIlxModMobEffects.SUSSSYYY, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> ANVILRAIN = REGISTRY.register("anvilrain", () -> new Potion("anvilrain", new MobEffectInstance(ModIlxModMobEffects.ANVILRAIN, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> KILLSGET_5 = REGISTRY.register("killsget_5", () -> new Potion("killsget_5", new MobEffectInstance(ModIlxModMobEffects.KILLSGET_5, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> NEWKILL_6 = REGISTRY.register("newkill_6", () -> new Potion("newkill_6", new MobEffectInstance(ModIlxModMobEffects.NEWKILL_6, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> COUNTERPOTION = REGISTRY.register("counterpotion", () -> new Potion("counterpotion", new MobEffectInstance(ModIlxModMobEffects.COUNTERPOTION, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> INVINCIBILITY = REGISTRY.register("invincibility", () -> new Potion("invincibility", new MobEffectInstance(ModIlxModMobEffects.INVINCIBILITY, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> BEACHBALLMAD = REGISTRY.register("beachballmad", () -> new Potion("beachballmad", new MobEffectInstance(ModIlxModMobEffects.BEACHBALLMAD, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> ICEFEET = REGISTRY.register("icefeet", () -> new Potion("icefeet", new MobEffectInstance(ModIlxModMobEffects.ICEFEET, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> TELEKINESIS = REGISTRY.register("telekinesis", () -> new Potion("telekinesis", new MobEffectInstance(ModIlxModMobEffects.TELEKINESIS, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> TELEKINESIS_ON = REGISTRY.register("telekinesis_on", () -> new Potion("telekinesis_on", new MobEffectInstance(ModIlxModMobEffects.TELEKINESIS_ON, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> NEWKILL_7 = REGISTRY.register("newkill_7", () -> new Potion("newkill_7", new MobEffectInstance(ModIlxModMobEffects.NEWKILL_7, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> ANTITIMIEFFECT = REGISTRY.register("antitimieffect", () -> new Potion("antitimieffect", new MobEffectInstance(ModIlxModMobEffects.ANTITIMIEFFECT, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> ARACHNOPHOBIA = REGISTRY.register("arachnophobia", () -> new Potion("arachnophobia", new MobEffectInstance(ModIlxModMobEffects.ARACHNOPHOBIA, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> ACHLUOPHOBIA = REGISTRY.register("achluophobia", () -> new Potion("achluophobia", new MobEffectInstance(ModIlxModMobEffects.ACHLUOPHOBIA, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> CLAUSTROPHOBIA = REGISTRY.register("claustrophobia", () -> new Potion("claustrophobia", new MobEffectInstance(ModIlxModMobEffects.CLAUSTROPHOBIA, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> ODONTOPHOBIA = REGISTRY.register("odontophobia", () -> new Potion("odontophobia", new MobEffectInstance(ModIlxModMobEffects.ODONTOPHOBIA, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> GELOTOPHOBIA = REGISTRY.register("gelotophobia", () -> new Potion("gelotophobia", new MobEffectInstance(ModIlxModMobEffects.GELOTOPHOBIA, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> PHARMACOPHOBIA = REGISTRY.register("pharmacophobia", () -> new Potion("pharmacophobia", new MobEffectInstance(ModIlxModMobEffects.PHARMACOPHOBIA, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> PYROPHOBIA = REGISTRY.register("pyrophobia", () -> new Potion("pyrophobia", new MobEffectInstance(ModIlxModMobEffects.PYROPHOBIA, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> TOXIPHOBIA = REGISTRY.register("toxiphobia", () -> new Potion("toxiphobia", new MobEffectInstance(ModIlxModMobEffects.TOXIPHOBIA, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> EXPLOSION = REGISTRY.register("explosion", () -> new Potion("explosion", new MobEffectInstance(ModIlxModMobEffects.EXPLOSION, 3600, 0, false, true)));
}
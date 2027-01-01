/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.modilx.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.EventPriority;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

import net.mcreator.modilx.entity.*;
import net.mcreator.modilx.ModIlxMod;

@EventBusSubscriber
public class ModIlxModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(Registries.ENTITY_TYPE, ModIlxMod.MODID);
	public static final DeferredHolder<EntityType<?>, EntityType<DocEntity>> DOC = register("doc", EntityType.Builder.<DocEntity>of(DocEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

			.notInPeaceful().sized(0.6f, 1.7f));
	public static final DeferredHolder<EntityType<?>, EntityType<SakuEntity>> SAKU = register("saku",
			EntityType.Builder.<SakuEntity>of(SakuEntity::new, MobCategory.AMBIENT).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.9f, 0.9f));
	public static final DeferredHolder<EntityType<?>, EntityType<TellervoEntity>> TELLERVO = register("tellervo",
			EntityType.Builder.<TellervoEntity>of(TellervoEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<FinlandEntity>> FINLAND = register("finland",
			EntityType.Builder.<FinlandEntity>of(FinlandEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<HETAEntity>> HETA = register("heta",
			EntityType.Builder.<HETAEntity>of(HETAEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<MuurkanutEntity>> MUURKANUT = register("muurkanut",
			EntityType.Builder.<MuurkanutEntity>of(MuurkanutEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<HaavaEntity>> HAAVA = register("haava",
			EntityType.Builder.<HaavaEntity>of(HaavaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.4f, 0.3f));
	public static final DeferredHolder<EntityType<?>, EntityType<KatraEntity>> KATRA = register("katra",
			EntityType.Builder.<KatraEntity>of(KatraEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(68).setUpdateInterval(3)

					.sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<PalikkaEntity>> PALIKKA = register("palikka",
			EntityType.Builder.<PalikkaEntity>of(PalikkaEntity::new, MobCategory.AMBIENT).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<TimiEntity>> TIMI = register("timi",
			EntityType.Builder.<TimiEntity>of(TimiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SakuentitiiittiEntity>> SAKUENTITIIITTI = register("sakuentitiiitti",
			EntityType.Builder.<SakuentitiiittiEntity>of(SakuentitiiittiEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<LolliEntity>> LOLLI = register("lolli",
			EntityType.Builder.<LolliEntity>of(LolliEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(72).setUpdateInterval(3)

					.notInPeaceful().sized(1f, 0.3f));
	public static final DeferredHolder<EntityType<?>, EntityType<ProemojiiEntity>> PROEMOJII = register("proemojii",
			EntityType.Builder.<ProemojiiEntity>of(ProemojiiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<VihaemojiEntity>> VIHAEMOJI = register("vihaemoji",
			EntityType.Builder.<VihaemojiEntity>of(VihaemojiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<NaamapettiEntity>> NAAMAPETTI = register("naamapetti",
			EntityType.Builder.<NaamapettiEntity>of(NaamapettiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<PalloEntity>> PALLO = register("pallo",
			EntityType.Builder.<PalloEntity>of(PalloEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<SauleusEntity>> SAULEUS = register("sauleus",
			EntityType.Builder.<SauleusEntity>of(SauleusEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<NokkaEntity>> NOKKA = register("nokka",
			EntityType.Builder.<NokkaEntity>of(NokkaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.4f, 0.25f));
	public static final DeferredHolder<EntityType<?>, EntityType<OtokkaEntity>> OTOKKA = register("otokka",
			EntityType.Builder.<OtokkaEntity>of(OtokkaEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.1f, 0.1f));
	public static final DeferredHolder<EntityType<?>, EntityType<SellingtyyppiEntity>> SELLINGTYYPPI = register("sellingtyyppi",
			EntityType.Builder.<SellingtyyppiEntity>of(SellingtyyppiEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<RakentajaEntity>> RAKENTAJA = register("rakentaja",
			EntityType.Builder.<RakentajaEntity>of(RakentajaEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<KaivostypiEntity>> KAIVOSTYPI = register("kaivostypi",
			EntityType.Builder.<KaivostypiEntity>of(KaivostypiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TnttykkiEntity>> TNTTYKKI = register("tnttykki",
			EntityType.Builder.<TnttykkiEntity>of(TnttykkiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.9f, 0.9f));
	public static final DeferredHolder<EntityType<?>, EntityType<SilmaEntity>> SILMA = register("silma",
			EntityType.Builder.<SilmaEntity>of(SilmaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<SilmakattoojotainEntity>> SILMAKATTOOJOTAIN = register("silmakattoojotain",
			EntityType.Builder.<SilmakattoojotainEntity>of(SilmakattoojotainEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<SilmakattooplayeriiEntity>> SILMAKATTOOPLAYERII = register("silmakattooplayerii",
			EntityType.Builder.<SilmakattooplayeriiEntity>of(SilmakattooplayeriiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<Silma3dEntity>> SILMA_3D = register("silma_3d",
			EntityType.Builder.<Silma3dEntity>of(Silma3dEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<NamnamkuulaEntity>> NAMNAMKUULA = register("namnamkuula",
			EntityType.Builder.<NamnamkuulaEntity>of(NamnamkuulaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<KaksnamEntity>> KAKSNAM = register("kaksnam",
			EntityType.Builder.<KaksnamEntity>of(KaksnamEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<OhoEntity>> OHO = register("oho", EntityType.Builder.<OhoEntity>of(OhoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

			.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<VihasilmaEntity>> VIHASILMA = register("vihasilma",
			EntityType.Builder.<VihasilmaEntity>of(VihasilmaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<KoripalloEntity>> KORIPALLO = register("koripallo",
			EntityType.Builder.<KoripalloEntity>of(KoripalloEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<SilmapettiEntity>> SILMAPETTI = register("silmapetti",
			EntityType.Builder.<SilmapettiEntity>of(SilmapettiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<JuoksevatkakatEntity>> JUOKSEVATKAKAT = register("juoksevatkakat",
			EntityType.Builder.<JuoksevatkakatEntity>of(JuoksevatkakatEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.6f, 0.3f));
	public static final DeferredHolder<EntityType<?>, EntityType<VesimelooniEntity>> VESIMELOONI = register("vesimelooni",
			EntityType.Builder.<VesimelooniEntity>of(VesimelooniEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.8f, 0.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<KjhvkgjgjgkgdcyrsrekuEntity>> KJHVKGJGJGKGDCYRSREKU = register("kjhvkgjgjgkgdcyrsreku",
			EntityType.Builder.<KjhvkgjgjgkgdcyrsrekuEntity>of(KjhvkgjgjgkgdcyrsrekuEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(15).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<LentavaaivoEntity>> LENTAVAAIVO = register("lentavaaivo",
			EntityType.Builder.<LentavaaivoEntity>of(LentavaaivoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.6f, 1.7f));
	public static final DeferredHolder<EntityType<?>, EntityType<CreepyhamahakkiEntity>> CREEPYHAMAHAKKI = register("creepyhamahakki",
			EntityType.Builder.<CreepyhamahakkiEntity>of(CreepyhamahakkiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<CreepyuiEntity>> CREEPYUI = register("creepyui",
			EntityType.Builder.<CreepyuiEntity>of(CreepyuiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(50).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<PahanaamaEntity>> PAHANAAMA = register("pahanaama",
			EntityType.Builder.<PahanaamaEntity>of(PahanaamaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.6f, 1.7f));
	public static final DeferredHolder<EntityType<?>, EntityType<PahatkadetEntity>> PAHATKADET = register("pahatkadet",
			EntityType.Builder.<PahatkadetEntity>of(PahatkadetEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<AaaaaaaaaaaaaaaaEntity>> AAAAAAAAAAAAAAAA = register("aaaaaaaaaaaaaaaa",
			EntityType.Builder.<AaaaaaaaaaaaaaaaEntity>of(AaaaaaaaaaaaaaaaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.4f, 0.7f));
	public static final DeferredHolder<EntityType<?>, EntityType<BabuEntity>> BABU = register("babu",
			EntityType.Builder.<BabuEntity>of(BabuEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<LongpoopEntity>> LONGPOOP = register("longpoop",
			EntityType.Builder.<LongpoopEntity>of(LongpoopEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<StivEntity>> STIV = register("stiv",
			EntityType.Builder.<StivEntity>of(StivEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(45).setUpdateInterval(3)

					.notInPeaceful().sized(2f, 3.7f));
	public static final DeferredHolder<EntityType<?>, EntityType<StivEntityProjectile>> STIV_PROJECTILE = register("projectile_stiv",
			EntityType.Builder.<StivEntityProjectile>of(StivEntityProjectile::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<AmogusEntity>> AMOGUS = register("amogus",
			EntityType.Builder.<AmogusEntity>of(AmogusEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(45).setUpdateInterval(3)

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<ImpostorEntity>> IMPOSTOR = register("impostor",
			EntityType.Builder.<ImpostorEntity>of(ImpostorEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(45).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TapleEntity>> TAPLE = register("taple",
			EntityType.Builder.<TapleEntity>of(TapleEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.7f, 2f));
	public static final DeferredHolder<EntityType<?>, EntityType<IngriEntity>> INGRI = register("ingri",
			EntityType.Builder.<IngriEntity>of(IngriEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.4f, 1.7f));
	public static final DeferredHolder<EntityType<?>, EntityType<VessanpytypuhdasEntity>> VESSANPYTYPUHDAS = register("vessanpytypuhdas",
			EntityType.Builder.<VessanpytypuhdasEntity>of(VessanpytypuhdasEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<VessanpytylikainenEntity>> VESSANPYTYLIKAINEN = register("vessanpytylikainen",
			EntityType.Builder.<VessanpytylikainenEntity>of(VessanpytylikainenEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<VessanpytylikavihaEntity>> VESSANPYTYLIKAVIHA = register("vessanpytylikaviha",
			EntityType.Builder.<VessanpytylikavihaEntity>of(VessanpytylikavihaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<OofiesEntity>> OOFIES = register("oofies",
			EntityType.Builder.<OofiesEntity>of(OofiesEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<AijaEntity>> AIJA = register("aija",
			EntityType.Builder.<AijaEntity>of(AijaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(94).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<ArsyEntity>> ARSY = register("arsy",
			EntityType.Builder.<ArsyEntity>of(ArsyEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<InhoEntity>> INHO = register("inho",
			EntityType.Builder.<InhoEntity>of(InhoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TosicringeEntity>> TOSICRINGE = register("tosicringe",
			EntityType.Builder.<TosicringeEntity>of(TosicringeEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(140).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<KarhunrautaEntity>> KARHUNRAUTA = register("karhunrauta",
			EntityType.Builder.<KarhunrautaEntity>of(KarhunrautaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(0.5f, 0.7f));
	public static final DeferredHolder<EntityType<?>, EntityType<KarhunrautaclosedEntity>> KARHUNRAUTACLOSED = register("karhunrautaclosed",
			EntityType.Builder.<KarhunrautaclosedEntity>of(KarhunrautaclosedEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SalamaentityEntity>> SALAMAENTITY = register("salamaentity",
			EntityType.Builder.<SalamaentityEntity>of(SalamaentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MagnetoEntity>> MAGNETO = register("magneto",
			EntityType.Builder.<MagnetoEntity>of(MagnetoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TableflipxdEntity>> TABLEFLIPXD = register("tableflipxd",
			EntityType.Builder.<TableflipxdEntity>of(TableflipxdEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<NjuubEntity>> NJUUB = register("njuub",
			EntityType.Builder.<NjuubEntity>of(NjuubEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(94).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<BlagueentityEntity>> BLAGUEENTITY = register("blagueentity",
			EntityType.Builder.<BlagueentityEntity>of(BlagueentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(94).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SnowEntity>> SNOW = register("snow",
			EntityType.Builder.<SnowEntity>of(SnowEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(94).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<AntimagnetooEntity>> ANTIMAGNETOO = register("antimagnetoo",
			EntityType.Builder.<AntimagnetooEntity>of(AntimagnetooEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MegarockentityEntity>> MEGAROCKENTITY = register("megarockentity",
			EntityType.Builder.<MegarockentityEntity>of(MegarockentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<StunentityEntity>> STUNENTITY = register("stunentity",
			EntityType.Builder.<StunentityEntity>of(StunentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<DetonatorentityEntity>> DETONATORENTITY = register("detonatorentity",
			EntityType.Builder.<DetonatorentityEntity>of(DetonatorentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<DreamEntity>> DREAM = register("dream",
			EntityType.Builder.<DreamEntity>of(DreamEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<BubbleEntity>> BUBBLE = register("bubble",
			EntityType.Builder.<BubbleEntity>of(BubbleEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<ThomasEntity>> THOMAS = register("thomas",
			EntityType.Builder.<ThomasEntity>of(ThomasEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<ConfusionentityEntity>> CONFUSIONENTITY = register("confusionentity",
			EntityType.Builder.<ConfusionentityEntity>of(ConfusionentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<DiceEntity>> DICE = register("dice",
			EntityType.Builder.<DiceEntity>of(DiceEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<RngEntity>> RNG = register("rng", EntityType.Builder.<RngEntity>of(RngEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

			.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<DominanceabilityentityEntity>> DOMINANCEABILITYENTITY = register("dominanceabilityentity",
			EntityType.Builder.<DominanceabilityentityEntity>of(DominanceabilityentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MailentityEntity>> MAILENTITY = register("mailentity",
			EntityType.Builder.<MailentityEntity>of(MailentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<DisarmentityEntity>> DISARMENTITY = register("disarmentity",
			EntityType.Builder.<DisarmentityEntity>of(DisarmentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<UltrainstrictentityEntity>> ULTRAINSTRICTENTITY = register("ultrainstrictentity",
			EntityType.Builder.<UltrainstrictentityEntity>of(UltrainstrictentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<ReaperEntity>> REAPER = register("reaper",
			EntityType.Builder.<ReaperEntity>of(ReaperEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<LarryEntity>> LARRY = register("larry",
			EntityType.Builder.<LarryEntity>of(LarryEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<StopentityEntity>> STOPENTITY = register("stopentity",
			EntityType.Builder.<StopentityEntity>of(StopentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SlowentityEntity>> SLOWENTITY = register("slowentity",
			EntityType.Builder.<SlowentityEntity>of(SlowentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<LarrynetityEntity>> LARRYNETITY = register("larrynetity",
			EntityType.Builder.<LarrynetityEntity>of(LarrynetityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<BubbleentityEntity>> BUBBLEENTITY = register("bubbleentity",
			EntityType.Builder.<BubbleentityEntity>of(BubbleentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<PresentEntity>> PRESENT = register("present",
			EntityType.Builder.<PresentEntity>of(PresentEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<PresentbaddEntity>> PRESENTBADD = register("presentbadd",
			EntityType.Builder.<PresentbaddEntity>of(PresentbaddEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<MittenentityEntity>> MITTENENTITY = register("mittenentity",
			EntityType.Builder.<MittenentityEntity>of(MittenentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MoaientityEntity>> MOAIENTITY = register("moaientity",
			EntityType.Builder.<MoaientityEntity>of(MoaientityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<AmbushentityEntity>> AMBUSHENTITY = register("ambushentity",
			EntityType.Builder.<AmbushentityEntity>of(AmbushentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<AmbususeentiryEntity>> AMBUSUSEENTIRY = register("ambususeentiry",
			EntityType.Builder.<AmbususeentiryEntity>of(AmbususeentiryEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<BusEntity>> BUS = register("bus", EntityType.Builder.<BusEntity>of(BusEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(78).setUpdateInterval(3)

			.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<BussiEntity>> BUSSI = register("bussi",
			EntityType.Builder.<BussiEntity>of(BussiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MeteoriittiEntity>> METEORIITTI = register("meteoriitti",
			EntityType.Builder.<MeteoriittiEntity>of(MeteoriittiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MeteoritiEntity>> METEORITI = register("meteoriti",
			EntityType.Builder.<MeteoritiEntity>of(MeteoritiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<KillsgetEntity>> KILLSGET = register("killsget",
			EntityType.Builder.<KillsgetEntity>of(KillsgetEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<GementityEntity>> GEMENTITY = register("gementity",
			EntityType.Builder.<GementityEntity>of(GementityEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<Gem2Entity>> GEM_2 = register("gem_2",
			EntityType.Builder.<Gem2Entity>of(Gem2Entity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<Gem3Entity>> GEM_3 = register("gem_3",
			EntityType.Builder.<Gem3Entity>of(Gem3Entity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<Kills50squareentityEntity>> KILLS_50SQUAREENTITY = register("kills_50squareentity",
			EntityType.Builder.<Kills50squareentityEntity>of(Kills50squareentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<UnoreverseyrEntity>> UNOREVERSEYR = register("unoreverseyr",
			EntityType.Builder.<UnoreverseyrEntity>of(UnoreverseyrEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TargetterEntity>> TARGETTER = register("targetter",
			EntityType.Builder.<TargetterEntity>of(TargetterEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<BrickuseentityEntity>> BRICKUSEENTITY = register("brickuseentity",
			EntityType.Builder.<BrickuseentityEntity>of(BrickuseentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<BrazilentityEntity>> BRAZILENTITY = register("brazilentity",
			EntityType.Builder.<BrazilentityEntity>of(BrazilentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<GoofyEntity>> GOOFY = register("goofy",
			EntityType.Builder.<GoofyEntity>of(GoofyEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<Goldenentity1Entity>> GOLDENENTITY_1 = register("goldenentity_1",
			EntityType.Builder.<Goldenentity1Entity>of(Goldenentity1Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<Goldenentity2Entity>> GOLDENENTITY_2 = register("goldenentity_2",
			EntityType.Builder.<Goldenentity2Entity>of(Goldenentity2Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<GoldeningriEntity>> GOLDENINGRI = register("goldeningri",
			EntityType.Builder.<GoldeningriEntity>of(GoldeningriEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<FlexailiaEntity>> FLEXAILIA = register("flexailia",
			EntityType.Builder.<FlexailiaEntity>of(FlexailiaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<Ambush2Entity>> AMBUSH_2 = register("ambush_2",
			EntityType.Builder.<Ambush2Entity>of(Ambush2Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<CnockbackentityEntity>> CNOCKBACKENTITY = register("cnockbackentity",
			EntityType.Builder.<CnockbackentityEntity>of(CnockbackentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SoundentityEntity>> SOUNDENTITY = register("soundentity",
			EntityType.Builder.<SoundentityEntity>of(SoundentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<AbilityentityEntity>> ABILITYENTITY = register("abilityentity",
			EntityType.Builder.<AbilityentityEntity>of(AbilityentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<UppayrEntity>> UPPAYR = register("uppayr",
			EntityType.Builder.<UppayrEntity>of(UppayrEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<HelperEntity>> HELPER = register("helper",
			EntityType.Builder.<HelperEntity>of(HelperEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<BobuserEntity>> BOBUSER = register("bobuser",
			EntityType.Builder.<BobuserEntity>of(BobuserEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<RobuserEntity>> ROBUSER = register("robuser",
			EntityType.Builder.<RobuserEntity>of(RobuserEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<GerbiiliEntity>> GERBIILI = register("gerbiili",
			EntityType.Builder.<GerbiiliEntity>of(GerbiiliEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.6f, 0.6f));
	public static final DeferredHolder<EntityType<?>, EntityType<TripmineentityEntity>> TRIPMINEENTITY = register("tripmineentity",
			EntityType.Builder.<TripmineentityEntity>of(TripmineentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(0.5f, 1.7f));
	public static final DeferredHolder<EntityType<?>, EntityType<UltrasupermegacarEntity>> ULTRASUPERMEGACAR = register("ultrasupermegacar",
			EntityType.Builder.<UltrasupermegacarEntity>of(UltrasupermegacarEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<DrretroEntity>> DRRETRO = register("drretro",
			EntityType.Builder.<DrretroEntity>of(DrretroEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<YamyEntity>> YAMY = register("yamy",
			EntityType.Builder.<YamyEntity>of(YamyEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<GOLMEMEMEMEMEMMMEntity>> GOLMEMEMEMEMEMMM = register("golmemememememmm",
			EntityType.Builder.<GOLMEMEMEMEMEMMMEntity>of(GOLMEMEMEMEMEMMMEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<BeachballentityEntity>> BEACHBALLENTITY = register("beachballentity",
			EntityType.Builder.<BeachballentityEntity>of(BeachballentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SlapthrowentityEntity>> SLAPTHROWENTITY = register("slapthrowentity",
			EntityType.Builder.<SlapthrowentityEntity>of(SlapthrowentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<AedudeEntity>> AEDUDE = register("aedude",
			EntityType.Builder.<AedudeEntity>of(AedudeEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<ElectricgroundEntity>> ELECTRICGROUND = register("electricground",
			EntityType.Builder.<ElectricgroundEntity>of(ElectricgroundEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(0.6f, 0.3f));
	public static final DeferredHolder<EntityType<?>, EntityType<EvilDoctorEntity>> EVIL_DOCTOR = register("evil_doctor",
			EntityType.Builder.<EvilDoctorEntity>of(EvilDoctorEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.6f, 1.95f));
	public static final DeferredHolder<EntityType<?>, EntityType<PikkuruinenriivioEntity>> PIKKURUINENRIIVIO = register("pikkuruinenriivio",
			EntityType.Builder.<PikkuruinenriivioEntity>of(PikkuruinenriivioEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.4f, 0.7f));
	public static final DeferredHolder<EntityType<?>, EntityType<PikkuruinenriivioplayersideEntity>> PIKKURUINENRIIVIOPLAYERSIDE = register("pikkuruinenriivioplayerside",
			EntityType.Builder.<PikkuruinenriivioplayersideEntity>of(PikkuruinenriivioplayersideEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.4f, 0.7f));
	public static final DeferredHolder<EntityType<?>, EntityType<BaldientityEntity>> BALDIENTITY = register("baldientity",
			EntityType.Builder.<BaldientityEntity>of(BaldientityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<ClonejebaitedEntity>> CLONEJEBAITED = register("clonejebaited",
			EntityType.Builder.<ClonejebaitedEntity>of(ClonejebaitedEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<GoofyhelperEntity>> GOOFYHELPER = register("goofyhelper",
			EntityType.Builder.<GoofyhelperEntity>of(GoofyhelperEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(16).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<Tnt10010110Entity>> TNT_10010110 = register("tnt_10010110",
			EntityType.Builder.<Tnt10010110Entity>of(Tnt10010110Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<HaahaEntity>> HAAHA = register("haaha",
			EntityType.Builder.<HaahaEntity>of(HaahaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.4f, 0.3f));
	public static final DeferredHolder<EntityType<?>, EntityType<TosiarsyEntity>> TOSIARSY = register("tosiarsy",
			EntityType.Builder.<TosiarsyEntity>of(TosiarsyEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<VartaEntity>> VARTA = register("varta",
			EntityType.Builder.<VartaEntity>of(VartaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<VartaEntityProjectile>> VARTA_PROJECTILE = register("projectile_varta",
			EntityType.Builder.<VartaEntityProjectile>of(VartaEntityProjectile::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<UjeeeetyyppiEntity>> UJEEEETYYPPI = register("ujeeeetyyppi",
			EntityType.Builder.<UjeeeetyyppiEntity>of(UjeeeetyyppiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<PallooProjectileEntity>> PALLOO_PROJECTILE = register("palloo_projectile",
			EntityType.Builder.<PallooProjectileEntity>of(PallooProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<ZausProjectileEntity>> ZAUS_PROJECTILE = register("zaus_projectile",
			EntityType.Builder.<ZausProjectileEntity>of(ZausProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<TntProjectileEntity>> TNT_PROJECTILE = register("tnt_projectile",
			EntityType.Builder.<TntProjectileEntity>of(TntProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<StrukturebulledProjectileEntity>> STRUKTUREBULLED_PROJECTILE = register("strukturebulled_projectile",
			EntityType.Builder.<StrukturebulledProjectileEntity>of(StrukturebulledProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<SinitntProjectileEntity>> SINITNT_PROJECTILE = register("sinitnt_projectile",
			EntityType.Builder.<SinitntProjectileEntity>of(SinitntProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<MandariinirangeditemProjectileEntity>> MANDARIINIRANGEDITEM_PROJECTILE = register("mandariinirangeditem_projectile",
			EntityType.Builder.<MandariinirangeditemProjectileEntity>of(MandariinirangeditemProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<ExplodestickProjectileEntity>> EXPLODESTICK_PROJECTILE = register("explodestick_projectile",
			EntityType.Builder.<ExplodestickProjectileEntity>of(ExplodestickProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<NotforProjectileEntity>> NOTFOR_PROJECTILE = register("notfor_projectile",
			EntityType.Builder.<NotforProjectileEntity>of(NotforProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<VioletballProjectileEntity>> VIOLETBALL_PROJECTILE = register("violetball_projectile",
			EntityType.Builder.<VioletballProjectileEntity>of(VioletballProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<GoldenballProjectileEntity>> GOLDENBALL_PROJECTILE = register("goldenball_projectile",
			EntityType.Builder.<GoldenballProjectileEntity>of(GoldenballProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<TaplerangetProjectileEntity>> TAPLERANGET_PROJECTILE = register("tapleranget_projectile",
			EntityType.Builder.<TaplerangetProjectileEntity>of(TaplerangetProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<UltrapotatoProjectileEntity>> ULTRAPOTATO_PROJECTILE = register("ultrapotato_projectile",
			EntityType.Builder.<UltrapotatoProjectileEntity>of(UltrapotatoProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<PipeshooterProjectileEntity>> PIPESHOOTER_PROJECTILE = register("pipeshooter_projectile",
			EntityType.Builder.<PipeshooterProjectileEntity>of(PipeshooterProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<SlapthrowProjectileEntity>> SLAPTHROW_PROJECTILE = register("slapthrow_projectile",
			EntityType.Builder.<SlapthrowProjectileEntity>of(SlapthrowProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<StunBallRangedProjectileEntity>> STUN_BALL_RANGED_PROJECTILE = register("stun_ball_ranged_projectile",
			EntityType.Builder.<StunBallRangedProjectileEntity>of(StunBallRangedProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<GunProjectileEntity>> GUN_PROJECTILE = register("gun_projectile",
			EntityType.Builder.<GunProjectileEntity>of(GunProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));

	// Start of user code block custom entities
	// End of user code block custom entities
	private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(ModIlxMod.MODID, registryname))));
	}

	@SubscribeEvent(priority = EventPriority.HIGHEST)
	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerEntity(Capabilities.Item.ENTITY, NJUUB.get(), (living, context) -> living.getCombinedInventory());
		event.registerEntity(Capabilities.Item.ENTITY, BLAGUEENTITY.get(), (living, context) -> living.getCombinedInventory());
		event.registerEntity(Capabilities.Item.ENTITY, SNOW.get(), (living, context) -> living.getCombinedInventory());
	}

	@SubscribeEvent
	public static void init(RegisterSpawnPlacementsEvent event) {
		DocEntity.init(event);
		SakuEntity.init(event);
		TellervoEntity.init(event);
		FinlandEntity.init(event);
		HETAEntity.init(event);
		MuurkanutEntity.init(event);
		HaavaEntity.init(event);
		KatraEntity.init(event);
		PalikkaEntity.init(event);
		TimiEntity.init(event);
		SakuentitiiittiEntity.init(event);
		LolliEntity.init(event);
		ProemojiiEntity.init(event);
		VihaemojiEntity.init(event);
		NaamapettiEntity.init(event);
		PalloEntity.init(event);
		SauleusEntity.init(event);
		NokkaEntity.init(event);
		OtokkaEntity.init(event);
		SellingtyyppiEntity.init(event);
		RakentajaEntity.init(event);
		KaivostypiEntity.init(event);
		TnttykkiEntity.init(event);
		SilmaEntity.init(event);
		SilmakattoojotainEntity.init(event);
		SilmakattooplayeriiEntity.init(event);
		Silma3dEntity.init(event);
		NamnamkuulaEntity.init(event);
		KaksnamEntity.init(event);
		OhoEntity.init(event);
		VihasilmaEntity.init(event);
		KoripalloEntity.init(event);
		SilmapettiEntity.init(event);
		JuoksevatkakatEntity.init(event);
		VesimelooniEntity.init(event);
		KjhvkgjgjgkgdcyrsrekuEntity.init(event);
		LentavaaivoEntity.init(event);
		CreepyhamahakkiEntity.init(event);
		CreepyuiEntity.init(event);
		PahanaamaEntity.init(event);
		PahatkadetEntity.init(event);
		AaaaaaaaaaaaaaaaEntity.init(event);
		BabuEntity.init(event);
		LongpoopEntity.init(event);
		StivEntity.init(event);
		AmogusEntity.init(event);
		ImpostorEntity.init(event);
		TapleEntity.init(event);
		IngriEntity.init(event);
		VessanpytypuhdasEntity.init(event);
		VessanpytylikainenEntity.init(event);
		VessanpytylikavihaEntity.init(event);
		OofiesEntity.init(event);
		AijaEntity.init(event);
		ArsyEntity.init(event);
		InhoEntity.init(event);
		TosicringeEntity.init(event);
		KarhunrautaEntity.init(event);
		KarhunrautaclosedEntity.init(event);
		SalamaentityEntity.init(event);
		MagnetoEntity.init(event);
		TableflipxdEntity.init(event);
		NjuubEntity.init(event);
		BlagueentityEntity.init(event);
		SnowEntity.init(event);
		AntimagnetooEntity.init(event);
		MegarockentityEntity.init(event);
		StunentityEntity.init(event);
		DetonatorentityEntity.init(event);
		DreamEntity.init(event);
		BubbleEntity.init(event);
		ThomasEntity.init(event);
		ConfusionentityEntity.init(event);
		DiceEntity.init(event);
		RngEntity.init(event);
		DominanceabilityentityEntity.init(event);
		MailentityEntity.init(event);
		DisarmentityEntity.init(event);
		UltrainstrictentityEntity.init(event);
		ReaperEntity.init(event);
		LarryEntity.init(event);
		StopentityEntity.init(event);
		SlowentityEntity.init(event);
		LarrynetityEntity.init(event);
		BubbleentityEntity.init(event);
		PresentEntity.init(event);
		PresentbaddEntity.init(event);
		MittenentityEntity.init(event);
		MoaientityEntity.init(event);
		AmbushentityEntity.init(event);
		AmbususeentiryEntity.init(event);
		BusEntity.init(event);
		BussiEntity.init(event);
		MeteoriittiEntity.init(event);
		MeteoritiEntity.init(event);
		KillsgetEntity.init(event);
		GementityEntity.init(event);
		Gem2Entity.init(event);
		Gem3Entity.init(event);
		Kills50squareentityEntity.init(event);
		UnoreverseyrEntity.init(event);
		TargetterEntity.init(event);
		BrickuseentityEntity.init(event);
		BrazilentityEntity.init(event);
		GoofyEntity.init(event);
		Goldenentity1Entity.init(event);
		Goldenentity2Entity.init(event);
		GoldeningriEntity.init(event);
		FlexailiaEntity.init(event);
		Ambush2Entity.init(event);
		CnockbackentityEntity.init(event);
		SoundentityEntity.init(event);
		AbilityentityEntity.init(event);
		UppayrEntity.init(event);
		HelperEntity.init(event);
		BobuserEntity.init(event);
		RobuserEntity.init(event);
		GerbiiliEntity.init(event);
		TripmineentityEntity.init(event);
		UltrasupermegacarEntity.init(event);
		DrretroEntity.init(event);
		YamyEntity.init(event);
		GOLMEMEMEMEMEMMMEntity.init(event);
		BeachballentityEntity.init(event);
		SlapthrowentityEntity.init(event);
		AedudeEntity.init(event);
		ElectricgroundEntity.init(event);
		EvilDoctorEntity.init(event);
		PikkuruinenriivioEntity.init(event);
		PikkuruinenriivioplayersideEntity.init(event);
		BaldientityEntity.init(event);
		ClonejebaitedEntity.init(event);
		GoofyhelperEntity.init(event);
		Tnt10010110Entity.init(event);
		HaahaEntity.init(event);
		TosiarsyEntity.init(event);
		VartaEntity.init(event);
		UjeeeetyyppiEntity.init(event);
	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(DOC.get(), DocEntity.createAttributes().build());
		event.put(SAKU.get(), SakuEntity.createAttributes().build());
		event.put(TELLERVO.get(), TellervoEntity.createAttributes().build());
		event.put(FINLAND.get(), FinlandEntity.createAttributes().build());
		event.put(HETA.get(), HETAEntity.createAttributes().build());
		event.put(MUURKANUT.get(), MuurkanutEntity.createAttributes().build());
		event.put(HAAVA.get(), HaavaEntity.createAttributes().build());
		event.put(KATRA.get(), KatraEntity.createAttributes().build());
		event.put(PALIKKA.get(), PalikkaEntity.createAttributes().build());
		event.put(TIMI.get(), TimiEntity.createAttributes().build());
		event.put(SAKUENTITIIITTI.get(), SakuentitiiittiEntity.createAttributes().build());
		event.put(LOLLI.get(), LolliEntity.createAttributes().build());
		event.put(PROEMOJII.get(), ProemojiiEntity.createAttributes().build());
		event.put(VIHAEMOJI.get(), VihaemojiEntity.createAttributes().build());
		event.put(NAAMAPETTI.get(), NaamapettiEntity.createAttributes().build());
		event.put(PALLO.get(), PalloEntity.createAttributes().build());
		event.put(SAULEUS.get(), SauleusEntity.createAttributes().build());
		event.put(NOKKA.get(), NokkaEntity.createAttributes().build());
		event.put(OTOKKA.get(), OtokkaEntity.createAttributes().build());
		event.put(SELLINGTYYPPI.get(), SellingtyyppiEntity.createAttributes().build());
		event.put(RAKENTAJA.get(), RakentajaEntity.createAttributes().build());
		event.put(KAIVOSTYPI.get(), KaivostypiEntity.createAttributes().build());
		event.put(TNTTYKKI.get(), TnttykkiEntity.createAttributes().build());
		event.put(SILMA.get(), SilmaEntity.createAttributes().build());
		event.put(SILMAKATTOOJOTAIN.get(), SilmakattoojotainEntity.createAttributes().build());
		event.put(SILMAKATTOOPLAYERII.get(), SilmakattooplayeriiEntity.createAttributes().build());
		event.put(SILMA_3D.get(), Silma3dEntity.createAttributes().build());
		event.put(NAMNAMKUULA.get(), NamnamkuulaEntity.createAttributes().build());
		event.put(KAKSNAM.get(), KaksnamEntity.createAttributes().build());
		event.put(OHO.get(), OhoEntity.createAttributes().build());
		event.put(VIHASILMA.get(), VihasilmaEntity.createAttributes().build());
		event.put(KORIPALLO.get(), KoripalloEntity.createAttributes().build());
		event.put(SILMAPETTI.get(), SilmapettiEntity.createAttributes().build());
		event.put(JUOKSEVATKAKAT.get(), JuoksevatkakatEntity.createAttributes().build());
		event.put(VESIMELOONI.get(), VesimelooniEntity.createAttributes().build());
		event.put(KJHVKGJGJGKGDCYRSREKU.get(), KjhvkgjgjgkgdcyrsrekuEntity.createAttributes().build());
		event.put(LENTAVAAIVO.get(), LentavaaivoEntity.createAttributes().build());
		event.put(CREEPYHAMAHAKKI.get(), CreepyhamahakkiEntity.createAttributes().build());
		event.put(CREEPYUI.get(), CreepyuiEntity.createAttributes().build());
		event.put(PAHANAAMA.get(), PahanaamaEntity.createAttributes().build());
		event.put(PAHATKADET.get(), PahatkadetEntity.createAttributes().build());
		event.put(AAAAAAAAAAAAAAAA.get(), AaaaaaaaaaaaaaaaEntity.createAttributes().build());
		event.put(BABU.get(), BabuEntity.createAttributes().build());
		event.put(LONGPOOP.get(), LongpoopEntity.createAttributes().build());
		event.put(STIV.get(), StivEntity.createAttributes().build());
		event.put(AMOGUS.get(), AmogusEntity.createAttributes().build());
		event.put(IMPOSTOR.get(), ImpostorEntity.createAttributes().build());
		event.put(TAPLE.get(), TapleEntity.createAttributes().build());
		event.put(INGRI.get(), IngriEntity.createAttributes().build());
		event.put(VESSANPYTYPUHDAS.get(), VessanpytypuhdasEntity.createAttributes().build());
		event.put(VESSANPYTYLIKAINEN.get(), VessanpytylikainenEntity.createAttributes().build());
		event.put(VESSANPYTYLIKAVIHA.get(), VessanpytylikavihaEntity.createAttributes().build());
		event.put(OOFIES.get(), OofiesEntity.createAttributes().build());
		event.put(AIJA.get(), AijaEntity.createAttributes().build());
		event.put(ARSY.get(), ArsyEntity.createAttributes().build());
		event.put(INHO.get(), InhoEntity.createAttributes().build());
		event.put(TOSICRINGE.get(), TosicringeEntity.createAttributes().build());
		event.put(KARHUNRAUTA.get(), KarhunrautaEntity.createAttributes().build());
		event.put(KARHUNRAUTACLOSED.get(), KarhunrautaclosedEntity.createAttributes().build());
		event.put(SALAMAENTITY.get(), SalamaentityEntity.createAttributes().build());
		event.put(MAGNETO.get(), MagnetoEntity.createAttributes().build());
		event.put(TABLEFLIPXD.get(), TableflipxdEntity.createAttributes().build());
		event.put(NJUUB.get(), NjuubEntity.createAttributes().build());
		event.put(BLAGUEENTITY.get(), BlagueentityEntity.createAttributes().build());
		event.put(SNOW.get(), SnowEntity.createAttributes().build());
		event.put(ANTIMAGNETOO.get(), AntimagnetooEntity.createAttributes().build());
		event.put(MEGAROCKENTITY.get(), MegarockentityEntity.createAttributes().build());
		event.put(STUNENTITY.get(), StunentityEntity.createAttributes().build());
		event.put(DETONATORENTITY.get(), DetonatorentityEntity.createAttributes().build());
		event.put(DREAM.get(), DreamEntity.createAttributes().build());
		event.put(BUBBLE.get(), BubbleEntity.createAttributes().build());
		event.put(THOMAS.get(), ThomasEntity.createAttributes().build());
		event.put(CONFUSIONENTITY.get(), ConfusionentityEntity.createAttributes().build());
		event.put(DICE.get(), DiceEntity.createAttributes().build());
		event.put(RNG.get(), RngEntity.createAttributes().build());
		event.put(DOMINANCEABILITYENTITY.get(), DominanceabilityentityEntity.createAttributes().build());
		event.put(MAILENTITY.get(), MailentityEntity.createAttributes().build());
		event.put(DISARMENTITY.get(), DisarmentityEntity.createAttributes().build());
		event.put(ULTRAINSTRICTENTITY.get(), UltrainstrictentityEntity.createAttributes().build());
		event.put(REAPER.get(), ReaperEntity.createAttributes().build());
		event.put(LARRY.get(), LarryEntity.createAttributes().build());
		event.put(STOPENTITY.get(), StopentityEntity.createAttributes().build());
		event.put(SLOWENTITY.get(), SlowentityEntity.createAttributes().build());
		event.put(LARRYNETITY.get(), LarrynetityEntity.createAttributes().build());
		event.put(BUBBLEENTITY.get(), BubbleentityEntity.createAttributes().build());
		event.put(PRESENT.get(), PresentEntity.createAttributes().build());
		event.put(PRESENTBADD.get(), PresentbaddEntity.createAttributes().build());
		event.put(MITTENENTITY.get(), MittenentityEntity.createAttributes().build());
		event.put(MOAIENTITY.get(), MoaientityEntity.createAttributes().build());
		event.put(AMBUSHENTITY.get(), AmbushentityEntity.createAttributes().build());
		event.put(AMBUSUSEENTIRY.get(), AmbususeentiryEntity.createAttributes().build());
		event.put(BUS.get(), BusEntity.createAttributes().build());
		event.put(BUSSI.get(), BussiEntity.createAttributes().build());
		event.put(METEORIITTI.get(), MeteoriittiEntity.createAttributes().build());
		event.put(METEORITI.get(), MeteoritiEntity.createAttributes().build());
		event.put(KILLSGET.get(), KillsgetEntity.createAttributes().build());
		event.put(GEMENTITY.get(), GementityEntity.createAttributes().build());
		event.put(GEM_2.get(), Gem2Entity.createAttributes().build());
		event.put(GEM_3.get(), Gem3Entity.createAttributes().build());
		event.put(KILLS_50SQUAREENTITY.get(), Kills50squareentityEntity.createAttributes().build());
		event.put(UNOREVERSEYR.get(), UnoreverseyrEntity.createAttributes().build());
		event.put(TARGETTER.get(), TargetterEntity.createAttributes().build());
		event.put(BRICKUSEENTITY.get(), BrickuseentityEntity.createAttributes().build());
		event.put(BRAZILENTITY.get(), BrazilentityEntity.createAttributes().build());
		event.put(GOOFY.get(), GoofyEntity.createAttributes().build());
		event.put(GOLDENENTITY_1.get(), Goldenentity1Entity.createAttributes().build());
		event.put(GOLDENENTITY_2.get(), Goldenentity2Entity.createAttributes().build());
		event.put(GOLDENINGRI.get(), GoldeningriEntity.createAttributes().build());
		event.put(FLEXAILIA.get(), FlexailiaEntity.createAttributes().build());
		event.put(AMBUSH_2.get(), Ambush2Entity.createAttributes().build());
		event.put(CNOCKBACKENTITY.get(), CnockbackentityEntity.createAttributes().build());
		event.put(SOUNDENTITY.get(), SoundentityEntity.createAttributes().build());
		event.put(ABILITYENTITY.get(), AbilityentityEntity.createAttributes().build());
		event.put(UPPAYR.get(), UppayrEntity.createAttributes().build());
		event.put(HELPER.get(), HelperEntity.createAttributes().build());
		event.put(BOBUSER.get(), BobuserEntity.createAttributes().build());
		event.put(ROBUSER.get(), RobuserEntity.createAttributes().build());
		event.put(GERBIILI.get(), GerbiiliEntity.createAttributes().build());
		event.put(TRIPMINEENTITY.get(), TripmineentityEntity.createAttributes().build());
		event.put(ULTRASUPERMEGACAR.get(), UltrasupermegacarEntity.createAttributes().build());
		event.put(DRRETRO.get(), DrretroEntity.createAttributes().build());
		event.put(YAMY.get(), YamyEntity.createAttributes().build());
		event.put(GOLMEMEMEMEMEMMM.get(), GOLMEMEMEMEMEMMMEntity.createAttributes().build());
		event.put(BEACHBALLENTITY.get(), BeachballentityEntity.createAttributes().build());
		event.put(SLAPTHROWENTITY.get(), SlapthrowentityEntity.createAttributes().build());
		event.put(AEDUDE.get(), AedudeEntity.createAttributes().build());
		event.put(ELECTRICGROUND.get(), ElectricgroundEntity.createAttributes().build());
		event.put(EVIL_DOCTOR.get(), EvilDoctorEntity.createAttributes().build());
		event.put(PIKKURUINENRIIVIO.get(), PikkuruinenriivioEntity.createAttributes().build());
		event.put(PIKKURUINENRIIVIOPLAYERSIDE.get(), PikkuruinenriivioplayersideEntity.createAttributes().build());
		event.put(BALDIENTITY.get(), BaldientityEntity.createAttributes().build());
		event.put(CLONEJEBAITED.get(), ClonejebaitedEntity.createAttributes().build());
		event.put(GOOFYHELPER.get(), GoofyhelperEntity.createAttributes().build());
		event.put(TNT_10010110.get(), Tnt10010110Entity.createAttributes().build());
		event.put(HAAHA.get(), HaahaEntity.createAttributes().build());
		event.put(TOSIARSY.get(), TosiarsyEntity.createAttributes().build());
		event.put(VARTA.get(), VartaEntity.createAttributes().build());
		event.put(UJEEEETYYPPI.get(), UjeeeetyyppiEntity.createAttributes().build());
	}
}
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.modilx.init;

import net.neoforged.neoforge.event.server.ServerAboutToStartEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.material.MaterialRules;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.Registry;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.Holder;

import net.mcreator.modilx.ModIlxMod;

import java.util.function.Function;
import java.util.List;
import java.util.ArrayList;

import com.mojang.datafixers.util.Pair;

@EventBusSubscriber
public class ModIlxModBiomes {
	public static final Identifier OVERWORLD_BIOMESOURCE_PRESET_ID = Identifier.withDefaultNamespace("overworld");
	public static final Identifier NETHER_BIOMESOURCE_PRESET_ID = Identifier.withDefaultNamespace("nether");
	private static boolean BOOTSTRAP_VALIDATION_PASSED = false;

	@SubscribeEvent
	public static void onCommonSetup(FMLCommonSetupEvent event) {
		BOOTSTRAP_VALIDATION_PASSED = true;
	}

	@SubscribeEvent
	public static void onServerAboutToStart(ServerAboutToStartEvent event) {
		HolderGetter<MaterialRule> materialRules = event.getServer().registryAccess().lookupOrThrow(Registries.MATERIAL_RULE);
		Registry<LevelStem> levelStemTypeRegistry = event.getServer().registryAccess().lookupOrThrow(Registries.LEVEL_STEM);
		for (LevelStem levelStem : levelStemTypeRegistry.stream().toList()) {
			Holder<DimensionType> dimensionType = levelStem.type();
			if (dimensionType.is(BuiltinDimensionTypes.NETHER) || dimensionType.is(BuiltinDimensionTypes.OVERWORLD)) {
				if (levelStem.generator() instanceof NoiseBasedChunkGenerator noiseGenerator) {
					if ((Object) noiseGenerator.generatorSettings().value() instanceof ModIlxModNoiseGeneratorSettings settings) {
						settings.setmod_ilxReferences(dimensionType, materialRules);
					} else {
						ModIlxMod.LOGGER.error("NoiseGeneratorSettings mixin of mod_ilx was not applied, custom biomes may not generate properly");
					}
				}
			}
		}
	}

	public static MaterialRule adaptMaterialRule(MaterialRule currentRuleSource, Holder<DimensionType> dimensionType, HolderGetter<MaterialRule> materialRules) {
		List<MaterialRule> customMaterialRules = new ArrayList<>();
		if (dimensionType.is(BuiltinDimensionTypes.OVERWORLD)) {
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "isopuubiom_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "extre_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "somo_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "vymmy_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "gd_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "kiemura_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "kaupunki_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "lollomaha_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "saulibiome_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "tohkola_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "silmabiome_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "gypryt_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "koripallobiome_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "vaarametsa_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "lallyrayr_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "vaikea_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "slapbattles_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "eludemazebiome_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "volcano_biome_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "magical_woods_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "timibiome_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "arsyla_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "ujeeforest_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "ujeala_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "lokko_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "kuuma_surface"))));
			customMaterialRules.add(MaterialRules.getRule(materialRules, ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath("mod_ilx", "sakubiom_surface"))));
		}
		if (customMaterialRules.isEmpty())
			return currentRuleSource;
		customMaterialRules.add(currentRuleSource);
		return MaterialRules.sequence(customMaterialRules);
	}

	public static <T> Climate.ParameterList<T> adaptPresetParameterList(Identifier idArg, Climate.ParameterList<T> originalList, Function<ResourceKey<Biome>, T> lookup) {
		if (!BOOTSTRAP_VALIDATION_PASSED)
			return originalList;
		if (idArg.equals(OVERWORLD_BIOMESOURCE_PRESET_ID))
			return ModIlxModBiomes.modifyOverworldParameterPoints(originalList, lookup);
		return originalList;
	}

	public static <T> Climate.ParameterList<T> modifyOverworldParameterPoints(Climate.ParameterList<T> originalList, Function<ResourceKey<Biome>, T> lookup) {
		List<Pair<Climate.ParameterPoint, T>> parameters = new ArrayList<>(originalList.values());
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.3133333333f, 0.4466666667f), Climate.Parameter.span(-0.38f, 0.38f), Climate.Parameter.span(0.13f, 0.89f), Climate.Parameter.span(0.42f, 1.18f),
				Climate.Parameter.point(0.0f), Climate.Parameter.span(-1.1497231353f, -0.3897231353f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "isopuubiom")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.3133333333f, 0.4466666667f), Climate.Parameter.span(-0.38f, 0.38f), Climate.Parameter.span(0.13f, 0.89f), Climate.Parameter.span(0.42f, 1.18f),
				Climate.Parameter.point(1.0f), Climate.Parameter.span(-1.1497231353f, -0.3897231353f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "isopuubiom")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-1.5f, -0.5f), Climate.Parameter.span(-0.5f, 0.5f), Climate.Parameter.span(0.56f, 1.56f), Climate.Parameter.span(-1.5f, -0.5f), Climate.Parameter.point(0.0f),
				Climate.Parameter.span(-1.0383663275f, -0.0383663275f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "extre")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-1.5f, -0.5f), Climate.Parameter.span(-0.5f, 0.5f), Climate.Parameter.span(0.56f, 1.56f), Climate.Parameter.span(-1.5f, -0.5f), Climate.Parameter.point(1.0f),
				Climate.Parameter.span(-1.0383663275f, -0.0383663275f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "extre")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.48f, 0.48f), Climate.Parameter.span(0.52f, 1.48f), Climate.Parameter.span(0.87f, 1.83f), Climate.Parameter.span(-0.08f, 0.88f), Climate.Parameter.point(0.0f),
				Climate.Parameter.span(-0.825260318f, 0.134739682f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "somo")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.48f, 0.48f), Climate.Parameter.span(0.52f, 1.48f), Climate.Parameter.span(0.87f, 1.83f), Climate.Parameter.span(-0.08f, 0.88f), Climate.Parameter.point(1.0f),
				Climate.Parameter.span(-0.825260318f, 0.134739682f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "somo")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.6f, 0.6f), Climate.Parameter.span(-0.6f, 0.6f), Climate.Parameter.span(-0.09f, 1.11f), Climate.Parameter.span(0.2f, 1.4f), Climate.Parameter.point(0.0f),
				Climate.Parameter.span(-1.2185743309f, -0.0185743309f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "vymmy")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.6f, 0.6f), Climate.Parameter.span(-0.6f, 0.6f), Climate.Parameter.span(-0.09f, 1.11f), Climate.Parameter.span(0.2f, 1.4f), Climate.Parameter.point(1.0f),
				Climate.Parameter.span(-1.2185743309f, -0.0185743309f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "vymmy")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.5f, 0.5f), Climate.Parameter.span(-0.5f, 0.5f), Climate.Parameter.span(0.01f, 1.01f), Climate.Parameter.span(0.3f, 1.3f), Climate.Parameter.point(0.0f),
				Climate.Parameter.span(0.1574020182f, 1.1574020182f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "gd")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.5f, 0.5f), Climate.Parameter.span(-0.5f, 0.5f), Climate.Parameter.span(0.01f, 1.01f), Climate.Parameter.span(0.3f, 1.3f), Climate.Parameter.point(1.0f),
				Climate.Parameter.span(0.1574020182f, 1.1574020182f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "gd")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.52f, 0.52f), Climate.Parameter.span(-0.52f, 0.52f), Climate.Parameter.span(-0.01f, 1.03f), Climate.Parameter.span(0.28f, 1.32f), Climate.Parameter.point(0.0f),
				Climate.Parameter.span(-0.4216020767f, 0.6183979233f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "kiemura")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.52f, 0.52f), Climate.Parameter.span(-0.52f, 0.52f), Climate.Parameter.span(-0.01f, 1.03f), Climate.Parameter.span(0.28f, 1.32f), Climate.Parameter.point(1.0f),
				Climate.Parameter.span(-0.4216020767f, 0.6183979233f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "kiemura")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.44f, 0.44f), Climate.Parameter.span(-0.44f, 0.44f), Climate.Parameter.span(0.07f, 0.95f), Climate.Parameter.span(0.36f, 1.24f), Climate.Parameter.point(0.0f),
				Climate.Parameter.span(-1.0149900236f, -0.1349900236f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "kaupunki")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.44f, 0.44f), Climate.Parameter.span(-0.44f, 0.44f), Climate.Parameter.span(0.07f, 0.95f), Climate.Parameter.span(0.36f, 1.24f), Climate.Parameter.point(1.0f),
				Climate.Parameter.span(-1.0149900236f, -0.1349900236f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "kaupunki")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.62f, 0.62f), Climate.Parameter.span(-0.62f, 0.62f), Climate.Parameter.span(-0.11f, 1.13f), Climate.Parameter.span(0.18f, 1.42f), Climate.Parameter.point(0.0f),
				Climate.Parameter.span(-0.1505647232f, 1.0894352768f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "lollomaha")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.62f, 0.62f), Climate.Parameter.span(-0.62f, 0.62f), Climate.Parameter.span(-0.11f, 1.13f), Climate.Parameter.span(0.18f, 1.42f), Climate.Parameter.point(1.0f),
				Climate.Parameter.span(-0.1505647232f, 1.0894352768f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "lollomaha")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.7f, 0.7f), Climate.Parameter.span(-0.7f, 0.7f), Climate.Parameter.span(-0.19f, 1.21f), Climate.Parameter.span(0.1f, 1.5f), Climate.Parameter.point(0.0f),
				Climate.Parameter.span(-0.5329741685f, 0.8670258315f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "saulibiome")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.7f, 0.7f), Climate.Parameter.span(-0.7f, 0.7f), Climate.Parameter.span(-0.19f, 1.21f), Climate.Parameter.span(0.1f, 1.5f), Climate.Parameter.point(1.0f),
				Climate.Parameter.span(-0.5329741685f, 0.8670258315f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "saulibiome")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.46f, 0.46f), Climate.Parameter.span(-0.46f, 0.46f), Climate.Parameter.span(0.05f, 0.97f), Climate.Parameter.span(0.34f, 1.26f), Climate.Parameter.point(0.0f),
				Climate.Parameter.span(-0.8325567817f, 0.0874432183f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "tohkola")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.46f, 0.46f), Climate.Parameter.span(-0.46f, 0.46f), Climate.Parameter.span(0.05f, 0.97f), Climate.Parameter.span(0.34f, 1.26f), Climate.Parameter.point(1.0f),
				Climate.Parameter.span(-0.8325567817f, 0.0874432183f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "tohkola")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-1.7f, -0.3f), Climate.Parameter.span(-0.7f, 0.7f), Climate.Parameter.span(-0.2f, 1.2f), Climate.Parameter.span(-0.1f, 1.3f), Climate.Parameter.point(0.0f),
				Climate.Parameter.span(0.2049230772f, 1.6049230772f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "silmabiome")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-1.7f, -0.3f), Climate.Parameter.span(-0.7f, 0.7f), Climate.Parameter.span(-0.2f, 1.2f), Climate.Parameter.span(-0.1f, 1.3f), Climate.Parameter.point(1.0f),
				Climate.Parameter.span(0.2049230772f, 1.6049230772f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "silmabiome")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.48f, 0.48f), Climate.Parameter.span(-0.48f, 0.48f), Climate.Parameter.span(0.03f, 0.99f), Climate.Parameter.span(0.22f, 1.18f), Climate.Parameter.point(0.0f),
				Climate.Parameter.span(-0.9531004013f, 0.0068995987f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "gypryt")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.48f, 0.48f), Climate.Parameter.span(-0.48f, 0.48f), Climate.Parameter.span(0.03f, 0.99f), Climate.Parameter.span(0.22f, 1.18f), Climate.Parameter.point(1.0f),
				Climate.Parameter.span(-0.9531004013f, 0.0068995987f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "gypryt")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.5f, 0.5f), Climate.Parameter.span(-0.5f, 0.5f), Climate.Parameter.span(0.01f, 1.01f), Climate.Parameter.span(0.3f, 1.3f), Climate.Parameter.point(0.0f),
				Climate.Parameter.span(-1.4561839636f, -0.4561839636f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "koripallobiome")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.5f, 0.5f), Climate.Parameter.span(-0.5f, 0.5f), Climate.Parameter.span(0.01f, 1.01f), Climate.Parameter.span(0.3f, 1.3f), Climate.Parameter.point(1.0f),
				Climate.Parameter.span(-1.4561839636f, -0.4561839636f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "koripallobiome")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-2f, 2f), Climate.Parameter.span(-2f, 1.8f), Climate.Parameter.span(-1.49f, 2f), Climate.Parameter.span(-1.2f, 2f), Climate.Parameter.point(0.0f),
				Climate.Parameter.span(-2f, 1.5127798099f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "vaarametsa")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-2f, 2f), Climate.Parameter.span(-2f, 1.8f), Climate.Parameter.span(-1.49f, 2f), Climate.Parameter.span(-1.2f, 2f), Climate.Parameter.point(1.0f),
				Climate.Parameter.span(-2f, 1.5127798099f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "vaarametsa")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.7f, 0.7f), Climate.Parameter.span(-0.7f, 0.7f), Climate.Parameter.span(-0.19f, 1.21f), Climate.Parameter.span(0.1f, 1.5f), Climate.Parameter.point(0.0f),
				Climate.Parameter.span(0.1467905149f, 1.5467905149f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "lallyrayr")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.7f, 0.7f), Climate.Parameter.span(-0.7f, 0.7f), Climate.Parameter.span(-0.19f, 1.21f), Climate.Parameter.span(0.1f, 1.5f), Climate.Parameter.point(1.0f),
				Climate.Parameter.span(0.1467905149f, 1.5467905149f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "lallyrayr")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.3f, 0.3f), Climate.Parameter.span(-0.3f, 0.3f), Climate.Parameter.span(0.21f, 0.81f), Climate.Parameter.span(0.6f, 1.2f), Climate.Parameter.point(0.0f),
				Climate.Parameter.span(-1.1947846901f, -0.5947846901f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "vaikea")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.3f, 0.3f), Climate.Parameter.span(-0.3f, 0.3f), Climate.Parameter.span(0.21f, 0.81f), Climate.Parameter.span(0.6f, 1.2f), Climate.Parameter.point(1.0f),
				Climate.Parameter.span(-1.1947846901f, -0.5947846901f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "vaikea")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.3333333333f, 0.4666666667f), Climate.Parameter.span(-1.4f, -0.6f), Climate.Parameter.span(0.11f, 0.91f), Climate.Parameter.span(0.5f, 1.3f),
				Climate.Parameter.point(0.0f), Climate.Parameter.span(-0.2347107277f, 0.5652892723f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "slapbattles")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.3333333333f, 0.4666666667f), Climate.Parameter.span(-1.4f, -0.6f), Climate.Parameter.span(0.11f, 0.91f), Climate.Parameter.span(0.5f, 1.3f),
				Climate.Parameter.point(1.0f), Climate.Parameter.span(-0.2347107277f, 0.5652892723f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "slapbattles")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.2f, 0.2f), Climate.Parameter.span(-0.2f, 0.2f), Climate.Parameter.span(0.31f, 0.71f), Climate.Parameter.span(0.6f, 1f), Climate.Parameter.point(0.0f),
				Climate.Parameter.span(0.7826562422f, 1.1826562422f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "eludemazebiome")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.2f, 0.2f), Climate.Parameter.span(-0.2f, 0.2f), Climate.Parameter.span(0.31f, 0.71f), Climate.Parameter.span(0.6f, 1f), Climate.Parameter.point(1.0f),
				Climate.Parameter.span(0.7826562422f, 1.1826562422f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "eludemazebiome")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-1.4f, 1.4f), Climate.Parameter.span(-1.4f, 1.4f), Climate.Parameter.span(-0.89f, 1.91f), Climate.Parameter.span(-0.5f, 2f), Climate.Parameter.point(0.0f),
				Climate.Parameter.span(-2f, 0.6802329407f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "volcano_biome")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-1.4f, 1.4f), Climate.Parameter.span(-1.4f, 1.4f), Climate.Parameter.span(-0.89f, 1.91f), Climate.Parameter.span(-0.5f, 2f), Climate.Parameter.point(1.0f),
				Climate.Parameter.span(-2f, 0.6802329407f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "volcano_biome")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-1.1333333333f, 1.2666666667f), Climate.Parameter.span(-1.2f, 1.2f), Climate.Parameter.span(-0.69f, 1.71f), Climate.Parameter.span(-0.3f, 2f),
				Climate.Parameter.point(0.0f), Climate.Parameter.span(-0.441660819f, 1.958339181f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "magical_woods")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-1.1333333333f, 1.2666666667f), Climate.Parameter.span(-1.2f, 1.2f), Climate.Parameter.span(-0.69f, 1.71f), Climate.Parameter.span(-0.3f, 2f),
				Climate.Parameter.point(1.0f), Climate.Parameter.span(-0.441660819f, 1.958339181f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "magical_woods")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.3333333333f, 0.4666666667f), Climate.Parameter.span(-1.2f, -0.4f), Climate.Parameter.span(0.11f, 0.91f), Climate.Parameter.span(0.1f, 0.9f),
				Climate.Parameter.point(0.0f), Climate.Parameter.span(-0.3313434453f, 0.4686565547f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "timibiome")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.3333333333f, 0.4666666667f), Climate.Parameter.span(-1.2f, -0.4f), Climate.Parameter.span(0.11f, 0.91f), Climate.Parameter.span(0.1f, 0.9f),
				Climate.Parameter.point(1.0f), Climate.Parameter.span(-0.3313434453f, 0.4686565547f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "timibiome")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.4f, 0.4f), Climate.Parameter.span(-0.4f, 0.4f), Climate.Parameter.span(0.11f, 0.91f), Climate.Parameter.span(0.4f, 1.2f), Climate.Parameter.point(0.0f),
				Climate.Parameter.span(0.0448381288f, 0.8448381288f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "arsyla")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.4f, 0.4f), Climate.Parameter.span(-0.4f, 0.4f), Climate.Parameter.span(0.11f, 0.91f), Climate.Parameter.span(0.4f, 1.2f), Climate.Parameter.point(1.0f),
				Climate.Parameter.span(0.0448381288f, 0.8448381288f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "arsyla")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.34f, 0.34f), Climate.Parameter.span(-0.34f, 0.34f), Climate.Parameter.span(0.19f, 0.87f), Climate.Parameter.span(0.26f, 0.94f), Climate.Parameter.point(0.0f),
				Climate.Parameter.span(-0.5956635471f, 0.0843364529f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "ujeeforest")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.34f, 0.34f), Climate.Parameter.span(-0.34f, 0.34f), Climate.Parameter.span(0.19f, 0.87f), Climate.Parameter.span(0.26f, 0.94f), Climate.Parameter.point(1.0f),
				Climate.Parameter.span(-0.5956635471f, 0.0843364529f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "ujeeforest")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.48f, 0.48f), Climate.Parameter.span(-0.48f, 0.48f), Climate.Parameter.span(0.02f, 0.98f), Climate.Parameter.span(0.52f, 1.48f), Climate.Parameter.point(0.0f),
				Climate.Parameter.span(-0.4174563974f, 0.5425436026f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "ujeala")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.48f, 0.48f), Climate.Parameter.span(-0.48f, 0.48f), Climate.Parameter.span(0.02f, 0.98f), Climate.Parameter.span(0.52f, 1.48f), Climate.Parameter.point(1.0f),
				Climate.Parameter.span(-0.4174563974f, 0.5425436026f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "ujeala")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.7333333333f, 0.8666666667f), Climate.Parameter.span(-0.2f, 1.4f), Climate.Parameter.span(-0.42f, 1.18f), Climate.Parameter.span(-0.6f, 1f),
				Climate.Parameter.point(0.0f), Climate.Parameter.span(0.1678089322f, 1.7678089322f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "lokko")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.7333333333f, 0.8666666667f), Climate.Parameter.span(-0.2f, 1.4f), Climate.Parameter.span(-0.42f, 1.18f), Climate.Parameter.span(-0.6f, 1f),
				Climate.Parameter.point(1.0f), Climate.Parameter.span(0.1678089322f, 1.7678089322f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "lokko")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(0.6f, 1.4f), Climate.Parameter.span(-1.2f, -0.4f), Climate.Parameter.span(0.11f, 0.91f), Climate.Parameter.span(0.4f, 1.2f), Climate.Parameter.point(0.0f),
				Climate.Parameter.span(-0.6613463666f, 0.1386536334f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "kuuma")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(0.6f, 1.4f), Climate.Parameter.span(-1.2f, -0.4f), Climate.Parameter.span(0.11f, 0.91f), Climate.Parameter.span(0.4f, 1.2f), Climate.Parameter.point(1.0f),
				Climate.Parameter.span(-0.6613463666f, 0.1386536334f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "kuuma")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.22f, 0.62f), Climate.Parameter.span(-1.22f, -0.38f), Climate.Parameter.span(0.1f, 0.94f), Climate.Parameter.span(0.38f, 1.22f), Climate.Parameter.point(0.0f),
				Climate.Parameter.span(-0.6072625237f, 0.2327374763f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "sakubiom")))));
		parameters.add(new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span(-0.22f, 0.62f), Climate.Parameter.span(-1.22f, -0.38f), Climate.Parameter.span(0.1f, 0.94f), Climate.Parameter.span(0.38f, 1.22f), Climate.Parameter.point(1.0f),
				Climate.Parameter.span(-0.6072625237f, 0.2327374763f), 0), lookup.apply(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mod_ilx", "sakubiom")))));
		return new Climate.ParameterList<>(parameters);
	}

	public interface ModIlxModNoiseGeneratorSettings {
		void setmod_ilxReferences(Holder<DimensionType> dimensionType, HolderGetter<MaterialRule> materialRules);
	}
}
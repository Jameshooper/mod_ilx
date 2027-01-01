/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.modilx.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.gamerules.GameRuleTypeVisitor;
import net.minecraft.world.level.gamerules.GameRuleType;
import net.minecraft.world.level.gamerules.GameRuleCategory;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.core.registries.Registries;

import net.mcreator.modilx.ModIlxMod;

import com.mojang.serialization.Codec;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.BoolArgumentType;

public class ModIlxModGameRules {
	public static final DeferredRegister<GameRule<?>> REGISTRY = DeferredRegister.create(Registries.GAME_RULE, ModIlxMod.MODID);
	public static DeferredHolder<GameRule<?>, GameRule<Integer>> KUULSKUT = registerInteger("kuulskut", GameRuleCategory.SPAWNING, 0);
	public static DeferredHolder<GameRule<?>, GameRule<Boolean>> BUYRANDOMITEMS = registerBoolean("buyrandomitems", GameRuleCategory.MISC, false);
	public static DeferredHolder<GameRule<?>, GameRule<Boolean>> CUSTOMDEATHSOUNDS = registerBoolean("customdeathsounds", GameRuleCategory.PLAYER, false);
	public static DeferredHolder<GameRule<?>, GameRule<Boolean>> CANSTEALKILLS = registerBoolean("canstealkills", GameRuleCategory.PLAYER, false);
	public static DeferredHolder<GameRule<?>, GameRule<Boolean>> SPAWN_SLAPISLAND = registerBoolean("spawn_slapisland", GameRuleCategory.SPAWNING, true);
	public static DeferredHolder<GameRule<?>, GameRule<Boolean>> DISABLE_50KILLS_SCREEN = registerBoolean("disable_50kills_screen", GameRuleCategory.PLAYER, false);
	public static DeferredHolder<GameRule<?>, GameRule<Boolean>> ANTI_TIMI_SYSTEM_GAME_RULE = registerBoolean("anti_timi_system_game_rule", GameRuleCategory.PLAYER, true);
	public static DeferredHolder<GameRule<?>, GameRule<Boolean>> KUULAPAIVANEW = registerBoolean("kuulapaivanew", GameRuleCategory.MOBS, false);

	private static DeferredHolder<GameRule<?>, GameRule<Boolean>> registerBoolean(String registryname, GameRuleCategory category, boolean value) {
		return REGISTRY.register(registryname, () -> new GameRule<>(category, GameRuleType.BOOL, BoolArgumentType.bool(), GameRuleTypeVisitor::visitBoolean, Codec.BOOL, b -> b ? 1 : 0, value, FeatureFlagSet.of()));
	}

	private static DeferredHolder<GameRule<?>, GameRule<Integer>> registerInteger(String registryname, GameRuleCategory category, int value) {
		return REGISTRY.register(registryname, () -> new GameRule<>(category, GameRuleType.INT, IntegerArgumentType.integer(Integer.MIN_VALUE, Integer.MAX_VALUE), GameRuleTypeVisitor::visitInteger,
				Codec.intRange(Integer.MIN_VALUE, Integer.MAX_VALUE), i -> i, value, FeatureFlagSet.of()));
	}
}
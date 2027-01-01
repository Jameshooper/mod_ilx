package net.mcreator.modilx.world;

import net.minecraftforge.fml.common.ObfuscationReflectionHelper;

import net.minecraft.world.GameRules;

import net.mcreator.modilx.ModIlxModElements;

import java.lang.reflect.Method;

@ModIlxModElements.ModElement.Tag
public class AntiTimiSystemGameRuleGameRule extends ModIlxModElements.ModElement {
	public static final GameRules.RuleKey<GameRules.BooleanValue> gamerule = GameRules.register("antiTimiSystemGameRule", GameRules.Category.PLAYER,
			create(true));

	public AntiTimiSystemGameRuleGameRule(ModIlxModElements instance) {
		super(instance, 1948);
	}

	public static GameRules.RuleType<GameRules.BooleanValue> create(boolean defaultValue) {
		try {
			Method createGameruleMethod = ObfuscationReflectionHelper.findMethod(GameRules.BooleanValue.class, "func_223568_b", boolean.class);
			createGameruleMethod.setAccessible(true);
			return (GameRules.RuleType<GameRules.BooleanValue>) createGameruleMethod.invoke(null, defaultValue);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}

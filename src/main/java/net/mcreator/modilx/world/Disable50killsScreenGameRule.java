package net.mcreator.modilx.world;

import net.minecraftforge.fml.common.ObfuscationReflectionHelper;

import net.minecraft.world.GameRules;

import net.mcreator.modilx.ModIlxModElements;

import java.lang.reflect.Method;

@ModIlxModElements.ModElement.Tag
public class Disable50killsScreenGameRule extends ModIlxModElements.ModElement {
	public static final GameRules.RuleKey<GameRules.BooleanValue> gamerule = GameRules.register("disable50killsScreen", GameRules.Category.PLAYER,
			create(false));

	public Disable50killsScreenGameRule(ModIlxModElements instance) {
		super(instance, 1931);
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

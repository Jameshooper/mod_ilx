package net.mcreator.modilx.world;

import net.minecraftforge.fml.common.ObfuscationReflectionHelper;

import net.minecraft.world.GameRules;

import net.mcreator.modilx.ModIlxModElements;

import java.lang.reflect.Method;

@ModIlxModElements.ModElement.Tag
public class KuulskutGameRule extends ModIlxModElements.ModElement {
	public static final GameRules.RuleKey<GameRules.IntegerValue> gamerule = GameRules.register("kuulskut", GameRules.Category.SPAWNING, create(0));

	public KuulskutGameRule(ModIlxModElements instance) {
		super(instance, 784);
	}

	public static GameRules.RuleType<GameRules.IntegerValue> create(int defaultValue) {
		try {
			Method createGameruleMethod = ObfuscationReflectionHelper.findMethod(GameRules.IntegerValue.class, "func_223559_b", int.class);
			createGameruleMethod.setAccessible(true);
			return (GameRules.RuleType<GameRules.IntegerValue>) createGameruleMethod.invoke(null, defaultValue);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}

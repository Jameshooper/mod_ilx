package net.mcreator.modilx.mixin;

import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.Holder;

import net.mcreator.modilx.init.ModIlxModBiomes;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;

@Mixin(NoiseGeneratorSettings.class)
public class NoiseGeneratorSettingsMixin implements ModIlxModBiomes.ModIlxModNoiseGeneratorSettings {
	@Unique
	private Holder<DimensionType> mod_ilx_dimensionTypeReference;
	@Unique
	private HolderGetter<MaterialRule> mod_ilx_materialRuleLookup;

	@WrapMethod(method = "materialRule")
	public Holder<MaterialRule> materialRule(Operation<Holder<MaterialRule>> original) {
		Holder<MaterialRule> retval = original.call();
		if (this.mod_ilx_dimensionTypeReference != null) {
			retval = Holder.direct(ModIlxModBiomes.adaptMaterialRule(retval.value(), this.mod_ilx_dimensionTypeReference, this.mod_ilx_materialRuleLookup));
		}
		return retval;
	}

	@Override
	public void setmod_ilxReferences(Holder<DimensionType> dimensionType, HolderGetter<MaterialRule> materialRules) {
		this.mod_ilx_dimensionTypeReference = dimensionType;
		this.mod_ilx_materialRuleLookup = materialRules;
	}
}
package net.mcreator.modilx.block;

import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.effect.MobEffects;

public class NornoumBlock extends FlowerBlock {
	public NornoumBlock(BlockBehaviour.Properties properties) {
		super(MobEffects.SATURATION, 0, properties.mapColor(MapColor.PLANT).sound(SoundType.GRASS).instabreak().speedFactor(0.8f).noCollision().offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.POPPED));
	}
}
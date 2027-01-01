package net.mcreator.modilx.block;

import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.effect.MobEffects;

public class IssoojjuttuBlock extends FlowerBlock {
	public IssoojjuttuBlock(BlockBehaviour.Properties properties) {
		super(MobEffects.SATURATION, 0, properties.mapColor(MapColor.PLANT).sound(SoundType.GRASS).strength(0.5f, 4.5f).noCollision().offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.POPPED));
	}
}
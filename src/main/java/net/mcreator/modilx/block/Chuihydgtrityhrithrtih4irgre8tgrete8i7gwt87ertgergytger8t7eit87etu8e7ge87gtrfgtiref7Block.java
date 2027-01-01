package net.mcreator.modilx.block;

import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class Chuihydgtrityhrithrtih4irgre8tgrete8i7gwt87ertgergytger8t7eit87etu8e7ge87gtrfgtiref7Block extends Block {
	public Chuihydgtrityhrithrtih4irgre8tgrete8i7gwt87ertgergytger8t7eit87etu8e7ge87gtrfgtiref7Block(BlockBehaviour.Properties properties) {
		super(properties.strength(1f, 55f).requiresCorrectToolForDrops().noCollision().speedFactor(1.2f).pushReaction(PushReaction.POPPED).instrument(NoteBlockInstrument.BASEDRUM));
	}

	@Override
	public int getLightDampening(BlockState state) {
		return 15;
	}
}
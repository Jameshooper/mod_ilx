package net.mcreator.modilx.item;

import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.component.UseRemainder;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.core.component.DataComponents;

import net.mcreator.modilx.procedures.KaljaaFoodEatenProcedure;
import net.mcreator.modilx.init.ModIlxModItems;

@EventBusSubscriber
public class KaljaaItem extends Item {
	public KaljaaItem(Item.Properties properties) {
		super(properties.food((new FoodProperties.Builder()).nutrition(-1).saturationModifier(0f).alwaysEdible().build(), Consumables.defaultDrink().consumeSeconds(3.5F).build()));
	}

	@SubscribeEvent
	public static void modifyItemComponents(ModifyDefaultComponentsEvent event) {
		event.modify(ModIlxModItems.KALJAA.get(), (builder, _, _) -> builder.set(DataComponents.USE_REMAINDER, new UseRemainder(new ItemStackTemplate(ModIlxModItems.TYHJAPULLO.get()))));
	}

	@Override
	public float getDestroySpeed(ItemStack itemstack, BlockState state) {
		return 0f;
	}

	@Override
	public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
		ItemStack usedItemstack = itemstack.copy();
		ItemStack retval = super.finishUsingItem(itemstack, world, entity);
		KaljaaFoodEatenProcedure.execute(world, entity);
		return retval;
	}
}
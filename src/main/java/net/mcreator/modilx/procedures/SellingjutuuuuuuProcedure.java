package net.mcreator.modilx.procedures;

import net.neoforged.neoforge.transfer.item.ItemUtil;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.common.extensions.ILevelExtension;
import net.neoforged.neoforge.capabilities.Capabilities;

import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.Container;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModItems;

public class SellingjutuuuuuuProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 4).getCount() < 64 && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getItem() == ModIlxModItems.LAKALA.get()
				&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 4).getCount() <= 63 && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 4).copy()).getItem() == ModIlxModItems.RAHA_1000.get()
						|| (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 4).copy()).getItem() == Blocks.AIR.asItem())) {
			if (world instanceof ServerLevel _serverLevel) {
				BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
				if (_be instanceof Container _container) {
					_container.removeItem(0, 1);
				}
			}
			if (world instanceof ServerLevel _serverLevel) {
				BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
				if (_be instanceof Container _container) {
					ItemStack _setstack = new ItemStack(ModIlxModItems.RAHA_1000.get()).copy();
					_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 4).getCount() + 1);
					_container.setItem(4, _setstack);
				}
			}
		}
		if (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 5).getCount() < 64 && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).copy()).getItem() == ModIlxModItems.LYIKGRYYSTALLYTLI.get()
				&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 5).getCount() <= 63 && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 5).copy()).getItem() == ModIlxModItems.RAHA_50000.get()
						|| (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 5).copy()).getItem() == Blocks.AIR.asItem())) {
			if (world instanceof ServerLevel _serverLevel) {
				BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
				if (_be instanceof Container _container) {
					_container.removeItem(1, 1);
				}
			}
			if (world instanceof ServerLevel _serverLevel) {
				BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
				if (_be instanceof Container _container) {
					ItemStack _setstack = new ItemStack(ModIlxModItems.RAHA_50000.get()).copy();
					_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 5).getCount() + 1);
					_container.setItem(5, _setstack);
				}
			}
		}
		if (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 6).getCount() < 64 && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).copy()).getItem() == ModIlxModItems.PETTILIETTI.get()
				&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 6).getCount() <= 63 && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 6).copy()).getItem() == ModIlxModItems.RAHA_100.get()
						|| (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 6).copy()).getItem() == Blocks.AIR.asItem())) {
			if (world instanceof ServerLevel _serverLevel) {
				BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
				if (_be instanceof Container _container) {
					_container.removeItem(2, 1);
				}
			}
			if (world instanceof ServerLevel _serverLevel) {
				BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
				if (_be instanceof Container _container) {
					ItemStack _setstack = new ItemStack(ModIlxModItems.RAHA_100.get()).copy();
					_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 6).getCount() + 1);
					_container.setItem(6, _setstack);
				}
			}
		}
		if (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 7).getCount() < 64 && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 3).copy()).getItem() == ModIlxModItems.NOKKAITEM.get()
				&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 7).getCount() <= 63 && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 7).copy()).getItem() == ModIlxModItems.RAHA_100.get()
						|| (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 7).copy()).getItem() == Blocks.AIR.asItem())
				&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 8).getCount() <= 63 && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 8).copy()).getItem() == ModIlxModItems.RAHA_10.get()
						|| (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 8).copy()).getItem() == Blocks.AIR.asItem())) {
			if (world instanceof ServerLevel _serverLevel) {
				BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
				if (_be instanceof Container _container) {
					_container.removeItem(3, 1);
				}
			}
			if (world instanceof ServerLevel _serverLevel) {
				BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
				if (_be instanceof Container _container) {
					ItemStack _setstack = new ItemStack(ModIlxModItems.RAHA_100.get()).copy();
					_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 7).getCount() + 1);
					_container.setItem(7, _setstack);
				}
			}
			if (world instanceof ServerLevel _serverLevel) {
				BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
				if (_be instanceof Container _container) {
					ItemStack _setstack = new ItemStack(ModIlxModItems.RAHA_10.get()).copy();
					_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 8).getCount() + 1);
					_container.setItem(8, _setstack);
				}
			}
		}
	}

	private static ItemStack itemFromBlockInventory(LevelAccessor world, BlockPos pos, int slot) {
		if (world instanceof ILevelExtension ext) {
			ResourceHandler<ItemResource> itemHandler = ext.getCapability(Capabilities.Item.BLOCK, pos, null);
			if (itemHandler != null)
				return ItemUtil.getStack(itemHandler, slot);
		}
		return ItemStack.EMPTY;
	}
}
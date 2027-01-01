package net.mcreator.modilx.procedures;

import net.neoforged.neoforge.transfer.item.ItemUtil;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.common.extensions.ILevelExtension;
import net.neoforged.neoforge.capabilities.Capabilities;

import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.Container;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModItems;
import net.mcreator.modilx.init.ModIlxModGameRules;
import net.mcreator.modilx.init.ModIlxModBlocks;

public class LuckyspinProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if ((world instanceof ServerLevel _serverLevelGR0 && _serverLevelGR0.getGameRules().get(ModIlxModGameRules.BUYRANDOMITEMS.get())) == true) {
			if ((itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getItem() == ModIlxModItems.RAHA_1000.get() && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).copy()).getItem() == Blocks.AIR.asItem()) {
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
					if (_be instanceof Container _container) {
						_container.removeItem(0, 1);
					}
				}
				if (Math.random() < 0.2) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.ULTRASUGAR.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				} else if (Math.random() < 0.4) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.RAHA_500.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				} else if (Math.random() < 0.6) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.LASKA.get()).copy();
							_setstack.setCount(3);
							_container.setItem(1, _setstack);
						}
					}
				} else if (Math.random() < 0.8) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.POMPPUJALAT_BOOTS.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				} else {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(Items.NAME_TAG).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				}
			}
			if ((itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getItem() == ModIlxModItems.RAHA_5000.get() && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).copy()).getItem() == Blocks.AIR.asItem()) {
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
					if (_be instanceof Container _container) {
						_container.removeItem(0, 1);
					}
				}
				if (Math.random() < 0.2) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.KILLSTREAK.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				} else if (Math.random() < 0.4) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.NOPEEBOOOTS_BOOTS.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				} else if (Math.random() < 0.6) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.ELEKTRIKKIYR.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				} else if (Math.random() < 0.8) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.SILLITIKKU.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				} else {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.SILMOONI.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				}
			}
			if ((itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getItem() == ModIlxModItems.RAHA_10000.get() && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).copy()).getItem() == Blocks.AIR.asItem()) {
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
					if (_be instanceof Container _container) {
						_container.removeItem(0, 1);
					}
				}
				if (Math.random() < 0.2) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.ELEKTRIKKIYR.get()).copy();
							_setstack.setCount(3);
							_container.setItem(1, _setstack);
						}
					}
				} else if (Math.random() < 0.4) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.ULTIMATEPIK.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				} else if (Math.random() < 0.6) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.BLOCKSTICK.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				} else if (Math.random() < 0.8) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.WOAH.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				} else {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.TABLEFLIP.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				}
			}
			if ((itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getItem() == ModIlxModItems.RAHA_50000.get() && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).copy()).getItem() == Blocks.AIR.asItem()) {
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
					if (_be instanceof Container _container) {
						_container.removeItem(0, 1);
					}
				}
				if (Math.random() < 0.2) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.LYIKGRYYSTALLYTLI.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				} else if (Math.random() < 0.4) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModBlocks.SUOJELUBLOCKLVL_2.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				} else if (Math.random() < 0.6) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.WOAH.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				} else if (Math.random() < 0.8) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.RAKETIREPU_CHESTPLATE.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				} else {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.EXPLODESTICK.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				}
			}
			if ((itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getItem() == ModIlxModItems.RAHA_500000.get() && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).copy()).getItem() == Blocks.AIR.asItem()) {
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
					if (_be instanceof Container _container) {
						_container.removeItem(0, 1);
					}
				}
				if (Math.random() < 0.2) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.GODSSWORD.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				} else if (Math.random() < 0.4) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModBlocks.SUOJELUBLOCKLVL_3.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				} else if (Math.random() < 0.6) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.OVERKILL.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				} else if (Math.random() < 0.8) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.GLOWELEKTRONIIKKA.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				} else {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.ERRO_RTOOL.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				}
			}
			if ((itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getItem() == ModIlxModItems.RAHA_1000.get() && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).copy()).getItem() == Blocks.AIR.asItem()) {
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
					if (_be instanceof Container _container) {
						_container.removeItem(0, 1);
					}
				}
				if (Math.random() < 0.2) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.ALAROLA.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				} else if (Math.random() < 0.4) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.ICESWORD.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				} else if (Math.random() < 0.6) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModBlocks.FEIKKISOLARTOMATOMUUSSI.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
				} else if (Math.random() < 0.8) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.ELEKTRONIIKKA.get()).copy();
							_setstack.setCount(5);
							_container.setItem(1, _setstack);
						}
					}
				} else {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.NOPEEHAKKU.get()).copy();
							_setstack.setCount(1);
							_container.setItem(1, _setstack);
						}
					}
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
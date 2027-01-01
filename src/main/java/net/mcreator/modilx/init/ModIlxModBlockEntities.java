/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.modilx.init;

import net.neoforged.neoforge.transfer.item.WorldlyContainerWrapper;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.modilx.block.entity.*;
import net.mcreator.modilx.ModIlxMod;

@EventBusSubscriber
public class ModIlxModBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, ModIlxMod.MODID);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<JokuBlockEntity>> JOKU = register("joku", ModIlxModBlocks.JOKU, JokuBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MergemakhineBlockEntity>> MERGEMAKHINE = register("mergemakhine", ModIlxModBlocks.MERGEMAKHINE, MergemakhineBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SuojelublockBlockEntity>> SUOJELUBLOCK = register("suojelublock", ModIlxModBlocks.SUOJELUBLOCK, SuojelublockBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<Suojelublocklvl2BlockEntity>> SUOJELUBLOCKLVL_2 = register("suojelublocklvl_2", ModIlxModBlocks.SUOJELUBLOCKLVL_2, Suojelublocklvl2BlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ElektroniikkapoutaBlockEntity>> ELEKTRONIIKKAPOUTA = register("elektroniikkapouta", ModIlxModBlocks.ELEKTRONIIKKAPOUTA, ElektroniikkapoutaBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ElektraBlockEntity>> ELEKTRA = register("elektra", ModIlxModBlocks.ELEKTRA, ElektraBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<Suojelublocklvl3BlockEntity>> SUOJELUBLOCKLVL_3 = register("suojelublocklvl_3", ModIlxModBlocks.SUOJELUBLOCKLVL_3, Suojelublocklvl3BlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<LuckyblockBlockEntity>> LUCKYBLOCK = register("luckyblock", ModIlxModBlocks.LUCKYBLOCK, LuckyblockBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<VendimgmachineBlockEntity>> VENDIMGMACHINE = register("vendimgmachine", ModIlxModBlocks.VENDIMGMACHINE, VendimgmachineBlockEntity::new);

	// Start of user code block custom block entities
	// End of user code block custom block entities
	private static <T extends BlockEntity> DeferredHolder<BlockEntityType<?>, BlockEntityType<T>> register(String registryname, DeferredHolder<Block, Block> block, BlockEntityType.BlockEntitySupplier<T> supplier) {
		return REGISTRY.register(registryname, () -> new BlockEntityType(supplier, block.get()));
	}

	@SubscribeEvent
	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerBlockEntity(Capabilities.Item.BLOCK, JOKU.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Fluid.BLOCK, JOKU.get(), (blockEntity, side) -> blockEntity.getFluidTank());
		event.registerBlockEntity(Capabilities.Item.BLOCK, MERGEMAKHINE.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Energy.BLOCK, MERGEMAKHINE.get(), (blockEntity, side) -> blockEntity.getEnergyStorage());
		event.registerBlockEntity(Capabilities.Item.BLOCK, SUOJELUBLOCK.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, SUOJELUBLOCKLVL_2.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, ELEKTRONIIKKAPOUTA.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, ELEKTRA.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Fluid.BLOCK, ELEKTRA.get(), (blockEntity, side) -> blockEntity.getFluidTank());
		event.registerBlockEntity(Capabilities.Item.BLOCK, SUOJELUBLOCKLVL_3.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, LUCKYBLOCK.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, VENDIMGMACHINE.get(), WorldlyContainerWrapper::new);
	}
}
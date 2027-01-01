/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.modilx.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;

import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.core.registries.Registries;
import net.minecraft.client.Minecraft;

import net.mcreator.modilx.world.inventory.*;
import net.mcreator.modilx.network.MenuStateUpdateMessage;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class ModIlxModMenus {
	public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(Registries.MENU, ModIlxMod.MODID);
	public static final DeferredHolder<MenuType<?>, MenuType<KommantMenu>> KOMMANT = REGISTRY.register("kommant", () -> IMenuTypeExtension.create(KommantMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<UiuMenu>> UIU = REGISTRY.register("uiu", () -> IMenuTypeExtension.create(UiuMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<MergemakhineeeQUIMenu>> MERGEMAKHINEEE_QUI = REGISTRY.register("mergemakhineee_qui", () -> IMenuTypeExtension.create(MergemakhineeeQUIMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<KauppaMenu>> KAUPPA = REGISTRY.register("kauppa", () -> IMenuTypeExtension.create(KauppaMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<Suojel1Menu>> SUOJEL_1 = REGISTRY.register("suojel_1", () -> IMenuTypeExtension.create(Suojel1Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<Sellingqui1Menu>> SELLINGQUI_1 = REGISTRY.register("sellingqui_1", () -> IMenuTypeExtension.create(Sellingqui1Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<GypryMenu>> GYPRY = REGISTRY.register("gypry", () -> IMenuTypeExtension.create(GypryMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ElektraguiMenu>> ELEKTRAGUI = REGISTRY.register("elektragui", () -> IMenuTypeExtension.create(ElektraguiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<Suojel3Menu>> SUOJEL_3 = REGISTRY.register("suojel_3", () -> IMenuTypeExtension.create(Suojel3Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<Suojellvl4Menu>> SUOJELLVL_4 = REGISTRY.register("suojellvl_4", () -> IMenuTypeExtension.create(Suojellvl4Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<RewardquiMenu>> REWARDQUI = REGISTRY.register("rewardqui", () -> IMenuTypeExtension.create(RewardquiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<AaaaaaasMenu>> AAAAAAAS = REGISTRY.register("aaaaaaas", () -> IMenuTypeExtension.create(AaaaaaasMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<LuckMenu>> LUCK = REGISTRY.register("luck", () -> IMenuTypeExtension.create(LuckMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ModmenuMenu>> MODMENU = REGISTRY.register("modmenu", () -> IMenuTypeExtension.create(ModmenuMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<MailedMenu>> MAILED = REGISTRY.register("mailed", () -> IMenuTypeExtension.create(MailedMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<Rewardqui2Menu>> REWARDQUI_2 = REGISTRY.register("rewardqui_2", () -> IMenuTypeExtension.create(Rewardqui2Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<RewardhitsMenu>> REWARDHITS = REGISTRY.register("rewardhits", () -> IMenuTypeExtension.create(RewardhitsMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<Rewardhits2Menu>> REWARDHITS_2 = REGISTRY.register("rewardhits_2", () -> IMenuTypeExtension.create(Rewardhits2Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<RewardkillsMenu>> REWARDKILLS = REGISTRY.register("rewardkills", () -> IMenuTypeExtension.create(RewardkillsMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<Modmenu2Menu>> MODMENU_2 = REGISTRY.register("modmenu_2", () -> IMenuTypeExtension.create(Modmenu2Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<CreditsquiMenu>> CREDITSQUI = REGISTRY.register("creditsqui", () -> IMenuTypeExtension.create(CreditsquiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<Buycredits10Menu>> BUYCREDITS_10 = REGISTRY.register("buycredits_10", () -> IMenuTypeExtension.create(Buycredits10Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<BuykillsmenuMenu>> BUYKILLSMENU = REGISTRY.register("buykillsmenu", () -> IMenuTypeExtension.create(BuykillsmenuMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<Do1Menu>> DO_1 = REGISTRY.register("do_1", () -> IMenuTypeExtension.create(Do1Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<VendingmachineguiMenu>> VENDINGMACHINEGUI = REGISTRY.register("vendingmachinegui", () -> IMenuTypeExtension.create(VendingmachineguiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<TimiOnJokuMenu>> TIMI_ON_JOKU = REGISTRY.register("timi_on_joku", () -> IMenuTypeExtension.create(TimiOnJokuMenu::new));

	public interface MenuAccessor {
		Map<String, Object> getMenuState();

		Map<Integer, Slot> getSlots();

		default void sendMenuStateUpdate(Player player, int elementType, String name, Object elementState, boolean needClientUpdate) {
			getMenuState().put(elementType + ":" + name, elementState);
			if (player instanceof ServerPlayer serverPlayer) {
				PacketDistributor.sendToPlayer(serverPlayer, new MenuStateUpdateMessage(elementType, name, elementState));
			} else if (player.level().isClientSide()) {
				if (Minecraft.getInstance().gui.screen() instanceof ModIlxModScreens.ScreenAccessor accessor && needClientUpdate)
					accessor.updateMenuState(elementType, name, elementState);
				ClientPacketDistributor.sendToServer(new MenuStateUpdateMessage(elementType, name, elementState));
			}
		}

		default <T> T getMenuState(int elementType, String name, T defaultValue) {
			try {
				return (T) getMenuState().getOrDefault(elementType + ":" + name, defaultValue);
			} catch (ClassCastException e) {
				return defaultValue;
			}
		}
	}

	public interface BoundBlock {
		Class<? extends AbstractContainerMenu> getBoundMenuClass();
	}
}
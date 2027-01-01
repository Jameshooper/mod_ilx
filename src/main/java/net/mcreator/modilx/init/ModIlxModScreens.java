/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.modilx.init;

import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.modilx.client.gui.*;

@EventBusSubscriber(Dist.CLIENT)
public class ModIlxModScreens {
	@SubscribeEvent
	public static void clientLoad(RegisterMenuScreensEvent event) {
		event.register(ModIlxModMenus.KOMMANT.get(), KommantScreen::new);
		event.register(ModIlxModMenus.UIU.get(), UiuScreen::new);
		event.register(ModIlxModMenus.MERGEMAKHINEEE_QUI.get(), MergemakhineeeQUIScreen::new);
		event.register(ModIlxModMenus.KAUPPA.get(), KauppaScreen::new);
		event.register(ModIlxModMenus.SUOJEL_1.get(), Suojel1Screen::new);
		event.register(ModIlxModMenus.SELLINGQUI_1.get(), Sellingqui1Screen::new);
		event.register(ModIlxModMenus.GYPRY.get(), GypryScreen::new);
		event.register(ModIlxModMenus.ELEKTRAGUI.get(), ElektraguiScreen::new);
		event.register(ModIlxModMenus.SUOJEL_3.get(), Suojel3Screen::new);
		event.register(ModIlxModMenus.SUOJELLVL_4.get(), Suojellvl4Screen::new);
		event.register(ModIlxModMenus.REWARDQUI.get(), RewardquiScreen::new);
		event.register(ModIlxModMenus.AAAAAAAS.get(), AaaaaaasScreen::new);
		event.register(ModIlxModMenus.LUCK.get(), LuckScreen::new);
		event.register(ModIlxModMenus.MODMENU.get(), ModmenuScreen::new);
		event.register(ModIlxModMenus.MAILED.get(), MailedScreen::new);
		event.register(ModIlxModMenus.REWARDQUI_2.get(), Rewardqui2Screen::new);
		event.register(ModIlxModMenus.REWARDHITS.get(), RewardhitsScreen::new);
		event.register(ModIlxModMenus.REWARDHITS_2.get(), Rewardhits2Screen::new);
		event.register(ModIlxModMenus.REWARDKILLS.get(), RewardkillsScreen::new);
		event.register(ModIlxModMenus.MODMENU_2.get(), Modmenu2Screen::new);
		event.register(ModIlxModMenus.CREDITSQUI.get(), CreditsquiScreen::new);
		event.register(ModIlxModMenus.BUYCREDITS_10.get(), Buycredits10Screen::new);
		event.register(ModIlxModMenus.BUYKILLSMENU.get(), BuykillsmenuScreen::new);
		event.register(ModIlxModMenus.DO_1.get(), Do1Screen::new);
		event.register(ModIlxModMenus.VENDINGMACHINEGUI.get(), VendingmachineguiScreen::new);
		event.register(ModIlxModMenus.TIMI_ON_JOKU.get(), TimiOnJokuScreen::new);
	}

	public interface ScreenAccessor {
		void updateMenuState(int elementType, String name, Object elementState);
	}
}
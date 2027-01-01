/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.modilx.init;

import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;

import net.mcreator.modilx.network.*;

import com.mojang.blaze3d.platform.InputConstants;

@EventBusSubscriber(Dist.CLIENT)
public class ModIlxModKeyMappings {
	public static final KeyMapping Y = new KeyMapping("key.mod_ilx.y",

			InputConstants.KEY_Y, KeyMapping.Category.MISC) {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ClientPacketDistributor.sendToServer(new YMessage(0, 0));
				YMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping UPAIL = new KeyMapping("key.mod_ilx.upail",

			InputConstants.KEY_U, KeyMapping.Category.MISC) {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ClientPacketDistributor.sendToServer(new UpailMessage(0, 0));
				UpailMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping AA = new KeyMapping("key.mod_ilx.aa",

			InputConstants.KEY_A, KeyMapping.Category.MISC) {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ClientPacketDistributor.sendToServer(new AaMessage(0, 0));
				AaMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping RATSKU = new KeyMapping("key.mod_ilx.ratsku",

			InputConstants.KEY_C, KeyMapping.Category.MISC) {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ClientPacketDistributor.sendToServer(new RatskuMessage(0, 0));
				RatskuMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping REWARD = new KeyMapping("key.mod_ilx.reward",

			InputConstants.KEY_I, KeyMapping.Category.MISC) {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ClientPacketDistributor.sendToServer(new RewardMessage(0, 0));
				RewardMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping KILLS_75 = new KeyMapping("key.mod_ilx.kills_75",

			InputConstants.KEY_F, KeyMapping.Category.MISC) {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ClientPacketDistributor.sendToServer(new Kills75Message(0, 0));
				Kills75Message.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping MODMENUBIND = new KeyMapping("key.mod_ilx.modmenubind",

			InputConstants.KEY_X, KeyMapping.Category.MISC) {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ClientPacketDistributor.sendToServer(new ModmenubindMessage(0, 0));
				ModmenubindMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping HITGUIOPENER = new KeyMapping("key.mod_ilx.hitguiopener",

			InputConstants.KEY_0, KeyMapping.Category.MISC) {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ClientPacketDistributor.sendToServer(new HitguiopenerMessage(0, 0));
				HitguiopenerMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping REWARDKILLAYR = new KeyMapping("key.mod_ilx.rewardkillayr",

			InputConstants.KEY_Z, KeyMapping.Category.MISC) {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ClientPacketDistributor.sendToServer(new RewardkillayrMessage(0, 0));
				RewardkillayrMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping H = new KeyMapping("key.mod_ilx.h",

			InputConstants.KEY_H, KeyMapping.Category.MISC) {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ClientPacketDistributor.sendToServer(new HMessage(0, 0));
				HMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping K = new KeyMapping("key.mod_ilx.k",

			InputConstants.KEY_K, KeyMapping.Category.MISC) {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ClientPacketDistributor.sendToServer(new KMessage(0, 0));
				KMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping TROLLBUTTON = new KeyMapping("key.mod_ilx.trollbutton",

			InputConstants.KEY_L, KeyMapping.Category.MISC) {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ClientPacketDistributor.sendToServer(new TrollbuttonMessage(0, 0));
				TrollbuttonMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping TABTAAAB = new KeyMapping("key.mod_ilx.tabtaaab",

			InputConstants.KEY_TAB, KeyMapping.Category.MISC) {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ClientPacketDistributor.sendToServer(new TabtaaabMessage(0, 0));
				TabtaaabMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping TELEKINESIS_POWER = new KeyMapping("key.mod_ilx.telekinesis_power",

			InputConstants.KEY_R, KeyMapping.Category.MISC) {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ClientPacketDistributor.sendToServer(new TelekinesisPowerMessage(0, 0));
				TelekinesisPowerMessage.pressAction(Minecraft.getInstance().player, 0, 0);
				TELEKINESIS_POWER_LASTPRESS = System.currentTimeMillis();
			} else if (isDownOld != isDown && !isDown) {
				int dt = (int) (System.currentTimeMillis() - TELEKINESIS_POWER_LASTPRESS);
				ClientPacketDistributor.sendToServer(new TelekinesisPowerMessage(1, dt));
				TelekinesisPowerMessage.pressAction(Minecraft.getInstance().player, 1, dt);
			}
			isDownOld = isDown;
		}
	};
	private static long TELEKINESIS_POWER_LASTPRESS = 0;

	@SubscribeEvent
	public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
		event.register(Y);
		event.register(UPAIL);
		event.register(AA);
		event.register(RATSKU);
		event.register(REWARD);
		event.register(KILLS_75);
		event.register(MODMENUBIND);
		event.register(HITGUIOPENER);
		event.register(REWARDKILLAYR);
		event.register(H);
		event.register(K);
		event.register(TROLLBUTTON);
		event.register(TABTAAAB);
		event.register(TELEKINESIS_POWER);
	}

	@EventBusSubscriber(Dist.CLIENT)
	public static class KeyEventListener {
		@SubscribeEvent
		public static void onClientTick(ClientTickEvent.Post event) {
			if (Minecraft.getInstance().gui.screen() == null) {
				Y.consumeClick();
				UPAIL.consumeClick();
				AA.consumeClick();
				RATSKU.consumeClick();
				REWARD.consumeClick();
				KILLS_75.consumeClick();
				MODMENUBIND.consumeClick();
				HITGUIOPENER.consumeClick();
				REWARDKILLAYR.consumeClick();
				H.consumeClick();
				K.consumeClick();
				TROLLBUTTON.consumeClick();
				TABTAAAB.consumeClick();
				TELEKINESIS_POWER.consumeClick();
			}
		}
	}
}
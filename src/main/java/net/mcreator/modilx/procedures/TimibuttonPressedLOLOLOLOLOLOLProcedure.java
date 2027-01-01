package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.modilx.network.ModIlxModVariables;

public class TimibuttonPressedLOLOLOLOLOLOLProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		ModIlxModVariables.WorldVariables vars = ModIlxModVariables.WorldVariables.get(world);
		vars.timinuicount = vars.timinuicount - 1;
		vars.markSyncDirty();
		if (vars.timinuicount <= 0) {
			if (entity instanceof Player player)
				player.closeContainer();
		} else {
			String[] sanat = {"aivotarahdys", "kvanttimekaniikka", "katalysaattori", "kromosomi", "pieni", "muuntaja", "epilepsia", "katalepsia",
					"nothing", "vakava", "erittain vakava", "kideoskillaattori", "siirtorekisteri", "mikrokontrolleri", "iskemia", "bradykardia", "aerodynaaminen",
					"biohajoava", "radioaktiivinen", "gluteeniton", "idk", "hiilihapotettu", "kalibroimaton", "ylikuumentunut", "kaksisuuntainen", "teollisuusstandardi", "mikroaaltouunin kestava"};
			String pikkutimi = sanat[new java.util.Random().nextInt(sanat.length)];
			vars.TimiOn = "Timi on " + pikkutimi;
			vars.markSyncDirty();
		}
	}
}

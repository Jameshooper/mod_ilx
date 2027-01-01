package net.mcreator.modilx.procedures;

import net.minecraft.world.IWorld;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.ModIlxModVariables;
import net.mcreator.modilx.ModIlxModElements;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

@ModIlxModElements.ModElement.Tag
public class TimibuttonPressedLOLOLOLOLOLOLProcedure extends ModIlxModElements.ModElement {
	public TimibuttonPressedLOLOLOLOLOLOLProcedure(ModIlxModElements instance) {
		super(instance, 1952);
	}

	public static void executeProcedure(Map<String, Object> dependencies){
		if(dependencies.get("entity") == null) {
			if(!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure TimibuttonPressedLOLOLOLOLOLOL!");
			return;
		}
		if(dependencies.get("world") == null) {
			if(!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure TimibuttonPressedLOLOLOLOLOLOL!");
			return;
		}
				Entity entity = (Entity) dependencies.get("entity");
				IWorld world = (IWorld) dependencies.get("world");
		        ModIlxModVariables.WorldVariables.get(world).timinuicount =(double)(        (ModIlxModVariables.WorldVariables.get(world).timinuicount)
-1);
        ModIlxModVariables.WorldVariables.get(world).syncData(world);
if ((        (ModIlxModVariables.WorldVariables.get(world).timinuicount)
<=0)) {if(entity instanceof PlayerEntity)
        ((PlayerEntity) entity).closeScreen();} else {
        	String[] sanat = {"aivotarahdys", "kvanttimekaniikka", "katalysaattori", "kromosomi", "pieni", "muuntaja", "epilepsia", "katalepsia",
        		"nothing", "vakava", "erittain vakava", "kideoskillaattori", "siirtorekisteri", "mikrokontrolleri", "iskemia", "bradykardia", "aerodynaaminen",
        		"biohajoava", "radioaktiivinen", "gluteeniton", "idk", "hiilihapotettu", "kalibroimaton", "ylikuumentunut", "kaksisuuntainen", "teollisuusstandardi", "mikroaaltouunin kestava"
        	};
        	String pikkutimi = sanat[new java.util.Random().nextInt(sanat.length)];
        	ModIlxModVariables.WorldVariables.get(world).TimiOn = "Timi on " + pikkutimi;
        	ModIlxModVariables.WorldVariables.get(world).syncData(world);
}
	}
}

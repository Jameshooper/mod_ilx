package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModEntities;

public class SpawnrandomentityProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		double radndomchange = 0;
		radndomchange = Math.round(Math.random() * 20);
		if (radndomchange > 10) {
			if (radndomchange == 10) {
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = ModIlxModEntities.ROBUSER.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
					if (entityToSpawn != null) {
					}
				}
			} else {
				if (radndomchange == 11) {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.AIJA.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
						}
					}
				} else if (radndomchange == 12) {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.REAPER.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
						}
					}
				} else if (radndomchange == 13) {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.STUNENTITY.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
						}
					}
				} else if (radndomchange == 14) {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.MAILENTITY.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
						}
					}
				} else if (radndomchange == 15) {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.BLAGUEENTITY.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
						}
					}
				} else if (radndomchange == 16) {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.SNOW.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
						}
					}
				} else if (radndomchange == 17) {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.ANTIMAGNETOO.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
						}
					}
				} else if (radndomchange == 18) {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.CONFUSIONENTITY.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
						}
					}
				} else {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.RNG.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
						}
					}
				}
			}
		} else {
			if (radndomchange == 10) {
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = ModIlxModEntities.ROBUSER.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
					if (entityToSpawn != null) {
					}
				}
			} else {
				if (radndomchange == 9) {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.BOBUSER.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
						}
					}
				} else if (radndomchange == 8) {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.UPPAYR.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
						}
					}
				} else if (radndomchange == 7) {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.ABILITYENTITY.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
						}
					}
				} else if (radndomchange == 6) {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.SOUNDENTITY.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
						}
					}
				} else if (radndomchange == 5) {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.CNOCKBACKENTITY.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
						}
					}
				} else if (radndomchange == 4) {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.SLOWENTITY.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
						}
					}
				} else if (radndomchange == 3) {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.GOOFY.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
						}
					}
				} else if (radndomchange == 2) {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.BRICKUSEENTITY.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
						}
					}
				} else {
					if (Math.random() < 0.2) {
						if (world instanceof ServerLevel _level) {
							Entity entityToSpawn = ModIlxModEntities.BRICKUSEENTITY.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
							if (entityToSpawn != null) {
							}
						}
					} else if (Math.random() < 0.4) {
						if (world instanceof ServerLevel _level) {
							Entity entityToSpawn = ModIlxModEntities.TOSICRINGE.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
							if (entityToSpawn != null) {
							}
						}
					} else if (Math.random() < 0.6) {
						if (world instanceof ServerLevel _level) {
							Entity entityToSpawn = ModIlxModEntities.DREAM.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
							if (entityToSpawn != null) {
							}
						}
					} else if (Math.random() < 0.8) {
						if (world instanceof ServerLevel _level) {
							Entity entityToSpawn = ModIlxModEntities.DETONATORENTITY.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
							if (entityToSpawn != null) {
							}
						}
					} else {
						if (world instanceof ServerLevel _level) {
							Entity entityToSpawn = ModIlxModEntities.ULTRAINSTRICTENTITY.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
							if (entityToSpawn != null) {
							}
						}
					}
				}
			}
		}
	}
}
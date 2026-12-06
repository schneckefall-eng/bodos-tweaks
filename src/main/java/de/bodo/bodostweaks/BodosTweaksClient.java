package de.bodo.bodostweaks;

import de.bodo.bodostweaks.config.ModConfig;
import net.fabricmc.api.ClientModInitializer;

public class BodosTweaksClient implements ClientModInitializer {
	public static final String MOD_ID = "bodostweaks";

	@Override
	public void onInitializeClient() {
		ModConfig.load();
	}
}

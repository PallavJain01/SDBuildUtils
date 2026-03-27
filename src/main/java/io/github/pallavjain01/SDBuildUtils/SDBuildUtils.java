package io.github.pallavjain01.SDBuildUtils;

import org.bukkit.plugin.java.JavaPlugin;

public final class SDBuildUtils extends JavaPlugin {

	@Override
	public void onEnable() {
		// Plugin startup logic
		getLogger().info("Hello paper world");

	}

	@Override
	public void onDisable() {
		// Plugin shutdown logic
	}
}

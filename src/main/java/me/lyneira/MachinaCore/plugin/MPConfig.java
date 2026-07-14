package me.lyneira.MachinaCore.plugin;

import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;

/**
 * Wrapper class with convenience methods for loading material ids and bounded
 * values for MachinaCraft plugins.
 *
 * @author Lyneira
 */

public class MPConfig {

    private final MachinaCraftPlugin plugin;
    public final FileConfiguration config;

    MPConfig(MachinaCraftPlugin plugin, FileConfiguration config) {
        this.plugin = plugin;
        this.config = config;
    }

    /**
     * Returns the Material specified by the given config path. Will match a material enum name.
     * @param path The config path to get
     * @param defaultValue The default value to return if a Material could not be matched.
     * @return A Material
     */
    public Material getPathMaterial(String path, Material defaultValue) {
        if (config.isString(path)) {
            Material material = Material.matchMaterial(config.getString(path));
            if (material != null) {
                return material;
            }
        }
        plugin.logWarning("Config option '" + path + "' was not a valid material id, loading default value " + defaultValue);
        return defaultValue;
    }

    /**
     * Returns the Material specified by the given string. Will match a material enum name.
     * @param stringType The string to parse
     * @param defaultValue The default value to return if a Material could not be matched.
     * @return A Material
     */
    public static Material parseTypeId(String stringType, Material defaultValue) {
        Material material = Material.matchMaterial(stringType);
        if (material != null) {
            return material;
        }
        return defaultValue;
    }
}
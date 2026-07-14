package me.lyneira.MachinaCore;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Random;

import java.util.EnumMap;
import java.util.Map;

import me.lyneira.MachinaCore.plugin.MPConfig;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.inventory.ItemStack;

/**
 * Class that contains useful information about block types.
 * 
 * @author Lyneira
 */
public final class BlockData {
    private static Map<Material, BlockData> blockId = new EnumMap<>(Material.class);
    private static final Random generator = new Random();
    private static final BreakTime breakTimeInstant = new BreakTime(1);
    private static final BreakTime breakTimeNetherrack = new BreakTime(4);
    private static final BreakTime breakTimeFast = new BreakTime(7);
    private static final BreakTime breakTimeMedium = new BreakTime(15);
    private static final BreakTime breakTimeSlow = new BreakTime(20);
    private static final BreakTime breakTimeTough = new BreakTime(25);
    private static final BreakTime breakTimeObsidian = new BreakTime(220);

    public static final Material chestId = Material.CHEST;

    private static class BreakTime {
        int time;

        BreakTime(final int time) {
            this.time = time;
        }
    }

    private BlockData() {
        // Only this class can instantiate itself.
    }

    /**
     * Returns the ItemStack that would result from a player breaking the given
     * Block with an appropriate tool.
     *
     * @param location The location where the block is being broken
     * @return The item stack resulting from the block break, or null if there
     * is no drop
     */
    public static final Collection<ItemStack> breakBlock(final Block block) {
        BlockData data;
        Material blockType = block.getType();
        data = blockId.get(blockType);
        if (data == null) {
            return new ArrayList<ItemStack>(1);
        }
        // Simplest case, ask bukkit
        if (data.drop == null) {
            return block.getDrops();
        }

        Material item;
        if (data.drop == Material.AIR) {
            return null;
        } else {
            item = data.drop;
        }

        // Determine drop amount
        int amount;
        if (data.dropRandom > 0) {
            amount = data.dropMin + generator.nextInt(data.dropRandom);
        } else {
            amount = data.dropMin;
        }
        if (amount > 0) {
            List<ItemStack> drop = new ArrayList<ItemStack>(1);
            drop.add(new ItemStack(item, amount));
            return drop;
        } else {
            return new ArrayList<ItemStack>(1);
        }
    }

    /**
     * Whether this block type is solid, meaning whether a device can rest on
     * it.
     */
    private boolean solid = false;

    /**
     * Whether this blockId can be drilled.
     */
    private boolean drillable = false;

    /**
     * How long (in server ticks) it takes to drill this block.
     */
    private BreakTime drillTime = breakTimeInstant;

    /**
     * What item Id will be dropped when this block is drilled. A value of 0
     * means nothing will be dropped. A negative value means the block will be
     * broken as if a player had dug it.
     */
    private Material drop = null;

    /**
     * Metadata of the item to be dropped. A negative value means the broken
     * block's data will be used. Only used if drop is non-negative.
     */
    private int data = -1;

    /**
     * The minimum amount that will be dropped. If 0 or negative, relies on
     * dropRandom increasing to above 0 for anything to drop.
     */
    private int dropMin = 1;

    /**
     * A random amount from 0 to (dropRandom - 1) that will be dropped in
     * addition to dropMin.
     */
    private int dropRandom = 0;

    /**
     * Whether this block has an inventory.
     */
    private boolean hasInventory = false;

    /**
     * Whether this block can only exist while attached to another block.
     */
    private boolean attached = false;

    static {
        // The Big Scary Static Init of Everything Block Related...

        set(Material.STONE).solid(true).drillable(true).drillTime(breakTimeMedium);
        set(Material.GRASS_BLOCK).solid(true).drillable(true).drillTime(breakTimeFast);
        set(Material.DIRT).solid(true).drillable(true).drillTime(breakTimeFast);
        set(Material.COBBLESTONE).solid(true).drillable(true).drillTime(breakTimeMedium);

        // WOOD (planks) - alle sechs Holzarten
        set(Material.OAK_PLANKS).solid(true).drillable(true).drillTime(breakTimeMedium);
        set(Material.SPRUCE_PLANKS).solid(true).drillable(true).drillTime(breakTimeMedium);
        set(Material.BIRCH_PLANKS).solid(true).drillable(true).drillTime(breakTimeMedium);
        set(Material.JUNGLE_PLANKS).solid(true).drillable(true).drillTime(breakTimeMedium);
        set(Material.ACACIA_PLANKS).solid(true).drillable(true).drillTime(breakTimeMedium);
        set(Material.DARK_OAK_PLANKS).solid(true).drillable(true).drillTime(breakTimeMedium);

        set(Material.OAK_SAPLING).drillable(true).attached(true);
        set(Material.BEDROCK).solid(true);
        set(Material.SAND).solid(true).drillable(true).drillTime(breakTimeFast);
        set(Material.GRAVEL).solid(true).drillable(true).drillTime(breakTimeFast);
        set(Material.GOLD_ORE).solid(true).drillable(true).drillTime(breakTimeSlow);
        set(Material.IRON_ORE).solid(true).drillable(true).drillTime(breakTimeSlow);
        set(Material.COAL_ORE).solid(true).drillable(true).drillTime(breakTimeSlow);

        // LOG - alle sechs Holzarten
        set(Material.OAK_LOG).solid(true).drillable(true).drillTime(breakTimeMedium);
        set(Material.SPRUCE_LOG).solid(true).drillable(true).drillTime(breakTimeMedium);
        set(Material.BIRCH_LOG).solid(true).drillable(true).drillTime(breakTimeMedium);
        set(Material.JUNGLE_LOG).solid(true).drillable(true).drillTime(breakTimeMedium);
        set(Material.ACACIA_LOG).solid(true).drillable(true).drillTime(breakTimeMedium);
        set(Material.DARK_OAK_LOG).solid(true).drillable(true).drillTime(breakTimeMedium);

        set(Material.OAK_LEAVES).solid(true).drillable(true).drillTime(breakTimeFast);
        set(Material.SPONGE).solid(true).drillable(true).drillTime(breakTimeFast);
        set(Material.GLASS).solid(true).drillable(true).drillTime(breakTimeFast);
        set(Material.LAPIS_ORE).solid(true).drillable(true).drillTime(breakTimeSlow);
        set(Material.LAPIS_BLOCK).solid(true).drillable(true).drillTime(breakTimeSlow);
        set(Material.DISPENSER).solid(true).inventory(true);
        set(Material.SANDSTONE).solid(true).drillable(true).drillTime(breakTimeFast);
        set(Material.NOTE_BLOCK).solid(true).drillable(true).drillTime(breakTimeMedium);
        set(Material.POWERED_RAIL).drillable(true).attached(true);
        set(Material.DETECTOR_RAIL).drillable(true).attached(true);
        set(Material.STICKY_PISTON).solid(true);
        set(Material.COBWEB).drillable(true).drillTime(breakTimeMedium);
        set(Material.SHORT_GRASS).drillable(true).attached(true);
        // TODO: FERN ggf. separat ergänzen, falls Maschinen das erkennen sollen
        set(Material.DEAD_BUSH).drillable(true).attached(true);
        set(Material.PISTON).solid(true);
        set(Material.PISTON_HEAD).solid(true);
        set(Material.WHITE_WOOL).solid(true).drillable(true).drillTime(breakTimeFast);
        set(Material.DANDELION).drillable(true).attached(true);
        set(Material.POPPY).drillable(true).attached(true);
        set(Material.BROWN_MUSHROOM).drillable(true).attached(true);
        set(Material.RED_MUSHROOM).drillable(true).attached(true);
        set(Material.GOLD_BLOCK).solid(true).drillable(true).drillTime(breakTimeSlow);
        set(Material.IRON_BLOCK).solid(true).drillable(true).drillTime(breakTimeTough);

        // Slabs: DOUBLE_STEP und STEP hatten identische Werte -> ein Eintrag reicht
        set(Material.SMOOTH_STONE_SLAB).solid(true).drillable(true).drillTime(breakTimeMedium);

        set(Material.BRICKS).solid(true).drillable(true).drillTime(breakTimeSlow);
        set(Material.TNT).solid(true).drillable(true).drillTime(breakTimeFast);
        set(Material.BOOKSHELF).solid(true).drillable(true).drillTime(breakTimeMedium);
        set(Material.MOSSY_COBBLESTONE).solid(true).drillable(true).drillTime(breakTimeMedium);
        set(Material.OBSIDIAN).solid(true).drillable(true).drillTime(breakTimeObsidian);
        set(Material.TORCH).drillable(true).attached(true);
        set(Material.FIRE).drillable(true);
        set(Material.SPAWNER).solid(true);
        set(Material.OAK_STAIRS).drillable(true).solid(true).drillTime(breakTimeMedium);
        set(Material.CHEST).solid(true).inventory(true);
        set(Material.REDSTONE_WIRE).drillable(true).attached(true);
        set(Material.DIAMOND_ORE).drillable(true).solid(true).drillTime(breakTimeSlow);
        set(Material.DIAMOND_BLOCK).drillable(true).solid(true).drillTime(breakTimeTough);
        set(Material.CRAFTING_TABLE).drillable(true).solid(true).drillTime(breakTimeMedium);
        set(Material.WHEAT).drillable(true).attached(true);
        set(Material.FARMLAND).drillable(true).solid(true).drillTime(breakTimeFast);

        // FURNACE / BURNING_FURNACE hatten identische Werte -> ein Eintrag reicht
        set(Material.FURNACE).solid(true).inventory(true);

        set(Material.OAK_SIGN).drillable(true).attached(true).drillTime(breakTimeMedium);
        set(Material.OAK_DOOR).attached(true);
        set(Material.LADDER).drillable(true).attached(true).drillTime(breakTimeMedium);
        set(Material.RAIL).drillable(true).attached(true).drillTime(breakTimeMedium);
        set(Material.COBBLESTONE_STAIRS).drillable(true).solid(true).drillTime(breakTimeMedium);
        set(Material.OAK_WALL_SIGN).drillable(true).attached(true).drillTime(breakTimeMedium);
        set(Material.LEVER).drillable(true).attached(true).drillTime(breakTimeMedium);
        set(Material.STONE_PRESSURE_PLATE).drillable(true).attached(true).drillTime(breakTimeMedium);
        set(Material.IRON_DOOR).attached(true);
        set(Material.OAK_PRESSURE_PLATE).drillable(true).attached(true).drillTime(breakTimeMedium);

        // REDSTONE_ORE / GLOWING_REDSTONE_ORE identisch -> ein Eintrag reicht
        set(Material.REDSTONE_ORE).drillable(true).solid(true).drillTime(breakTimeSlow);

        // REDSTONE_TORCH_OFF / _ON identisch -> ein Eintrag reicht
        set(Material.REDSTONE_TORCH).drillable(true).attached(true);

        set(Material.STONE_BUTTON).drillable(true).attached(true).drillTime(breakTimeMedium);
        set(Material.SNOW).drillable(true).attached(true);
        set(Material.ICE).drillable(true).solid(true).drillTime(breakTimeMedium);
        set(Material.SNOW_BLOCK).drillable(true).solid(true).drillTime(breakTimeFast);

        // Cactus non-solid for the benefit of builder machina
        set(Material.CACTUS).drillable(true).attached(true).drillTime(breakTimeFast);

        set(Material.CLAY).drillable(true).solid(true).drillTime(breakTimeFast);
        set(Material.SUGAR_CANE).drillable(true).attached(true).drillTime(breakTimeFast);
        set(Material.JUKEBOX).solid(true);
        set(Material.OAK_FENCE).drillable(true).solid(true).drillTime(breakTimeMedium);
        set(Material.PUMPKIN).drillable(true).solid(true).drillTime(breakTimeFast);
        set(Material.NETHERRACK).drillable(true).solid(true).drillTime(breakTimeNetherrack);
        set(Material.SOUL_SAND).drillable(true).solid(true).drillTime(breakTimeFast);
        set(Material.GLOWSTONE).drillable(true).solid(true).drillTime(breakTimeFast);
        set(Material.JACK_O_LANTERN).drillable(true).solid(true).drillTime(breakTimeFast);
        set(Material.CAKE).drillable(true).attached(true).drillTime(breakTimeFast);

        // DIODE_BLOCK_OFF / _ON identisch -> ein Eintrag reicht
        set(Material.REPEATER).drillable(true).attached(true);

        // LOCKED_CHEST existiert nicht mehr (wurde komplett entfernt), daher weggelassen

        set(Material.OAK_TRAPDOOR).drillable(true).attached(true).drillTime(breakTimeFast);
        set(Material.INFESTED_STONE).drillable(true).solid(true).drillTime(breakTimeMedium);
        set(Material.STONE_BRICKS).drillable(true).solid(true).drillTime(breakTimeSlow);
        set(Material.BROWN_MUSHROOM_BLOCK).drillable(true).solid(true).drillTime(breakTimeFast);
        set(Material.RED_MUSHROOM_BLOCK).drillable(true).solid(true).drillTime(breakTimeFast);
        set(Material.IRON_BARS).drillable(true).solid(true).drillTime(breakTimeFast);
        set(Material.GLASS_PANE).drillable(true).solid(true).drillTime(breakTimeFast);
        set(Material.MELON).drillable(true).solid(true).drillTime(breakTimeFast);
        set(Material.PUMPKIN_STEM).drillable(true).attached(true);
        set(Material.MELON_STEM).drillable(true).attached(true);
        set(Material.VINE).drillable(true).attached(true).drillTime(breakTimeFast);
        set(Material.OAK_FENCE_GATE).drillable(true).solid(true).drillTime(breakTimeMedium);
        set(Material.BRICK_STAIRS).drillable(true).solid(true).drillTime(breakTimeSlow);
        set(Material.STONE_BRICK_STAIRS).drillable(true).solid(true).drillTime(breakTimeSlow);
        set(Material.MYCELIUM).solid(true).drillable(true).drillTime(breakTimeFast);
        set(Material.LILY_PAD).drillable(true).drillTime(breakTimeFast);
        set(Material.NETHER_BRICKS).solid(true).drillable(true).drillTime(breakTimeSlow);
        set(Material.NETHER_BRICK_FENCE).solid(true).drillable(true).drillTime(breakTimeSlow);
        set(Material.NETHER_BRICK_STAIRS).solid(true).drillable(true).drillTime(breakTimeSlow);
        set(Material.NETHER_WART).drillable(true).drillTime(breakTimeFast);
        set(Material.ENCHANTING_TABLE).solid(true).drillable(true).drillTime(breakTimeObsidian);
        set(Material.BREWING_STAND).inventory(true);
        set(Material.CAULDRON).drillable(true).drillTime(breakTimeSlow);
        set(Material.END_STONE).solid(true).drillable(true).drillTime(breakTimeSlow);

        // REDSTONE_LAMP_OFF / _ON identisch -> ein Eintrag reicht
        set(Material.REDSTONE_LAMP).solid(true).drillable(true).drillTime(breakTimeFast);

        // WOOD_DOUBLE_STEP / WOOD_STEP identisch -> ein Eintrag reicht
        set(Material.OAK_SLAB).solid(true).drillable(true).drillTime(breakTimeMedium);

        set(Material.COCOA).solid(true).drillable(true).drillTime(breakTimeFast);
        set(Material.SANDSTONE_STAIRS).solid(true).drillable(true).drillTime(breakTimeMedium);
        set(Material.EMERALD_ORE).solid(true).drillable(true).drillTime(breakTimeMedium);
        set(Material.EMERALD_BLOCK).solid(true).drillable(true).drillTime(breakTimeMedium);
        set(Material.SPRUCE_STAIRS).solid(true).drillable(true).drillTime(breakTimeMedium);
        set(Material.BIRCH_STAIRS).solid(true).drillable(true).drillTime(breakTimeMedium);
        set(Material.JUNGLE_STAIRS).solid(true).drillable(true).drillTime(breakTimeMedium);
        set(Material.COBBLESTONE_WALL).drillable(true).drillTime(breakTimeMedium);
        set(Material.FLOWER_POT).drillable(true).attached(true).drillTime(breakTimeFast);
        set(Material.CARROTS).drillable(true).attached(true).drillTime(breakTimeFast);
        set(Material.POTATOES).drillable(true).attached(true).drillTime(breakTimeFast);
        set(Material.OAK_BUTTON).drillable(true).attached(true).drillTime(breakTimeFast);
        set(Material.ANVIL).drillable(true).drillTime(breakTimeTough);
    }

    // Private setters to make the initialization look better.
    private final BlockData solid(boolean value) {
        this.solid = value;
        return this;
    }

    private final BlockData drillable(boolean value) {
        this.drillable = value;
        return this;
    }
    private final BlockData drillTime(final BreakTime drillTime) {
        this.drillTime = drillTime;
        return this;
    }

    private final BlockData drop(final Material drop) {
        this.drop = drop;
        return this;
    }
    private final BlockData data(final int data) {
        this.data = data;
        return this;
    }

    private final BlockData dropMin(final int dropMin) {
        this.dropMin = dropMin;
        return this;
    }

    private final BlockData dropRandom(final int dropRandom) {
        this.dropRandom = dropRandom;
        return this;
    }

    private final BlockData inventory(boolean value) {
        this.hasInventory = value;
        return this;
    }

    private final BlockData attached(boolean value) {
        this.attached = value;
        return this;
    }

    private static final BlockData set(final Material material) {
        return blockId.computeIfAbsent(material, m -> new BlockData());
    }

    static final void loadBlockConfiguration(ConfigurationSection configuration) {
        if (configuration == null)
            return;

        Map<String, Object> blockSections = configuration.getValues(false);
        for (String configItem : blockSections.keySet()) {
            BlockData data;

            if (configuration.isList(configItem)) {
                if (configItem.equals("drill-block")) {
                    for (String s : configuration.getStringList(configItem)) {
                        Material material = Material.matchMaterial(s);
                        if (material == null) {
                            MachinaCore.warning("MachinaCore: Could not parse block data for id: " + s);
                            continue;
                        }
                        data = set(material);
                        data.drillable(false);
                    }
                }
                continue;
            }

            if (!configuration.isConfigurationSection(configItem))
                continue;

            Material material = Material.matchMaterial(configItem);
            if (material == null) {
                MachinaCore.warning("MachinaCore: Could not parse block data for id: " + configItem);
                continue;
            }

            data = set(material);

            ConfigurationSection blockSection = configuration.getConfigurationSection(configItem);

            data.solid(blockSection.getBoolean("solid", data.solid));
            data.drillable(blockSection.getBoolean("drillable", data.drillable));
            String breakTime = blockSection.getString("drillTime");
            if (breakTime != null) {
                if (breakTime.equals("instant")) {
                    data.drillTime(breakTimeInstant);
                } else if (breakTime.equals("netherrack")) {
                    data.drillTime(breakTimeNetherrack);
                } else if (breakTime.equals("fast")) {
                    data.drillTime(breakTimeFast);
                } else if (breakTime.equals("medium")) {
                    data.drillTime(breakTimeMedium);
                } else if (breakTime.equals("slow")) {
                    data.drillTime(breakTimeSlow);
                } else if (breakTime.equals("tough")) {
                    data.drillTime(breakTimeTough);
                } else if (breakTime.equals("obsidian")) {
                    data.drillTime(breakTimeObsidian);
                } else {
                    // It might be an int, so try that instead.
                    data.drillTime(new BreakTime(Math.max(blockSection.getInt("drillTime", 1), 1)));
                }
            }
            String dropMaterialName = blockSection.getString("drop");
            if (dropMaterialName != null) {
                Material dropMaterial = Material.matchMaterial(dropMaterialName);
                if (dropMaterial == null) {
                    MachinaCore.warning("MachinaCore: Could not parse block data for id: " + dropMaterialName);
                } else {
                    data.drop(dropMaterial);
                }
            }

            data.data(blockSection.getInt("data", data.data));
            data.dropMin(blockSection.getInt("dropMin", data.dropMin));
            data.dropRandom(blockSection.getInt("dropRandom", data.dropRandom));
            data.inventory(blockSection.getBoolean("hasInventory", data.hasInventory));
            data.attached(blockSection.getBoolean("attached", data.attached));
        }
    }

    static final void loadBreakTimeConfiguration(ConfigurationSection configuration) {
        if (configuration == null)
            return;
        breakTimeNetherrack.time = Math.max(configuration.getInt("netherrack", breakTimeNetherrack.time), 1);
        breakTimeFast.time = Math.max(configuration.getInt("fast", breakTimeFast.time), 1);
        breakTimeMedium.time = Math.max(configuration.getInt("medium", breakTimeMedium.time), 1);
        breakTimeSlow.time = Math.max(configuration.getInt("slow", breakTimeSlow.time), 1);
        breakTimeTough.time = Math.max(configuration.getInt("tough", breakTimeTough.time), 1);
        breakTimeObsidian.time = Math.max(configuration.getInt("obsidian", breakTimeObsidian.time), 1);
    }

    /**
     * Returns true if the given block type is solid.
     *
     * @param typeId The block id to check
     * @return True if the block type is solid
     */
    public static final boolean isSolid(final Material type) {
        BlockData data = blockId.get(type);
        if (data == null)
            return false;
        return data.solid;
    }

    /**
     * Returns true if the given block type can be drilled.
     *
     * @param type The block type to check
     * @return True if the block type can be drilled
     */
    public static final boolean isDrillable(final Material type) {
        BlockData data = blockId.get(type);
        if (data == null)
            return false;
        return data.drillable;
    }

    /**
     * Returns the drill time (in server ticks) for the given block type
     *
     * @param type The block type to check
     * @return The drill time in server ticks
     */
    public static final int getDrillTime(final Material type) {
        BlockData data = blockId.get(type);
        if (data == null)
            return breakTimeInstant.time;
        return data.drillTime.time;
    }

    /**
     * Returns true if the given block type has an inventory.
     *
     * @param type The block type to check
     * @return True if the block type has an inventory.
     */
    public static final boolean hasInventory(final Material type) {
        BlockData data = blockId.get(type);
        if (data == null)
            return false;
        return data.hasInventory;
    }

    /**
     * Returns true if the given block type can only exist attached to another
     * block.
     *
     * @param type The block type to check
     * @return True if the block type is attached.
     */
    public static final boolean isAttached(final Material type) {
        BlockData data = blockId.get(type);
        if (data == null)
            return false;
        return data.attached;
    }
}

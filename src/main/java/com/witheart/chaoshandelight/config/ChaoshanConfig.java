package com.witheart.chaoshandelight.config;

import net.minecraftforge.common.ForgeConfigSpec;

/**
 * Common Forge configuration for Chaoshan's Delight.
 */
public final class ChaoshanConfig {
    public static final ForgeConfigSpec SPEC;

    private static final ForgeConfigSpec.DoubleValue RAW_MARINATED_NAUSEA_CHANCE;
    private static final ForgeConfigSpec.IntValue STICKY_TEETH_DURATION_TICKS;
    private static final ForgeConfigSpec.DoubleValue GOOSE_FLOCK_ALERT_RADIUS;
    private static final ForgeConfigSpec.IntValue GOOSE_EGG_MIN_TICKS;
    private static final ForgeConfigSpec.IntValue GOOSE_EGG_MAX_TICKS;
    private static final ForgeConfigSpec.BooleanValue ENABLE_VILLAGER_TRADES;
    private static final ForgeConfigSpec.BooleanValue ENABLE_WANDERER_TRADES;
    private static final ForgeConfigSpec.BooleanValue ENABLE_VILLAGE_CHEST_LOOT;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

        builder.push("food_effects");
        RAW_MARINATED_NAUSEA_CHANCE = builder
                .comment("Probability (0.0 ~ 1.0) that eating Chaoshan Raw Marinated Seafood triggers Nausea.")
                .defineInRange("rawMarinatedNauseaChance", 0.25D, 0.0D, 1.0D);
        STICKY_TEETH_DURATION_TICKS = builder
                .comment("Duration in ticks (20 ticks = 1 second) of the Sticky Teeth effect from Sugar Scallion Pancake.")
                .defineInRange("stickyTeethDurationTicks", 300, 20, 6000);
        builder.pop();

        builder.push("lion_head_goose");
        GOOSE_FLOCK_ALERT_RADIUS = builder
                .comment("Horizontal alert radius (in blocks) within which adult geese defend a hurt flockmate or gosling.")
                .defineInRange("gooseFlockAlertRadius", 24.0D, 4.0D, 64.0D);
        GOOSE_EGG_MIN_TICKS = builder
                .comment("Minimum ticks between goose egg lays.")
                .defineInRange("gooseEggMinTicks", 6000, 600, 72000);
        GOOSE_EGG_MAX_TICKS = builder
                .comment("Maximum ticks between goose egg lays.")
                .defineInRange("gooseEggMaxTicks", 12000, 1200, 144000);
        builder.pop();

        builder.push("world_and_trades");
        ENABLE_VILLAGER_TRADES = builder
                .comment("Allow Farmer and Butcher villagers to trade Chaoshan delicacies and condiments.")
                .define("enableVillagerTrades", true);
        ENABLE_WANDERER_TRADES = builder
                .comment("Allow Wandering Traders to sell Lion-Head Goose Eggs.")
                .define("enableWandererTrades", true);
        ENABLE_VILLAGE_CHEST_LOOT = builder
                .comment("Allow Chaoshan items and goose eggs to appear in village chests.")
                .define("enableVillageChestLoot", true);
        builder.pop();

        SPEC = builder.build();
    }

    private ChaoshanConfig() {
    }

    public static double getRawMarinatedNauseaChance() {
        return SPEC.isLoaded() ? RAW_MARINATED_NAUSEA_CHANCE.get() : 0.25D;
    }

    public static int getStickyTeethDurationTicks() {
        return SPEC.isLoaded() ? STICKY_TEETH_DURATION_TICKS.get() : 300;
    }

    public static double getGooseFlockAlertRadius() {
        return SPEC.isLoaded() ? GOOSE_FLOCK_ALERT_RADIUS.get() : 24.0D;
    }

    public static int getGooseEggMinTicks() {
        return SPEC.isLoaded() ? GOOSE_EGG_MIN_TICKS.get() : 6000;
    }

    public static int getGooseEggMaxTicks() {
        int min = getGooseEggMinTicks();
        int max = SPEC.isLoaded() ? GOOSE_EGG_MAX_TICKS.get() : 12000;
        return Math.max(min + 1, max);
    }

    public static boolean isVillagerTradesEnabled() {
        return !SPEC.isLoaded() || ENABLE_VILLAGER_TRADES.get();
    }

    public static boolean isWandererTradesEnabled() {
        return !SPEC.isLoaded() || ENABLE_WANDERER_TRADES.get();
    }

    public static boolean isVillageChestLootEnabled() {
        return !SPEC.isLoaded() || ENABLE_VILLAGE_CHEST_LOOT.get();
    }
}

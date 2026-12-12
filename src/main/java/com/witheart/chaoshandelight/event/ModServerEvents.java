package com.witheart.chaoshandelight.event;

import com.witheart.chaoshandelight.ChaoshanDelight;
import com.witheart.chaoshandelight.config.ChaoshanConfig;
import com.witheart.chaoshandelight.network.ModNetwork;
import com.witheart.chaoshandelight.network.StickyTeethSyncPacket;
import com.witheart.chaoshandelight.registry.ModEffects;
import com.witheart.chaoshandelight.registry.ModItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.common.BasicItemListing;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.minecraftforge.event.village.WandererTradesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.PacketDistributor;

import java.util.Set;

/**
 * Server-side event handlers: Sticky Teeth sync, villager trades, and village chest loot.
 */
@Mod.EventBusSubscriber(modid = ChaoshanDelight.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ModServerEvents {
    private static final Set<ResourceLocation> VILLAGE_CHEST_TABLES = Set.of(
            new ResourceLocation("minecraft", "chests/village/village_plains_house"),
            new ResourceLocation("minecraft", "chests/village/village_savanna_house"),
            new ResourceLocation("minecraft", "chests/village/village_taiga_house"),
            new ResourceLocation("minecraft", "chests/village/village_snowy_house"),
            new ResourceLocation("minecraft", "chests/village/village_desert_house"),
            new ResourceLocation("minecraft", "chests/village/village_butcher"),
            new ResourceLocation("minecraft", "chests/village/village_fisher")
    );

    private ModServerEvents() {
    }

    @SubscribeEvent
    public static void onEffectAdded(MobEffectEvent.Added event) {
        if (event.getEntity() instanceof ServerPlayer player
                && event.getEffectInstance().getEffect() == ModEffects.STICKY_TEETH.get()) {
            ModNetwork.CHANNEL.send(
                    PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> player),
                    new StickyTeethSyncPacket(player.getUUID(), true)
            );
        }
    }

    @SubscribeEvent
    public static void onEffectExpired(MobEffectEvent.Expired event) {
        syncRemovedIfSticky(event.getEntity(), event.getEffectInstance());
    }

    @SubscribeEvent
    public static void onEffectRemoved(MobEffectEvent.Remove event) {
        syncRemovedIfSticky(event.getEntity(), event.getEffectInstance());
    }

    @SubscribeEvent
    public static void onStartTracking(PlayerEvent.StartTracking event) {
        if (event.getTarget() instanceof ServerPlayer target
                && event.getEntity() instanceof ServerPlayer viewer
                && target.hasEffect(ModEffects.STICKY_TEETH.get())) {
            ModNetwork.CHANNEL.send(
                    PacketDistributor.PLAYER.with(() -> viewer),
                    new StickyTeethSyncPacket(target.getUUID(), true)
            );
        }
    }

    @SubscribeEvent
    public static void onVillagerTrades(VillagerTradesEvent event) {
        if (!ChaoshanConfig.isVillagerTradesEnabled()) {
            return;
        }
        if (event.getType() == VillagerProfession.FARMER) {
            event.getTrades().get(1).add(new BasicItemListing(
                    new ItemStack(Items.EMERALD, 1),
                    new ItemStack(ModItems.KWAY_TEOW.get(), 4),
                    12, 2, 0.05F
            ));
            event.getTrades().get(2).add(new BasicItemListing(
                    new ItemStack(Items.EMERALD, 2),
                    new ItemStack(ModItems.SHACHA_SAUCE.get(), 1),
                    8, 5, 0.05F
            ));
            event.getTrades().get(2).add(new BasicItemListing(
                    new ItemStack(Items.EMERALD, 2),
                    new ItemStack(ModItems.RED_PEACH_KUEH.get(), 2),
                    10, 5, 0.05F
            ));
            event.getTrades().get(3).add(new BasicItemListing(
                    new ItemStack(Items.EMERALD, 3),
                    new ItemStack(ModItems.FENGHUANG_DANCONG_TEA.get(), 1),
                    8, 10, 0.05F
            ));
            event.getTrades().get(3).add(new BasicItemListing(
                    new ItemStack(Items.EMERALD, 4),
                    new ItemStack(ModItems.YASHIXIANG_TEA.get(), 1),
                    8, 12, 0.05F
            ));
            event.getTrades().get(3).add(new BasicItemListing(
                    new ItemStack(Items.EMERALD, 4),
                    new ItemStack(ModItems.YASHIXIANG_LEMON_TEA.get(), 1),
                    8, 12, 0.05F
            ));
            event.getTrades().get(4).add(new BasicItemListing(
                    new ItemStack(Items.EMERALD, 8),
                    new ItemStack(ModItems.CHAOSHAN_GONGFU_TEA_SET.get(), 1),
                    4, 15, 0.05F
            ));
        } else if (event.getType() == VillagerProfession.BUTCHER) {
            event.getTrades().get(1).add(new BasicItemListing(
                    new ItemStack(ModItems.RAW_GOOSE.get(), 3),
                    new ItemStack(Items.EMERALD, 1),
                    12, 3, 0.05F
            ));
            event.getTrades().get(2).add(new BasicItemListing(
                    new ItemStack(Items.EMERALD, 2),
                    new ItemStack(ModItems.BEEF_MEATBALL.get(), 4),
                    10, 5, 0.05F
            ));
            event.getTrades().get(2).add(new BasicItemListing(
                    new ItemStack(Items.EMERALD, 2),
                    new ItemStack(ModItems.FISH_SAUCE.get(), 1),
                    8, 5, 0.05F
            ));
            event.getTrades().get(3).add(new BasicItemListing(
                    new ItemStack(Items.EMERALD, 4),
                    new ItemStack(ModItems.BRAISED_GOOSE.get(), 2),
                    8, 10, 0.05F
            ));
            event.getTrades().get(3).add(new BasicItemListing(
                    new ItemStack(Items.EMERALD, 3),
                    new ItemStack(ModItems.LONGJIANG_PORK_TROTTER_RICE.get(), 1),
                    8, 10, 0.05F
            ));
            event.getTrades().get(4).add(new BasicItemListing(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(ModItems.CHAOSHAN_BEEF_HOTPOT.get(), 1),
                    3, 20, 0.05F
            ));
        }
    }

    @SubscribeEvent
    public static void onWandererTrades(WandererTradesEvent event) {
        if (!ChaoshanConfig.isWandererTradesEnabled()) {
            return;
        }
        event.getGenericTrades().add(new BasicItemListing(
                new ItemStack(Items.EMERALD, 3),
                new ItemStack(ModItems.GOOSE_EGG.get(), 2),
                6, 5, 0.05F
        ));
        event.getRareTrades().add(new BasicItemListing(
                new ItemStack(Items.EMERALD, 5),
                new ItemStack(ModItems.GOOSE_EGG.get(), 4),
                4, 10, 0.05F
        ));
    }

    @SubscribeEvent
    public static void onLootTableLoad(LootTableLoadEvent event) {
        if (!ChaoshanConfig.isVillageChestLootEnabled() || !VILLAGE_CHEST_TABLES.contains(event.getName())) {
            return;
        }
        LootPool extraPool = LootPool.lootPool()
                .name("chaoshan_delight_village_extras")
                .setRolls(UniformGenerator.between(1.0F, 2.0F))
                .when(LootItemRandomChanceCondition.randomChance(0.35F))
                .add(LootItem.lootTableItem(ModItems.SHACHA_SAUCE.get()).setWeight(3))
                .add(LootItem.lootTableItem(ModItems.FISH_SAUCE.get()).setWeight(3))
                .add(LootItem.lootTableItem(ModItems.BEEF_MEATBALL.get()).setWeight(4))
                .add(LootItem.lootTableItem(ModItems.RED_PEACH_KUEH.get()).setWeight(3))
                .add(LootItem.lootTableItem(ModItems.FENGHUANG_DANCONG_TEA.get()).setWeight(3))
                .add(LootItem.lootTableItem(ModItems.GOOSE_EGG.get()).setWeight(4))
                .build();
        event.getTable().addPool(extraPool);
    }

    private static void syncRemovedIfSticky(net.minecraft.world.entity.LivingEntity entity, MobEffectInstance instance) {
        if (entity instanceof ServerPlayer player
                && instance != null
                && instance.getEffect() == ModEffects.STICKY_TEETH.get()) {
            ModNetwork.CHANNEL.send(
                    PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> player),
                    new StickyTeethSyncPacket(player.getUUID(), false)
            );
        }
    }
}

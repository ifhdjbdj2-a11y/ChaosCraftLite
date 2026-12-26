package dz.chaoscraft;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterials;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ChaosCraft implements ModInitializer {
    public static final String MOD_ID = "chaoscraft";

    public static final Item SHADOW_BLADE = register("shadow_blade",
            new SwordItem(ToolMaterials.IRON,
                    new Item.Settings().attributeModifiers(
                            SwordItem.createAttributeModifiers(ToolMaterials.IRON, 5, -2.2f))));
    public static final Item CRYSTAL_SWORD = register("crystal_sword",
            new SwordItem(ToolMaterials.DIAMOND,
                    new Item.Settings().attributeModifiers(
                            SwordItem.createAttributeModifiers(ToolMaterials.DIAMOND, 3, -2.0f))));
    public static final Item CHAOS_HAMMER = register("chaos_hammer",
            new SwordItem(ToolMaterials.IRON,
                    new Item.Settings().attributeModifiers(
                            SwordItem.createAttributeModifiers(ToolMaterials.IRON, 7, -3.2f))));

    public static final Item SHADOW_SUMMONER = register("shadow_summoner",
            new BossSummonerItem("Shadow Knight", 45.0f, 8.0));
    public static final Item CRYSTAL_SUMMONER = register("crystal_summoner",
            new BossSummonerItem("Crystal Guardian", 65.0f, 10.0));
    public static final Item CHAOS_SUMMONER = register("chaos_summoner",
            new BossSummonerItem("Chaos Beast", 90.0f, 13.0));

    private static Item register(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(MOD_ID, name), item);
    }

    @Override
    public void onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
            entries.add(SHADOW_BLADE);
            entries.add(CRYSTAL_SWORD);
            entries.add(CHAOS_HAMMER);
            entries.add(SHADOW_SUMMONER);
            entries.add(CRYSTAL_SUMMONER);
            entries.add(CHAOS_SUMMONER);
        });
        System.out.println("ChaosCraft Lite loaded!");
    }
}

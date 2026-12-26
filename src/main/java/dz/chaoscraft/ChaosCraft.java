package dz.chaoscraft;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.entity.EntityType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterials;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ChaosCraft implements ModInitializer {
    public static final String MOD_ID = "chaoscraft";

    public static final Item SHADOW_BLADE = register("shadow_blade",
            new SwordItem(ToolMaterials.IRON, new Item.Settings().attributeModifiers(
                    SwordItem.createAttributeModifiers(ToolMaterials.IRON, 5, -2.2f))));
    public static final Item CRYSTAL_SWORD = register("crystal_sword",
            new SwordItem(ToolMaterials.DIAMOND, new Item.Settings().attributeModifiers(
                    SwordItem.createAttributeModifiers(ToolMaterials.DIAMOND, 3, -2.0f))));
    public static final Item CHAOS_HAMMER = register("chaos_hammer",
            new SwordItem(ToolMaterials.IRON, new Item.Settings().attributeModifiers(
                    SwordItem.createAttributeModifiers(ToolMaterials.IRON, 7, -3.2f))));

    // Each boss uses a different built-in Minecraft model and its own combat behavior:
    // Wither Skeleton (wither hits), Iron Golem (heavy slam/knockback), Ravager (roar/charge).
    public static final Item SHADOW_SUMMONER = register("shadow_summoner",
            new BossSummonerItem("Shadow Knight", EntityType.WITHER_SKELETON,
                    100.0, 14.0, 0.34, 1, 1));
    public static final Item CRYSTAL_SUMMONER = register("crystal_summoner",
            new BossSummonerItem("Crystal Guardian", EntityType.IRON_GOLEM,
                    180.0, 22.0, 0.28, 2, 0));
    public static final Item CHAOS_SUMMONER = register("chaos_summoner",
            new BossSummonerItem("Chaos Beast", EntityType.RAVAGER,
                    240.0, 26.0, 0.32, 1, 2));

    public static final ItemGroup CHAOSCRAFT_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(MOD_ID, "chaoscraft"),
            FabricItemGroup.builder()
                    .displayName(Text.translatable("itemGroup.chaoscraft.chaoscraft"))
                    .icon(() -> new ItemStack(SHADOW_BLADE))
                    .entries((context, entries) -> {
                        entries.add(SHADOW_BLADE);
                        entries.add(CRYSTAL_SWORD);
                        entries.add(CHAOS_HAMMER);
                        entries.add(SHADOW_SUMMONER);
                        entries.add(CRYSTAL_SUMMONER);
                        entries.add(CHAOS_SUMMONER);
                    }).build());

    private static Item register(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(MOD_ID, name), item);
    }

    @Override
    public void onInitialize() {
        System.out.println("ChaosCraft bosses loaded: Shadow Knight, Crystal Guardian, Chaos Beast");
    }
}

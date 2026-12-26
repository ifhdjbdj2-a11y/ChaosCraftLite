package dz.chaoscraft;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class ChaosCraftClient implements ClientModInitializer {
    private static EntityModelLayer layer(String name) {
        return new EntityModelLayer(Identifier.of(ChaosCraft.MOD_ID, name), "main");
    }

    @Override
    public void onInitializeClient() {
        EntityModelLayer shadow = layer("shadow_knight");
        EntityModelLayer crystal = layer("crystal_guardian");
        EntityModelLayer chaos = layer("chaos_beast");
        EntityModelLayerRegistry.registerModelLayer(shadow, () -> ChaosBossModel.createLayer(0));
        EntityModelLayerRegistry.registerModelLayer(crystal, () -> ChaosBossModel.createLayer(1));
        EntityModelLayerRegistry.registerModelLayer(chaos, () -> ChaosBossModel.createLayer(2));
        EntityRendererRegistry.register(ChaosCraft.SHADOW_KNIGHT_TYPE,
                ctx -> new ChaosBossRenderer(ctx, shadow, 0));
        EntityRendererRegistry.register(ChaosCraft.CRYSTAL_GUARDIAN_TYPE,
                ctx -> new ChaosBossRenderer(ctx, crystal, 1));
        EntityRendererRegistry.register(ChaosCraft.CHAOS_BEAST_TYPE,
                ctx -> new ChaosBossRenderer(ctx, chaos, 2));
    }
}

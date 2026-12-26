package dz.chaoscraft;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class ChaosBossRenderer extends MobEntityRenderer<ChaosBossEntity, ChaosBossModel> {
    private final int kind;

    public ChaosBossRenderer(EntityRendererFactory.Context context, EntityModelLayer layer, int kind) {
        super(context, new ChaosBossModel(context.getPart(layer)), 0.65F);
        this.kind = kind;
    }

    @Override
    public Identifier getTexture(ChaosBossEntity entity) {
        String file = switch (kind) {
            case 0 -> "shadow_knight";
            case 1 -> "crystal_guardian";
            default -> "chaos_beast";
        };
        return Identifier.of(ChaosCraft.MOD_ID, "textures/entity/" + file + ".png");
    }
}

package dz.chaoscraft;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class BossSummonerItem extends Item {
    private final String bossName;
    private final EntityType<? extends MobEntity> entityType;
    private final double health;
    private final double damage;
    private final double speed;
    private final int resistanceLevel;
    private final int strengthLevel;

    public BossSummonerItem(String bossName, EntityType<? extends MobEntity> entityType,
                            double health, double damage, double speed,
                            int resistanceLevel, int strengthLevel) {
        super(new Item.Settings().maxCount(1));
        this.bossName = bossName;
        this.entityType = entityType;
        this.health = health;
        this.damage = damage;
        this.speed = speed;
        this.resistanceLevel = resistanceLevel;
        this.strengthLevel = strengthLevel;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient) {
            MobEntity boss = entityType.create(world);
            if (boss == null) {
                return TypedActionResult.fail(stack);
            }

            boss.refreshPositionAndAngles(user.getX() + 2.0, user.getY(), user.getZ(),
                    user.getYaw(), 0.0f);
            boss.setCustomName(Text.literal(bossName));
            boss.setCustomNameVisible(true);
            boss.setPersistent();
            boss.setGlowing(true);

            if (boss.getAttributeInstance(EntityAttributes.GENERIC_MAX_HEALTH) != null) {
                boss.getAttributeInstance(EntityAttributes.GENERIC_MAX_HEALTH).setBaseValue(health);
            }
            if (boss.getAttributeInstance(EntityAttributes.GENERIC_ATTACK_DAMAGE) != null) {
                boss.getAttributeInstance(EntityAttributes.GENERIC_ATTACK_DAMAGE).setBaseValue(damage);
            }
            if (boss.getAttributeInstance(EntityAttributes.GENERIC_MOVEMENT_SPEED) != null) {
                boss.getAttributeInstance(EntityAttributes.GENERIC_MOVEMENT_SPEED).setBaseValue(speed);
            }
            if (boss.getAttributeInstance(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE) != null) {
                boss.getAttributeInstance(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE).setBaseValue(0.8);
            }

            boss.setHealth((float) health);
            boss.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 20 * 60 * 30,
                    resistanceLevel));
            boss.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 20 * 60 * 30,
                    strengthLevel));
            world.spawnEntity(boss);

            if (!user.getAbilities().creativeMode) {
                stack.decrement(1);
            }
        }
        return TypedActionResult.success(stack, world.isClient);
    }
}

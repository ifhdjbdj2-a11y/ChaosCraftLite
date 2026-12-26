package dz.chaoscraft;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class BossSummonerItem extends Item {
    private final String bossName;
    private final float health;
    private final double attackDamage;

    public BossSummonerItem(String bossName, float health, double attackDamage) {
        super(new Item.Settings().maxCount(1));
        this.bossName = bossName;
        this.health = health;
        this.attackDamage = attackDamage;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient) {
            ZombieEntity boss = new ZombieEntity(EntityType.ZOMBIE, world);
            boss.refreshPositionAndAngles(user.getX() + 2, user.getY(), user.getZ(), user.getYaw(), 0);
            boss.setCustomName(Text.literal(bossName));
            boss.setCustomNameVisible(true);
            boss.setPersistent();
            boss.getAttributeInstance(EntityAttributes.GENERIC_MAX_HEALTH).setBaseValue(health);
            boss.getAttributeInstance(EntityAttributes.GENERIC_ATTACK_DAMAGE).setBaseValue(attackDamage);
            boss.setHealth(health);
            world.spawnEntity(boss);
            if (!user.getAbilities().creativeMode) stack.decrement(1);
        }
        return TypedActionResult.success(stack, world.isClient);
    }
}

package sfiomn.legendarysurvivaloverhaul.common.items.heal;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;
import sfiomn.legendarysurvivaloverhaul.api.bodydamage.BodyDamageUtil;
import sfiomn.legendarysurvivaloverhaul.api.data.json.JsonHealingConsumable;
import sfiomn.legendarysurvivaloverhaul.api.data.manager.BodyDamageDataManager;

public class BodyHealingItem extends Item
{

    public BodyHealingItem(Properties properties)
    {
        super(properties);
    }

    @Override
    public ItemUseAnimation getUseAnimation(ItemStack stack)
    {
        return ItemUseAnimation.BOW;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity)
    {
        return 20;
    }

    @Override
    public InteractionResult use(Level world, Player player, InteractionHand hand)
    {
        ItemStack stack = player.getItemInHand(hand);
        JsonHealingConsumable healingConsumable = BodyDamageDataManager.getHealingItem(BuiltInRegistries.ITEM.getKey(this));

        // Only allow the use if the item would heal something
        if (healingConsumable != null && BodyDamageUtil.canUseHealingConsumable(player, healingConsumable))
        {
            player.startUsingItem(hand);
            return InteractionResult.SUCCESS;
        }

        return InteractionResult.FAIL;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity)
    {
        if (entity instanceof Player player)
            BodyDamageUtil.applyConsumableHealing(player, stack, false);

        return stack;
    }
}

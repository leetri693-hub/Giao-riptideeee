package net.fabricmc.example;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class CustomSpearItem extends Item {

    public CustomSpearItem(Settings settings) {
        super(settings);
    }

    // Nhấn chuột phải (hoặc giữ trên điện thoại) để phóng Riptide ngay lập tức
    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack itemStack = user.getStackInHand(hand);
        
        if (!world.isClient()) {
            Vec3d look = user.getRotationVector();
            double speed = 3.5;
            user.addVelocity(look.x * speed, look.y * speed, look.z * speed);
            user.velocityModified = true;
        }

        return TypedActionResult.success(itemStack, world.isClient());
    }

    // Đánh cận chiến gây 999999 sát thương
    @Override
    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        target.setHealth(0.0F); // Hạ gục mục tiêu ngay lập tức
        return super.postHit(stack, target, attacker);
    }
}

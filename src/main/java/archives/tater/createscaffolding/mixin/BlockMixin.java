package archives.tater.createscaffolding.mixin;

import archives.tater.createscaffolding.CreateStyleScaffolding;

import com.llamalad7.mixinextras.sugar.Local;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

@Mixin(Block.class)
public class BlockMixin {
    @ModifyArg(
            method = "dropResources(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/entity/BlockEntity;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/item/ItemStack;)V",
            at = @At(value = "INVOKE", target = "Ljava/util/List;forEach(Ljava/util/function/Consumer;)V")
    )
    private static Consumer<ItemStack> directPickup(Consumer<ItemStack> original, @Local(argsOnly = true, name = "state") BlockState state, @Local(argsOnly = true, name = "breaker") @Nullable Entity breaker) {
        if (!(state.is(CreateStyleScaffolding.DIRECT_PICKUP)) || !(breaker instanceof Player player)) return original;
        return stack -> {
            if (!player.getInventory().contains(stack) && player.getMainHandItem().isEmpty())
                player.setItemInHand(InteractionHand.MAIN_HAND, stack);
            else if (!player.addItem(stack))
                original.accept(stack);
        };
    }
}

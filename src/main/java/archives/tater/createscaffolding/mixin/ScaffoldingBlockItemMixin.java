package archives.tater.createscaffolding.mixin;

import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.world.item.ScaffoldingBlockItem;

@Mixin(ScaffoldingBlockItem.class)
public class ScaffoldingBlockItemMixin {
    @Expression("? < 7")
    @ModifyExpressionValue(
            method = "updatePlacementContext",
            at = @At("MIXINEXTRAS:EXPRESSION")
    )
    private boolean allowAnyDistance(boolean original) {
        return true;
    }
}

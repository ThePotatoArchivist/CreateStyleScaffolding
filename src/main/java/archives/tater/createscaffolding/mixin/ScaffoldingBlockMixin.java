package archives.tater.createscaffolding.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.ScaffoldingBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

@Mixin(ScaffoldingBlock.class)
public class ScaffoldingBlockMixin {
    @Shadow
    @Final
    public static BooleanProperty BOTTOM;

    @Shadow
    @Final
    private static VoxelShape SHAPE_UNSTABLE;

    @WrapMethod(
            method = "getDistance"
    )
    private static int noDistance(BlockGetter level, BlockPos pos, Operation<Integer> original) {
        return Math.min(original.call(level, pos), 1);
    }

    @WrapMethod(
            method = "getCollisionShape"
    )
    private VoxelShape solidFloating(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context, Operation<VoxelShape> original) {
        return state.getValue(BOTTOM) ? SHAPE_UNSTABLE : original.call(state, level, pos, context);
    }
}
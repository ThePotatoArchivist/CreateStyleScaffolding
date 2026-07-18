package archives.tater.createscaffolding.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ScaffoldingBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

@Mixin(ScaffoldingBlock.class)
public abstract class ScaffoldingBlockMixin {
    @Shadow
    @Final
    public static BooleanProperty BOTTOM;

    @Shadow
    @Final
    private static VoxelShape SHAPE_UNSTABLE;

    @Shadow
    protected abstract boolean isBottom(BlockGetter level, BlockPos pos, int distance);

    @Shadow
    public static int getDistance(BlockGetter level, BlockPos pos) {
        throw new UnsupportedOperationException("Implemented via mixin");
    }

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

    @WrapWithCondition(
            method = "updateShape",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/ScheduledTickAccess;scheduleTick(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/Block;I)V")
    )
    private boolean instantUpdate(ScheduledTickAccess instance, BlockPos pos, Block type, int tickDelay) {
        return false;
    }

    @ModifyReturnValue(
            method = "updateShape",
            at = @At("RETURN")
    )
    private BlockState instantUpdate(BlockState original, BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos) {
        return original.setValue(BOTTOM, isBottom(level, pos, getDistance(level, pos)));
    }
}
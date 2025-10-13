package net.milkev.lenientspawns.common.mixins;

import net.milkev.lenientspawns.common.LenientSpawns;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.EntityType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractBlock.AbstractBlockState.class)
public abstract class LenientSpawnsMixin {

    @Inject(at = @At("RETURN"), method = "allowsSpawning", cancellable = true) 
    public void lenientSpawnCheck(BlockView blockView, BlockPos blockPos, EntityType<?> entityType, CallbackInfoReturnable<Boolean> cir) {
        if(!cir.getReturnValue()) {
            if(!blockView.getBlockState(blockPos).isIn(LenientSpawns.LENIENT_SPAWNS_BLOCKED)) {
                BlockPos belowPos = blockPos.down();
                BlockState belowState = blockView.getBlockState(belowPos);
                //System.out.println("Attempting recalculate of allowsSpawning at [" + blockPos + "]");
                cir.setReturnValue(belowState.getBlock().getSettings().allowsSpawningPredicate.test(belowState, blockView, belowPos, entityType));
            }
        } /*else {
            System.out.println("Spawn allowed!");
        }*/
    }
}

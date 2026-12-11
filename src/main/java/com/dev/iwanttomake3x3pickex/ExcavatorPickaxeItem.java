package com.dev.iwanttomake3x3pickex;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class ExcavatorPickaxeItem extends PickaxeItem {
    private static boolean isBreakingExtra = false;

    public ExcavatorPickaxeItem(ToolMaterial material, float attackDamage, float attackSpeed, Properties properties) {
        super(material, attackDamage, attackSpeed, properties);
    }

    @Override
    public boolean mineBlock(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity miner) {
        boolean result = super.mineBlock(stack, level, state, pos, miner);

        if (!isBreakingExtra && !level.isClientSide() && miner instanceof ServerPlayer player) {
            if (this.isCorrectToolForDrops(stack, state)) {
                breakExtraBlocks(player, level, pos, stack);
            }
        }

        return result;
    }

    private void breakExtraBlocks(ServerPlayer player, Level level, BlockPos centerPos, ItemStack stack) {
        Direction direction = player.getDirection();
        boolean horizontal = Math.abs(player.getXRot()) < 45.0f;

        BlockPos min;
        BlockPos max;

        if (horizontal) {
            if (direction == Direction.NORTH || direction == Direction.SOUTH) {
                min = centerPos.offset(-1, -1, 0);
                max = centerPos.offset(1, 1, 0);
            } else {
                min = centerPos.offset(0, -1, -1);
                max = centerPos.offset(0, 1, 1);
            }
        } else {
            min = centerPos.offset(-1, 0, -1);
            max = centerPos.offset(1, 0, 1);
        }

        isBreakingExtra = true;
        try {
            for (BlockPos mutablePos : BlockPos.betweenClosed(min, max)) {
                BlockPos targetPos = mutablePos.immutable();
                if (targetPos.equals(centerPos)) continue;
                if (stack.isEmpty()) break;

                BlockState targetState = level.getBlockState(targetPos);
                if (!targetState.isAir()
                        && targetState.getDestroySpeed(level, targetPos) >= 0
                        && this.isCorrectToolForDrops(stack, targetState)) {
                    player.gameMode.destroyBlock(targetPos);
                }
            }
        } finally {
            isBreakingExtra = false;
        }
    }
}

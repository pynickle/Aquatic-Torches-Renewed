package com.euphony.aquatic_torches_renewed;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;

/**
 * Waterlogging shared by the standing and wall torches.
 * <p>
 * 26.3 still has {@code Fluids.FLOWING_WATER}. Source and flowing states are
 * {@code getSource(boolean)} and {@code getFlowing(int, boolean)}.
 * A waterlogged block schedules water from {@code updateShape}, the same hook
 * vanilla uses on {@code ChainBlock}.
 */
final class AquaticWater {
    static final IntegerProperty LEVEL = IntegerProperty.create("water_level", 1, 8);

    private AquaticWater() {
    }

    static BlockState copyFluid(BlockState state, FluidState fluid) {
        boolean flowing = fluid.getType() == Fluids.FLOWING_WATER;
        boolean water = flowing || fluid.getType() == Fluids.WATER;
        int amount = flowing ? fluid.getAmount() : 8;
        return state.setValue(BlockStateProperties.WATERLOGGED, water).setValue(LEVEL, amount);
    }

    static FluidState fluidState(BlockState state) {
        if (!state.getValue(BlockStateProperties.WATERLOGGED)) {
            return Fluids.EMPTY.defaultFluidState();
        }
        int amount = state.getValue(LEVEL);
        return amount >= 8 ? Fluids.WATER.getSource(false) : Fluids.WATER.getFlowing(amount, false);
    }

    static void schedule(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos) {
        if (state.getValue(BlockStateProperties.WATERLOGGED)) {
            ticks.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
    }

    static boolean placeLiquid(LevelAccessor level, BlockPos pos, BlockState state, FluidState fluidState) {
        if (!state.getValue(BlockStateProperties.WATERLOGGED) && fluidState.isSourceOfType(Fluids.WATER)) {
            if (!level.isClientSide()) {
                level.setBlockAndUpdate(pos, state.setValue(BlockStateProperties.WATERLOGGED, true).setValue(LEVEL, 8));
                level.scheduleTick(pos, fluidState.getType(), fluidState.getType().getTickDelay(level));
            }
            return true;
        }
        return false;
    }
}

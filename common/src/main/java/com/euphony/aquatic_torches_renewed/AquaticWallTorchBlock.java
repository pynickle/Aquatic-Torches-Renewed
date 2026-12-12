package com.euphony.aquatic_torches_renewed;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.WallTorchBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.FluidState;
import org.jspecify.annotations.Nullable;

public class AquaticWallTorchBlock extends WallTorchBlock implements SimpleWaterloggedBlock {
    public AquaticWallTorchBlock(SimpleParticleType particleType, Properties properties) {
        super(particleType, properties);
        this.registerDefaultState(this.defaultBlockState()
                .setValue(BlockStateProperties.WATERLOGGED, false)
                .setValue(AquaticWater.LEVEL, 8));
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext placeContext) {
        BlockState state = super.getStateForPlacement(placeContext);
        if (state == null) {
            return null;
        }
        return AquaticWater.copyFluid(state, placeContext.getLevel().getFluidState(placeContext.getClickedPos()));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(BlockStateProperties.WATERLOGGED, AquaticWater.LEVEL);
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return AquaticWater.fluidState(state);
    }

    @Override
    protected BlockState updateShape(
            BlockState state,
            LevelReader level,
            ScheduledTickAccess ticks,
            BlockPos pos,
            Direction directionToNeighbour,
            BlockPos neighbourPos,
            BlockState neighbourState,
            RandomSource random
    ) {
        AquaticWater.schedule(state, level, ticks, pos);
        return super.updateShape(state, level, ticks, pos, directionToNeighbour, neighbourPos, neighbourState, random);
    }

    @Override
    public boolean placeLiquid(LevelAccessor level, BlockPos pos, BlockState state, FluidState fluidState) {
        return AquaticWater.placeLiquid(level, pos, state, fluidState);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        Direction facing = state.getValue(FACING).getOpposite();
        double x = pos.getX() + 0.5 + 0.27 * facing.getStepX();
        double y = pos.getY() + 0.7 + 0.22;
        double z = pos.getZ() + 0.5 + 0.27 * facing.getStepZ();
        level.addParticle(ParticleTypes.UNDERWATER, x, y, z, 0.0, 0.0, 0.0);
        level.addParticle(ParticleTypes.GLOW_SQUID_INK, x, y, z, 0.0, 0.0, 0.0);
    }
}

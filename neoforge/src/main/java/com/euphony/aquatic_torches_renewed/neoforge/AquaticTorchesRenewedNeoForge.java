package com.euphony.aquatic_torches_renewed.neoforge;

import com.euphony.aquatic_torches_renewed.AquaticTorchesRenewed;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

@Mod(AquaticTorchesRenewed.MOD_ID)
public final class AquaticTorchesRenewedNeoForge {
    public AquaticTorchesRenewedNeoForge(IEventBus bus) {
        AquaticTorchesRenewed.init();

        ModItems.ITEMS.register(bus);
        ModBlocks.BLOCKS.register(bus);
        bus.addListener(AquaticTorchesRenewedNeoForge::buildContents);
    }

    private static void buildContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.insertAfter(
                    Items.REDSTONE_TORCH.getDefaultInstance(),
                    ModItems.AQUATIC_TORCH_ITEM.toStack(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
        }
    }
}

package com.example.actansu;

import java.util.function.Supplier;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(AcTansu.MODID)
public class AcTansu {
    public static final String MODID = "ac_tansu";

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final DeferredBlock<TansuBlock> TANSU_BLOCK = BLOCKS.registerBlock("tansu",
            TansuBlock::new,
            BlockBehaviour.Properties.of().noOcclusion().strength(2.0f));

    public static final DeferredItem<BlockItem> TANSU = ITEMS.registerSimpleBlockItem("tansu", TANSU_BLOCK);

    public static final Supplier<CreativeModeTab> FURNITURE_TAB = TABS.register("furniture",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.ac_tansu"))
                    .icon(() -> TANSU.get().getDefaultInstance())
                    .displayItems((params, output) -> output.accept(TANSU.get()))
                    .build());

    public AcTansu(IEventBus modBus) {
        BLOCKS.register(modBus);
        ITEMS.register(modBus);
        TABS.register(modBus);
    }
}

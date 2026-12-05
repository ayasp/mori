package com.example.actansu;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

/** Places the dresser structure (data/ac_tansu/structure/tansu.nbt) on the clicked face. */
public class TansuItem extends Item {
    private static final ResourceLocation STRUCTURE =
            ResourceLocation.fromNamespaceAndPath(AcTansu.MODID, "tansu");

    public TansuItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }
        ServerLevel serverLevel = (ServerLevel) level;
        BlockPos origin = context.getClickedPos().relative(context.getClickedFace());

        StructureTemplate template = serverLevel.getStructureManager().getOrCreate(STRUCTURE);
        template.placeInWorld(serverLevel, origin, origin, new StructurePlaceSettings(),
                serverLevel.getRandom(), Block.UPDATE_CLIENTS);

        if (context.getPlayer() != null && !context.getPlayer().getAbilities().instabuild) {
            context.getItemInHand().shrink(1);
        }
        return InteractionResult.CONSUME;
    }
}

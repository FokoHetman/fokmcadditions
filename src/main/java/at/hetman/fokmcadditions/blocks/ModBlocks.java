package at.hetman.fokmcadditions.blocks;

import at.hetman.fokmcadditions.fluids.ModFluids;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import static at.hetman.fokmcadditions.FokMCAdditions.MODID;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredBlock<LiquidBlock> BOOZY_HOT_CHOCOLATE_BLOCK = BLOCKS.registerBlock("boozy_hot_chocolate",
            properties -> new LiquidBlock(ModFluids.BOOZY_HOT_CHOCOLATE.get(), properties),
            BlockBehaviour.Properties.of().liquid().noLootTable().noCollission().strength(100.0F)
    );
}

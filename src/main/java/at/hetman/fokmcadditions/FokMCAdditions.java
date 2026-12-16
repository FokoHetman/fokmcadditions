package at.hetman.fokmcadditions;

import at.hetman.fokmcadditions.fluids.ModFluids;
import at.hetman.fokmcadditions.items.ModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.model.Material;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import umpaz.brewinandchewin.BrewinAndChewin;
import umpaz.brewinandchewin.common.registry.BnCCreativeTabs;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(FokMCAdditions.MODID)
public class FokMCAdditions {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "fokmcadditions";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();
    // Create a Deferred Register to hold Blocks which will all be registered under the "fokmcadditions" namespace
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    // Create a Deferred Register to hold Items which will all be registered under the "fokmcadditions" namespace
    // Create a Deferred Register to hold CreativeModeTabs which will all be registered under the "fokmcadditions" namespace
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    private static ResourceKey<CreativeModeTab> brewinandchewinTab;

    public FokMCAdditions(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModFluids.FLUID_TYPES.register(modEventBus);
        ModFluids.FLUIDS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
        NeoForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::addCreative);
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    

    private void commonSetup(FMLCommonSetupEvent event) {
        ResourceLocation location =
                ResourceLocation.fromNamespaceAndPath(
                        "fokmcadditions",
                        "models/block/boozy_hot_chocolate.json"
                );

        ResourceManager manager =
                Minecraft.getInstance().getResourceManager();

        System.out.println("MODEL EXISTS: " + manager.getResource(location).isPresent());
        LOGGER.info("FokMC init");
        brewinandchewinTab = BuiltInRegistries.CREATIVE_MODE_TAB.getResourceKey(BnCCreativeTabs.TAB_BREWIN_AND_CHEWIN).orElseThrow();
    }
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().equals(brewinandchewinTab)) {
            event.accept(ModItems.BOOZY_HOT_CHOCOLATE);
        }
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("FokMC Server init");
    }

}

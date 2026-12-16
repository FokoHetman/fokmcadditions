package at.hetman.fokmcadditions.fluids;

import at.hetman.fokmcadditions.FokMCAdditions;
import at.hetman.fokmcadditions.blocks.ModBlocks;
import net.minecraft.Util;
import net.minecraft.client.resources.model.Material;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import umpaz.brewinandchewin.neoforge.fluid.BnCFluidType;

import static at.hetman.fokmcadditions.FokMCAdditions.MODID;

public class ModFluids {
    public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(Registries.FLUID, MODID);
    public static final DeferredRegister<FluidType> FLUID_TYPES = DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, MODID);



    public static final DeferredHolder<FluidType, FluidType> BOOZY_HOT_CHOCOLATE_TYPE =  FLUID_TYPES.register("boozy_hot_chocolate",
                    id -> new FluidType(FluidType.Properties.create().descriptionId(Util.makeDescriptionId("fluid", id)).density(1000).viscosity(1000).temperature(300)));

    public static final DeferredHolder<Fluid, FlowingFluid> BOOZY_HOT_CHOCOLATE = FLUIDS.register("boozy_hot_chocolate", () -> new BaseFlowingFluid.Source(ModFluids.BOOZY_HOT_CHOCOLATE_PROPERTIES));
    public static final DeferredHolder<Fluid, BaseFlowingFluid.Flowing> FLOWING_BOOZY_HOT_CHOCOLATE = FLUIDS.register("flowing_boozy_hot_chocolate", () -> new BaseFlowingFluid.Flowing(ModFluids.BOOZY_HOT_CHOCOLATE_PROPERTIES));
    public static final BaseFlowingFluid.Properties BOOZY_HOT_CHOCOLATE_PROPERTIES = new BaseFlowingFluid.Properties(BOOZY_HOT_CHOCOLATE_TYPE, BOOZY_HOT_CHOCOLATE, FLOWING_BOOZY_HOT_CHOCOLATE)
        .block(ModBlocks.BOOZY_HOT_CHOCOLATE_BLOCK);
}
package at.hetman.fokmcadditions.fluids;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

import static at.hetman.fokmcadditions.FokMCAdditions.MODID;

@EventBusSubscriber(
        modid = MODID,
        value = Dist.CLIENT
)
public class ModFluidEvent {
    private static final ResourceLocation STILL = ResourceLocation.fromNamespaceAndPath(MODID, "block/boozy_hot_chocolate_still");
    private static final ResourceLocation FLOWING = ResourceLocation.fromNamespaceAndPath(MODID, "block/boozy_hot_chocolate_flowing");
    @SubscribeEvent
    public static void registerFluidExtensions(RegisterClientExtensionsEvent event) {
        event.registerFluidType(new IClientFluidTypeExtensions() {
            @Override
            public ResourceLocation getStillTexture() {
                return STILL;
            }
            @Override
            public ResourceLocation getFlowingTexture() {
                return FLOWING;
            }
            @Override
            public int getTintColor() {
                return 0xFFFFFFFF;
            }
        }, ModFluids.BOOZY_HOT_CHOCOLATE_TYPE.get());
    }
}
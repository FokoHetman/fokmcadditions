package at.hetman.fokmcadditions.items;

import at.hetman.fokmcadditions.FokMCAdditions;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import umpaz.brewinandchewin.BrewinAndChewin;
import umpaz.brewinandchewin.common.registry.BnCEffects;
import umpaz.brewinandchewin.common.registry.BnCItems;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FokMCAdditions.MODID);

    public static final DeferredItem<Item> BOOZY_HOT_CHOCOLATE = ITEMS.register("boozy_hot_chocolate",
            () -> new Beverage(
                    new Item.Properties().stacksTo(16).craftRemainder(BnCItems.TANKARD)
                    .food(new FoodProperties.Builder().nutrition(12).saturationModifier(0.8f)
                            .effect(new MobEffectInstance(BnCEffects.TIPSY, 7200, 2), 1.0F)
                            .effect(new MobEffectInstance(BnCEffects.INTOXICATION, 1200, 0), 1.0F)
                            .effect(new MobEffectInstance(getEffect("friendsandfoes", "penguins_glide"), 7200, 0), 1.0F)
                            .effect(new MobEffectInstance(getEffect("farmersdelight", "nourishment"), 7200, 0), 1.0F)
                            .alwaysEdible()
                            .build())
            )
    );
    private static Holder<MobEffect> getEffect(String namespace, String path) {
        return BuiltInRegistries.MOB_EFFECT.getHolderOrThrow(
                ResourceKey.create(
                        Registries.MOB_EFFECT,
                        ResourceLocation.fromNamespaceAndPath(namespace, path)
                )
        );
    }
}

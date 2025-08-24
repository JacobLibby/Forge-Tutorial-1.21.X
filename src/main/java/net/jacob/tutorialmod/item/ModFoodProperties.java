package net.jacob.tutorialmod.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoodProperties {
    public static final FoodProperties KOHLRABI = new FoodProperties.Builder().nutrition(2)
            .saturationModifier(0.25f)
            .effect(new MobEffectInstance(MobEffects.LEVITATION, 400), 0.90f)
            .effect(new MobEffectInstance(MobEffects.BLINDNESS, 350), 0.5f).build();

}

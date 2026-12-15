package show.tatd.mod;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import vectorwing.farmersdelight.common.registry.ModEffects;

// 26.3: hiệu ứng khi ăn/uống nằm trong component Consumable, không còn trong FoodProperties.
public class TATDFoodValues {
    public static final int FIFE_SECONDS = 100;    // 5 seconds
    public static final int TEN_SECONDS = 200;    // 10 seconds
    public static final int BRIEF_DURATION = 600;    // 30 seconds
    public static final int SHORT_DURATION = 1200;    // 1 minute
    public static final int MEDIUM_DURATION = 3600;    // 3 minutes
    public static final int LONG_DURATION = 6000;    // 5 minutes
    public static final int SUPER_LONG_DURATION = 24000;    // 20 minutes

    // Food
    public static final FoodProperties FRIED_SNIFFER_EGG = new FoodProperties.Builder()
            .nutrition(6).saturationModifier(0.6f).build();
    public static final FoodProperties CHEESE_PIE_SLICE = new FoodProperties.Builder()
            .nutrition(3).saturationModifier(0.5f).build();
    public static final FoodProperties CHERRY_CAKE_SLICE = new FoodProperties.Builder()
            .nutrition(4).saturationModifier(1f).build();
    public static final FoodProperties STUFFED_SNIFFER_EGG = new FoodProperties.Builder()
            .nutrition(16).saturationModifier(1f).build();
    public static final FoodProperties CHEESE_SLICE = new FoodProperties.Builder()
            .nutrition(5).saturationModifier(0.5f).build();
    public static final FoodProperties CHERRY_CHEESE_SLICE = new FoodProperties.Builder()
            .nutrition(6).saturationModifier(0.5f).build();
    public static final FoodProperties PITCHER_POD = new FoodProperties.Builder()
            .nutrition(1).saturationModifier(0.5f).alwaysEdible().build();
    public static final FoodProperties TORCHFLOWER_SEEDS = new FoodProperties.Builder()
            .nutrition(1).saturationModifier(0.5f).alwaysEdible().build();
    public static final FoodProperties DRINK = new FoodProperties.Builder()
            .alwaysEdible().build();
    public static final FoodProperties TARO = new FoodProperties.Builder()
            .nutrition(3).saturationModifier(0.75f).alwaysEdible().build();
    public static final FoodProperties COOKED_TARO = new FoodProperties.Builder()
            .nutrition(7).saturationModifier(1f).alwaysEdible().build();
    public static final FoodProperties LANTERN_FRUIT = new FoodProperties.Builder()
            .nutrition(2).saturationModifier(0.5f).alwaysEdible().build();
    public static final FoodProperties GOLDEN_LANTERN_FRUIT = new FoodProperties.Builder()
            .nutrition(4).saturationModifier(1.5f).alwaysEdible().build();

    // Consumable (hiệu ứng)
    public static final Consumable CHEESE_PIE_SLICE_EFFECTS = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION, FIFE_SECONDS, 0), 1.0F))
            .build();
    public static final Consumable CHERRY_CAKE_SLICE_EFFECTS = CHEESE_PIE_SLICE_EFFECTS;
    public static final Consumable CHERRY_CHEESE_SLICE_EFFECTS = CHEESE_PIE_SLICE_EFFECTS;
    public static final Consumable STUFFED_SNIFFER_EGG_EFFECTS = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModEffects.NOURISHMENT, LONG_DURATION, 0), 1.0F))
            .build();
    public static final Consumable PITCHER_POD_EFFECTS = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.RESISTANCE, TEN_SECONDS, 0), 1.0F))
            .build();
    public static final Consumable TORCHFLOWER_SEEDS_EFFECTS = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, TEN_SECONDS, 0), 1.0F))
            .build();
    public static final Consumable ANCIENT_COFFEE = Consumables.defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.RESISTANCE, MEDIUM_DURATION, 0), 1.0F))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, MEDIUM_DURATION, 0), 1.0F))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModEffects.COMFORT, MEDIUM_DURATION, 0), 1.0F))
            .build();
    public static final Consumable TORCHFLOWER_TEA = Consumables.defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, SHORT_DURATION, 0), 1.0F))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModEffects.COMFORT, MEDIUM_DURATION, 0), 1.0F))
            .build();
    public static final Consumable PITCHER_PLANT_TEA = Consumables.defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.RESISTANCE, SHORT_DURATION, 0), 1.0F))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModEffects.COMFORT, MEDIUM_DURATION, 0), 1.0F))
            .build();
    public static final Consumable CHERRY_PETAL_TEA = Consumables.defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION, BRIEF_DURATION, 0), 1.0F))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModEffects.COMFORT, MEDIUM_DURATION, 0), 1.0F))
            .build();
    public static final Consumable TARO_EFFECTS = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.RESISTANCE, TEN_SECONDS, 1), 1.0F))
            .build();
    public static final Consumable COOKED_TARO_EFFECTS = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.RESISTANCE, SHORT_DURATION, 1), 1.0F))
            .build();
    public static final Consumable LANTERN_FRUIT_EFFECTS = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, SHORT_DURATION, 0), 1.0F))
            .build();
    public static final Consumable GOLDEN_LANTERN_FRUIT_EFFECTS = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, MEDIUM_DURATION, 0), 1.0F))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.ABSORPTION, MEDIUM_DURATION, 0), 1.0F))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION, FIFE_SECONDS, 2), 1.0F))
            .build();
}

package net.fabricmc.example;

import net.fabricmc.api.ModInitializer;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ExampleMod implements ModInitializer {

    public static final Item CUSTOM_SPEAR = Registry.register(
        Registries.ITEM, 
        Identifier.of("modid", "custom_spear"), 
        new CustomSpearItem(new Item.Settings().maxDamage(2500))
    );

    @Override
    public void onInitialize() {
    }
}

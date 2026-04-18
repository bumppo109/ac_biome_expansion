package com.bumppo109.ac_biome_expansion.loot;

import com.bumppo109.ac_biome_expansion.ACBiomeExpansion;
import com.mojang.serialization.Codec;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModLootModifiers {

    public static final DeferredRegister<Codec<? extends IGlobalLootModifier>> LOOT_MODIFIER_SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, ACBiomeExpansion.MODID);

    // Correct way: use a lambda that returns the codec
    public static final RegistryObject<Codec<? extends IGlobalLootModifier>> COMPAT_CAVE_TABLET =
            LOOT_MODIFIER_SERIALIZERS.register("compat_cave_tablet", () -> CompatCaveTabletLootModifier.CODEC);

    public static void register(IEventBus eventBus) {
        LOOT_MODIFIER_SERIALIZERS.register(eventBus);
    }
}
package com.bumppo109.ac_biome_expansion.loot;

import com.github.alexmodguy.alexscaves.server.item.ACItemRegistry;
import com.github.alexmodguy.alexscaves.server.level.biome.ACBiomeRegistry;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;
import org.jetbrains.annotations.NotNull;

public class CompatCaveTabletLootModifier extends LootModifier {

    public static final Codec<CompatCaveTabletLootModifier> CODEC = RecordCodecBuilder.create(inst ->
            LootModifier.codecStart(inst).and(
                    inst.group(
                            ResourceKey.codec(Registries.BIOME).fieldOf("biome").forGetter(m -> m.biome),
                            Codec.FLOAT.fieldOf("chance").forGetter(m -> m.chance),
                            Codec.BOOL.fieldOf("replace").forGetter(m -> m.replace)
                    )
            ).apply(inst, CompatCaveTabletLootModifier::new));

    private final ResourceKey<Biome> biome;
    private final float chance;
    private final boolean replace;

    protected CompatCaveTabletLootModifier(LootItemCondition[] conditionsIn,
                                           ResourceKey<Biome> biome,
                                           float chance,
                                           boolean replace) {
        super(conditionsIn);
        this.biome = biome;
        this.chance = chance;
        this.replace = replace;
    }

    @NotNull
    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        if (context.getRandom().nextFloat() < chance) {
            if (replace) {
                generatedLoot.clear();
            }
            generatedLoot.add(getTablet());
        }
        return generatedLoot;
    }

    private ItemStack getTablet() {
        CompoundTag tag = new CompoundTag();
        ResourceKey<Biome> key = biome != null ? biome : ACBiomeRegistry.MAGNETIC_CAVES;
        tag.putString("CaveBiome", key.location().toString());

        ItemStack stack = new ItemStack(ACItemRegistry.CAVE_TABLET.get());
        stack.setTag(tag);
        return stack;
    }

    @Override
    public Codec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}
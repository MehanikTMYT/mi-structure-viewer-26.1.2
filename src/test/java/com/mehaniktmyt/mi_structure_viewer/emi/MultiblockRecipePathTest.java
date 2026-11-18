package com.mehaniktmyt.mi_structure_viewer.emi;

import java.util.Set;
import net.minecraft.resources.Identifier;

public final class MultiblockRecipePathTest {
    public static void main(String[] args) {
        String base = MultiblockRecipePath.of("modern_industrialization", "distillation_tower", null);
        String zero = MultiblockRecipePath.of("modern_industrialization", "distillation_tower", "0");
        for (String path : Set.of(base, zero,
                MultiblockRecipePath.of("another_mod", "distillation_tower", "0"),
                MultiblockRecipePath.of("modern_industrialization", "distillation_tower", "#0 / A"),
                MultiblockRecipePath.of("modern_industrialization", "variant_30/distillation_tower", null))) {
            Identifier.fromNamespaceAndPath("mi_structure_viewer", path);
        }
        if (!zero.equals(MultiblockRecipePath.of("modern_industrialization", "distillation_tower", "0"))) {
            throw new AssertionError("Variant ID is unstable");
        }
    }
}

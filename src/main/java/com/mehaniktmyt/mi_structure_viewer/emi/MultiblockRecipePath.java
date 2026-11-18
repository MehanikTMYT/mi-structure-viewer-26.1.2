package com.mehaniktmyt.mi_structure_viewer.emi;

import java.nio.charset.StandardCharsets;
import java.util.HexFormat;

final class MultiblockRecipePath {
    private MultiblockRecipePath() {}

    static String of(String namespace, String machinePath, String alternative) {
        // Keep the variant in its own segment so nested machine paths cannot alias it.
        String variant = alternative == null || alternative.isBlank() ? "default"
                : "variant_" + HexFormat.of().formatHex(alternative.getBytes(StandardCharsets.UTF_8));
        return "/multiblock/" + namespace + "/" + variant + "/" + machinePath;
    }
}

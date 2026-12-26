package com.bookfill;

import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;

@Mod(BookFillMod.MOD_ID)
public final class BookFillMod {
    public static final String MOD_ID = "bookfill";

    public BookFillMod() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, BookFillConfig.SPEC, "mods/bookfill-client.toml");
    }
}

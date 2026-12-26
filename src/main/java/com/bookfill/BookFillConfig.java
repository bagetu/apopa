package com.bookfill;

import net.minecraftforge.common.ForgeConfigSpec;

public final class BookFillConfig {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.IntValue PAGES_PER_BOOK;
    public static final ForgeConfigSpec.IntValue CHARS_PER_PAGE;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        builder.push("bookfill");
        PAGES_PER_BOOK = builder
                .comment("Number of pages generated in each book")
                .defineInRange("pages_per_book", 100, 1, Integer.MAX_VALUE);
        CHARS_PER_PAGE = builder
                .comment("Number of Unicode characters generated per page")
                .defineInRange("chars_per_page", 32000, 1, Integer.MAX_VALUE);
        builder.pop();
        SPEC = builder.build();
    }

    private BookFillConfig() {}
}

package com.bookfill;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.client.event.InputEvent;
import org.lwjgl.glfw.GLFW;

import java.util.Random;

@Mod.EventBusSubscriber(modid = BookFillMod.MOD_ID, value = Dist.CLIENT)
public final class BookFillKeybind {
    private static final KeyMapping FILL_BOOK = new KeyMapping(
            "key.bookfill.fill_book",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_G,
            "key.categories.bookfill"
    );
    private static final Random RANDOM = new Random();

    private BookFillKeybind() {}

    @Mod.EventBusSubscriber(modid = BookFillMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static final class ModBusEvents {
        private ModBusEvents() {}

        @SubscribeEvent
        public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
            event.register(FILL_BOOK);
        }
    }

    @SubscribeEvent
    public static void onKeyInput(InputEvent.Key event) {
        if (event.getAction() != GLFW.GLFW_PRESS || !FILL_BOOK.consumeClick()) {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null) {
            return;
        }

        ItemStack stack = minecraft.player.getMainHandItem();
        if (!stack.is(Items.WRITABLE_BOOK) && !stack.is(Items.WRITTEN_BOOK)) {
            minecraft.player.displayClientMessage(Component.literal("В основной руке нет книги."), true);
            return;
        }

        int pagesPerBook = BookFillConfig.PAGES_PER_BOOK.get();
        int charsPerPage = BookFillConfig.CHARS_PER_PAGE.get();
        ListTag pages = new ListTag();

        for (int pageIndex = 0; pageIndex < pagesPerBook; pageIndex++) {
            StringBuilder page = new StringBuilder(charsPerPage);
            for (int charIndex = 0; charIndex < charsPerPage; charIndex++) {
                int codePoint = 0x4E00 + RANDOM.nextInt(0x6E00 - 0x4E00 + 1);
                page.appendCodePoint(codePoint);
            }
            pages.add(StringTag.valueOf(page.toString()));
        }

        CompoundTag tag = stack.getOrCreateTag();
        tag.put("pages", pages);
        tag.putString("title", "BookFill");
        tag.putString("author", "BookFill");
        stack.setTag(tag);
        minecraft.player.displayClientMessage(
                Component.literal("BookFill: создано страниц — " + pagesPerBook), true);
    }
}

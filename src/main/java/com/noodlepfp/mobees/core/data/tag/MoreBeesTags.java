package com.noodlepfp.mobees.core.data.tag;

import com.noodlepfp.mobees.MoBeesModule;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.ApiStatus;

public class MoreBeesTags {

    @ApiStatus.Internal
    public static TagKey<Block> blockTag(String name) {
        return BlockTags.create(MoBeesModule.mobees(name));
    }

    @ApiStatus.Internal
    public static TagKey<Item> itemTag(String name) {
        return ItemTags.create(MoBeesModule.mobees(name));
    }

    private static TagKey<Item> forgeItemTag(String name) {
        return ItemTags.create(new ResourceLocation("forge", name));
    }

    private static TagKey<Block> forgeBlockTag(String name) {
        return BlockTags.create(new ResourceLocation("forge", name));
    }

    public static class Blocks {
        public static final TagKey<Block> FROGLIGHT = blockTag("froglight");
        public static final TagKey<Block> ROCKY_BEE_WALL = blockTag("hive_grounds/rocky");
        public static final TagKey<Block> ROCKY_CAVE_REPLACEABLE = blockTag("hive_grounds/rocky_cave_replaceable");
        public static final TagKey<Block> ALPINE_HIVE_GROUNDS = blockTag("hive_grounds/alpine");

        // Flowers
        public static final TagKey<Block> ROCK_FLOWERS_STONE = blockTag("flowers/rock");
        public static final TagKey<Block> ROCK_FLOWERS_COAL = blockTag("flowers/coal");
        public static final TagKey<Block> ROCK_FLOWERS_COPPER = blockTag("flowers/copper");
        public static final TagKey<Block> ROCK_FLOWERS_TIN = blockTag("flowers/tin");
        public static final TagKey<Block> ROCK_FLOWERS_LEAD = blockTag("flowers/lead");
        public static final TagKey<Block> ROCK_FLOWERS_ZINC = blockTag("flowers/zinc");
        public static final TagKey<Block> ROCK_FLOWERS_NICKEL = blockTag("flowers/nickel");
        public static final TagKey<Block> ROCK_FLOWERS_ALUMINUM = blockTag("flowers/aluminum");
        public static final TagKey<Block> ROCK_FLOWERS_SILVER = blockTag("flowers/silver");
        public static final TagKey<Block> ROCK_FLOWERS_OSMIUM = blockTag("flowers/osmium");
        public static final TagKey<Block> ROCK_FLOWERS_COBALT = blockTag("flowers/cobalt");
        public static final TagKey<Block> ROCK_FLOWERS_URANIUM = blockTag("flowers/uranium");
        public static final TagKey<Block> ROCK_FLOWERS_CERTUS_QUARTZ = blockTag("flowers/certus_quartz");
        public static final TagKey<Block> ROCK_FLOWERS_IRON = blockTag("flowers/iron");
        public static final TagKey<Block> ROCK_FLOWERS_GOLD = blockTag("flowers/gold");
        public static final TagKey<Block> ROCK_FLOWERS_LAPIS = blockTag("flowers/lapis");
        public static final TagKey<Block> ROCK_FLOWERS_REDSTONE = blockTag("flowers/redstone");
        public static final TagKey<Block> ROCK_FLOWERS_AMETHYST = blockTag("flowers/amethyst");
        public static final TagKey<Block> ROCK_FLOWERS_DIAMOND = blockTag("flowers/diamond");
        public static final TagKey<Block> ROCK_FLOWERS_EMERALD = blockTag("flowers/emerald");
        public static final TagKey<Block> ROCK_FLOWERS_SILICON = blockTag("flowers/silicon");
        public static final TagKey<Block> ROCK_FLOWERS_STEEL = blockTag("flowers/steel");
        public static final TagKey<Block> ROCK_FLOWERS_CHROMIUM = blockTag("flowers/chromium");
        public static final TagKey<Block> ROCK_FLOWERS_MAGNESIUM = blockTag("flowers/magnesium");
        public static final TagKey<Block> ROCK_FLOWERS_MANGANESE = blockTag("flowers/manganese");
        public static final TagKey<Block> ROCK_FLOWERS_MOLYBDENUM = blockTag("flowers/molybdenum");
        public static final TagKey<Block> ROCK_FLOWERS_NEODYMIUM = blockTag("flowers/neodymium");
        public static final TagKey<Block> ROCK_FLOWERS_PLATINUM = blockTag("flowers/platinum");
        public static final TagKey<Block> ROCK_FLOWERS_STAINLESS_STEEL = blockTag("flowers/stainless_steel");
        public static final TagKey<Block> ROCK_FLOWERS_THORIUM = blockTag("flowers/thorium");
        public static final TagKey<Block> ROCK_FLOWERS_TITANIUM = blockTag("flowers/titanium");
        public static final TagKey<Block> ROCK_FLOWERS_TUNGSTEN = blockTag("flowers/tungsten");
        public static final TagKey<Block> ROCK_FLOWERS_UNOBTANIUM = blockTag("flowers/unobtanium");
        public static final TagKey<Block> ROCK_FLOWERS_VANADIUM = blockTag("flowers/vanadium");
        public static final TagKey<Block> ROCK_FLOWERS_ZIRCONIUM = blockTag("flowers/zirconium");
        public static final TagKey<Block> ROCK_FLOWERS_HASTELLOY = blockTag("flowers/hastelloy");
        public static final TagKey<Block> ROCK_FLOWERS_KOVAR = blockTag("flowers/kovar");
        public static final TagKey<Block> FLOWERS_READABLE = blockTag("flowers/readable");

        // Mod Compat Ores
        public static final TagKey<Block> F_ORE_TIN = forgeBlockTag("ores/tin");
        public static final TagKey<Block> F_ORE_NICKEL = forgeBlockTag("ores/nickel");
        public static final TagKey<Block> F_ORE_LEAD = forgeBlockTag("ores/lead");
        public static final TagKey<Block> F_ORE_ZINC = forgeBlockTag("ores/zinc");
        public static final TagKey<Block> F_ORE_OSMIUM = forgeBlockTag("ores/osmium");
        public static final TagKey<Block> F_ORE_COBALT = forgeBlockTag("ores/cobalt");
        public static final TagKey<Block> F_ORE_ALUMINUM = forgeBlockTag("ores/aluminum");
        public static final TagKey<Block> F_ORE_SILVER = forgeBlockTag("ores/silver");
        public static final TagKey<Block> F_ORE_CERTUS_QUARTZ = forgeBlockTag("ores/certus_quartz");
        public static final TagKey<Block> F_ORE_URANIUM = forgeBlockTag("ores/uranium");

        // Mod Compat Storage Blocks
        public static final TagKey<Block> F_STORAGE_BLOCK_TIN = forgeBlockTag("storage_blocks/tin");
        public static final TagKey<Block> F_STORAGE_BLOCK_NICKEL = forgeBlockTag("storage_blocks/nickel");
        public static final TagKey<Block> F_STORAGE_BLOCK_LEAD = forgeBlockTag("storage_blocks/lead");
        public static final TagKey<Block> F_STORAGE_BLOCK_ZINC = forgeBlockTag("storage_blocks/zinc");
        public static final TagKey<Block> F_STORAGE_BLOCK_OSMIUM = forgeBlockTag("storage_blocks/osmium");
        public static final TagKey<Block> F_STORAGE_BLOCK_COBALT = forgeBlockTag("storage_blocks/cobalt");
        public static final TagKey<Block> F_STORAGE_BLOCK_ALUMINUM = forgeBlockTag("storage_blocks/aluminum");
        public static final TagKey<Block> F_STORAGE_BLOCK_SILVER = forgeBlockTag("storage_blocks/silver");
        public static final TagKey<Block> F_STORAGE_BLOCK_CERTUS_QUARTZ = forgeBlockTag("storage_blocks/certus_quartz");
        public static final TagKey<Block> F_STORAGE_BLOCK_URANIUM = forgeBlockTag("storage_blocks/uranium");
        public static final TagKey<Block> F_STORAGE_BLOCK_SILICON = forgeBlockTag("storage_blocks/silicon");
        public static final TagKey<Block> F_STORAGE_BLOCK_STEEL = forgeBlockTag("storage_blocks/steel");
        public static final TagKey<Block> F_STORAGE_BLOCK_CHROMIUM = forgeBlockTag("storage_blocks/chromium");
        public static final TagKey<Block> F_STORAGE_BLOCK_MAGNESIUM = forgeBlockTag("storage_blocks/magnesium");
        public static final TagKey<Block> F_STORAGE_BLOCK_MANGANESE = forgeBlockTag("storage_blocks/manganese");
        public static final TagKey<Block> F_STORAGE_BLOCK_MOLYBDENUM = forgeBlockTag("storage_blocks/molybdenum");
        public static final TagKey<Block> F_STORAGE_BLOCK_NEODYMIUM = forgeBlockTag("storage_blocks/neodymium");
        public static final TagKey<Block> F_STORAGE_BLOCK_PLATINUM = forgeBlockTag("storage_blocks/platinum");
        public static final TagKey<Block> F_STORAGE_BLOCK_STAINLESS_STEEL = forgeBlockTag("storage_blocks/stainless_steel");
        public static final TagKey<Block> F_STORAGE_BLOCK_THORIUM = forgeBlockTag("storage_blocks/thorium");
        public static final TagKey<Block> F_STORAGE_BLOCK_TITANIUM = forgeBlockTag("storage_blocks/titanium");
        public static final TagKey<Block> F_STORAGE_BLOCK_TUNGSTEN = forgeBlockTag("storage_blocks/tungsten");
        public static final TagKey<Block> F_STORAGE_BLOCK_UNOBTANIUM = forgeBlockTag("storage_blocks/unobtanium");
        public static final TagKey<Block> F_STORAGE_BLOCK_VANADIUM = forgeBlockTag("storage_blocks/vanadium");
        public static final TagKey<Block> F_STORAGE_BLOCK_ZIRCONIUM = forgeBlockTag("storage_blocks/zirconium");
        public static final TagKey<Block> F_STORAGE_BLOCK_HASTELLOY = forgeBlockTag("storage_blocks/hastelloy");
        public static final TagKey<Block> F_STORAGE_BLOCK_KOVAR = forgeBlockTag("storage_blocks/kovar");
    }

    public static class Items {
        public static final TagKey<Item> FROGLIGHT = itemTag("froglight");

        public static final TagKey<Item> BEE_FRAME = itemTag("bee_frame");
    }
}

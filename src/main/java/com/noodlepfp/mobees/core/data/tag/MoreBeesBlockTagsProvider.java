package com.noodlepfp.mobees.core.data.tag;

import com.noodlepfp.mobees.feature.MoreBeesApicultureBlocks;
import forestry.api.ForestryTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.Tags;
import thedarkcolour.modkit.data.MKTagsProvider;

public class MoreBeesBlockTagsProvider {

    public static void addTags(MKTagsProvider<Block> tags) {
        tags.tag(MoreBeesTags.Blocks.FROGLIGHT).add(Blocks.OCHRE_FROGLIGHT).add(Blocks.PEARLESCENT_FROGLIGHT)
                .add(Blocks.VERDANT_FROGLIGHT);

        tags.tag(ForestryTags.Blocks.MINEABLE_SCOOP).add(MoreBeesApicultureBlocks.BEEHIVE.blockArray());

        tags.tag(BlockTags.MINEABLE_WITH_AXE).add(MoreBeesApicultureBlocks.ALVEARY.blockArray());

        tags.tag(MoreBeesTags.Blocks.ROCKY_BEE_WALL).add(Blocks.STONE).add(Blocks.GRANITE).add(Blocks.ANDESITE)
                .add(Blocks.DIORITE);
        tags.tag(MoreBeesTags.Blocks.ALPINE_HIVE_GROUNDS).add(Blocks.SNOW_BLOCK).add(Blocks.POWDER_SNOW)
                .add(Blocks.PACKED_ICE);
        tags.tag(MoreBeesTags.Blocks.ROCKY_CAVE_REPLACEABLE).add(Blocks.STONE).add(Blocks.GRANITE).add(Blocks.ANDESITE)
                .add(Blocks.DIORITE).add(Blocks.DIRT);

        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_STONE).addTag(Tags.Blocks.STONE);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_COAL).addTag(Tags.Blocks.ORES_COAL)
                .addTag(Tags.Blocks.STORAGE_BLOCKS_COAL);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_COPPER).addTag(Tags.Blocks.ORES_COPPER)
                .addTag(Tags.Blocks.STORAGE_BLOCKS_COPPER);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_TIN).addOptionalTag(MoreBeesTags.Blocks.F_ORE_TIN)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_TIN);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_ZINC).addOptionalTag(MoreBeesTags.Blocks.F_ORE_ZINC)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_ZINC);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_LEAD).addOptionalTag(MoreBeesTags.Blocks.F_ORE_LEAD)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_LEAD);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_NICKEL).addOptionalTag(MoreBeesTags.Blocks.F_ORE_NICKEL)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_NICKEL);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_OSMIUM).addOptionalTag(MoreBeesTags.Blocks.F_ORE_OSMIUM)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_OSMIUM);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_COBALT).addOptionalTag(MoreBeesTags.Blocks.F_ORE_COBALT)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_COBALT);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_ALUMINUM).addOptionalTag(MoreBeesTags.Blocks.F_ORE_ALUMINUM)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_ALUMINUM);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_SILVER).addOptionalTag(MoreBeesTags.Blocks.F_ORE_SILVER)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_SILVER);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_URANIUM).addOptionalTag(MoreBeesTags.Blocks.F_ORE_URANIUM)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_URANIUM);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_CERTUS_QUARTZ)
                .addOptionalTag(MoreBeesTags.Blocks.F_ORE_CERTUS_QUARTZ)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_CERTUS_QUARTZ);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_IRON).addTag(Tags.Blocks.ORES_IRON)
                .addTag(Tags.Blocks.STORAGE_BLOCKS_IRON);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_GOLD).addTag(Tags.Blocks.ORES_GOLD)
                .addTag(Tags.Blocks.STORAGE_BLOCKS_GOLD);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_LAPIS).addTag(Tags.Blocks.ORES_LAPIS)
                .addTag(Tags.Blocks.STORAGE_BLOCKS_LAPIS);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_REDSTONE).addTag(Tags.Blocks.ORES_REDSTONE)
                .addTag(Tags.Blocks.STORAGE_BLOCKS_REDSTONE);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_AMETHYST).add(Blocks.SMALL_AMETHYST_BUD, Blocks.MEDIUM_AMETHYST_BUD,
                Blocks.LARGE_AMETHYST_BUD, Blocks.AMETHYST_CLUSTER)
                .addTag(Tags.Blocks.STORAGE_BLOCKS_AMETHYST);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_DIAMOND).addTag(Tags.Blocks.ORES_DIAMOND)
                .addTag(Tags.Blocks.STORAGE_BLOCKS_DIAMOND);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_EMERALD).addTag(Tags.Blocks.ORES_EMERALD)
                .addTag(Tags.Blocks.STORAGE_BLOCKS_EMERALD);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_SILICON)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_SILICON);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_STEEL)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_STEEL);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_CHROMIUM)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_CHROMIUM);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_MAGNESIUM)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_MAGNESIUM);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_MANGANESE)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_MANGANESE);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_MOLYBDENUM)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_MOLYBDENUM);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_NEODYMIUM)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_NEODYMIUM);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_PLATINUM)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_PLATINUM);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_STAINLESS_STEEL)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_STAINLESS_STEEL);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_THORIUM)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_THORIUM);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_TITANIUM)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_TITANIUM);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_TUNGSTEN)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_TUNGSTEN);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_UNOBTANIUM)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_UNOBTANIUM);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_VANADIUM)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_VANADIUM);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_ZIRCONIUM)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_ZIRCONIUM);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_HASTELLOY)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_HASTELLOY);
        tags.tag(MoreBeesTags.Blocks.ROCK_FLOWERS_KOVAR)
                .addOptionalTag(MoreBeesTags.Blocks.F_STORAGE_BLOCK_KOVAR);
        tags.tag(MoreBeesTags.Blocks.FLOWERS_READABLE).addTag(Tags.Blocks.BOOKSHELVES).add(Blocks.CHISELED_BOOKSHELF);
    }
}

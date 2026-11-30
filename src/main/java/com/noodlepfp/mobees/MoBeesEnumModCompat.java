package com.noodlepfp.mobees;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.Map;

public enum MoBeesEnumModCompat {

    ZINC("ingots/zinc", MoBeesModCompat.ZINC_INGOT),
    LEAD("ingots/lead", MoBeesModCompat.LEAD_INGOT),
    NICKEL("ingots/nickel", MoBeesModCompat.NICKEL_INGOT),
    OSMIUM("ingots/osmium", MoBeesModCompat.OSMIUM_INGOT),
    SILVER("ingots/silver", MoBeesModCompat.SILVER_INGOT),
    ALUMINUM("ingots/aluminum", MoBeesModCompat.ALUMINUM_INGOT),
    CERTUS("gems/certus_quartz", MoBeesModCompat.CERTUS_QUARTZ),
    URANIUM("ingots/uranium", MoBeesModCompat.URANIUM_INGOT),
    COBALT("ingots/cobalt", MoBeesModCompat.COBALT_INGOT),
    STEEL("ingots/steel", MoBeesModCompat.STEEL_INGOT),
    CHROMIUM("ingots/chromium", MoBeesModCompat.CHROMIUM_INGOT),
    HASTELLOY("ingots/hastelloy", MoBeesModCompat.HASTELLOY_INGOT),
    KOVAR("ingots/kovar", MoBeesModCompat.KOVAR_INGOT),
    MAGNESIUM("ingots/magnesium", MoBeesModCompat.MAGNESIUM_INGOT),
    MANGANESE("ingots/manganese", MoBeesModCompat.MANGANESE_INGOT),
    MOLYBDENUM("ingots/molybdenum", MoBeesModCompat.MOLYBDENUM_INGOT),
    NEODYMIUM("ingots/neodymium", MoBeesModCompat.NEODYMIUM_INGOT),
    PLATINUM("ingots/platinum", MoBeesModCompat.PLATINUM_INGOT),
    SILICON("ingots/silicon", MoBeesModCompat.SILICON_INGOT),
    STAINLESS_STEEL("ingots/stainless_steel", MoBeesModCompat.STAINLESS_STEEL_INGOT),
    THORIUM("ingots/thorium", MoBeesModCompat.THORIUM_INGOT),
    TIN("ingots/tin", MoBeesModCompat.TIN_INGOT),
    TITANIUM("ingots/titanium", MoBeesModCompat.TITANIUM_INGOT),
    TUNGSTEN("ingots/tungsten", MoBeesModCompat.TUNGSTEN_INGOT),
    UNOBTANIUM("ingots/unobtanium", MoBeesModCompat.UNOBTANIUM_INGOT),
    VANADIUM("ingots/vanadium", MoBeesModCompat.VANADIUM_INGOT),
    ZIRCONIUM("ingots/zirconium", MoBeesModCompat.ZIRCONIUM_INGOT);

    // the forge tag for the item
    private final String modCompatTag;
    private final Map<String, RegistryObject<Item>> itemLibrary;

    MoBeesEnumModCompat(String modCompatTag, Map<String, RegistryObject<Item>> itemLibrary) {
        this.modCompatTag = modCompatTag;
        this.itemLibrary = itemLibrary;
    }

    public TagKey<Item> getModCompatTag() {
        return TagKey.create(ForgeRegistries.ITEMS.getRegistryKey(),
                ResourceLocation.fromNamespaceAndPath("forge", modCompatTag));
    }

    public Map<String, RegistryObject<Item>> getItemLibrary() {
        return itemLibrary;
    }

    public boolean isItemLoadedByAnyMod() {
        for (String modId : itemLibrary.keySet()) {
            if (ModList.get().isLoaded(modId)) {
                return true;
            }
        }
        return false;
    }
}

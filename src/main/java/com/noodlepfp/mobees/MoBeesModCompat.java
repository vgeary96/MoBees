package com.noodlepfp.mobees;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraftforge.data.loading.DatagenModLoader;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.HashMap;
import java.util.Map;

import static com.noodlepfp.mobees.MoBeesModCompat.ModCompatIds.*;

public class MoBeesModCompat {
    private static final Map<String, DeferredRegister<Item>> itemRegistries = new HashMap<>();

    public static final Map<String, RegistryObject<Item>> ZINC_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> NICKEL_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> LEAD_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> SILVER_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> ALUMINUM_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> OSMIUM_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> URANIUM_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> COBALT_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> CERTUS_QUARTZ = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> STEEL_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> CHROMIUM_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> HASTELLOY_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> KOVAR_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> MAGNESIUM_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> MANGANESE_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> MOLYBDENUM_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> NEODYMIUM_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> PLATINUM_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> SILICON_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> STAINLESS_STEEL_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> THORIUM_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> TIN_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> TITANIUM_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> TUNGSTEN_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> UNOBTANIUM_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> VANADIUM_INGOT = new HashMap<>();
    public static final Map<String, RegistryObject<Item>> ZIRCONIUM_INGOT = new HashMap<>();

    static {
        ZINC_INGOT.put(create, item(create, "zinc_ingot"));
        ZINC_INGOT.put(allTheOres, item(allTheOres, "zinc_ingot"));
        ZINC_INGOT.put(gregTech, item(gregTech, "zinc_ingot"));
        ZINC_INGOT.put(immersiveGeology, item(immersiveGeology, "ingot_zinc"));

        NICKEL_INGOT.put(thermal, item(thermal, "nickel_ingot"));
        NICKEL_INGOT.put(allTheOres, item(allTheOres, "nickel_ingot"));
        NICKEL_INGOT.put(gregTech, item(gregTech, "nickel_ingot"));
        NICKEL_INGOT.put(railcraft, item(railcraft, "nickel_ingot"));
        NICKEL_INGOT.put(immersiveEngineering, item(immersiveEngineering, "ingot_nickel"));

        LEAD_INGOT.put(thermal, item(thermal, "lead_ingot"));
        LEAD_INGOT.put(allTheOres, item(allTheOres, "lead_ingot"));
        LEAD_INGOT.put(gregTech, item(gregTech, "lead_ingot"));
        LEAD_INGOT.put(mekanism, item(mekanism, "lead_ingot"));
        LEAD_INGOT.put(railcraft, item(railcraft, "lead_ingot"));
        LEAD_INGOT.put(immersiveEngineering, item(immersiveEngineering, "ingot_lead"));

        SILVER_INGOT.put(thermal, item(thermal, "silver_ingot"));
        SILVER_INGOT.put(allTheOres, item(allTheOres, "silver_ingot"));
        SILVER_INGOT.put(railcraft, item(railcraft, "silver_ingot"));
        SILVER_INGOT.put(immersiveEngineering, item(immersiveEngineering, "ingot_silver"));

        ALUMINUM_INGOT.put(immersiveEngineering, item(immersiveEngineering, "ingot_aluminum"));
        ALUMINUM_INGOT.put(allTheOres, item(allTheOres, "aluminum_ingot"));

        OSMIUM_INGOT.put(mekanism, item(mekanism, "ingot_osmium"));
        OSMIUM_INGOT.put(allTheOres, item(allTheOres, "osmium_ingot"));
        OSMIUM_INGOT.put(immersiveGeology, item(immersiveGeology, "ingot_osmium"));

        URANIUM_INGOT.put(immersiveEngineering, item(immersiveEngineering, "ingot_uranium"));
        STEEL_INGOT.put(immersiveEngineering, item(immersiveEngineering, "ingot_steel"));

        COBALT_INGOT.put(tinkers, item(tinkers, "cobalt_ingot"));
        COBALT_INGOT.put(immersiveGeology, item(immersiveGeology, "ingot_cobalt"));

        CERTUS_QUARTZ.put(appliedEnergistics, item(appliedEnergistics, "certus_quartz_crystal"));

        // IG compat
        CHROMIUM_INGOT.put(immersiveGeology, item(immersiveGeology, "ingot_chromium"));
        HASTELLOY_INGOT.put(immersiveGeology, item(immersiveGeology, "ingot_hastelloy"));
        KOVAR_INGOT.put(immersiveGeology, item(immersiveGeology, "ingot_kovar"));
        MAGNESIUM_INGOT.put(immersiveGeology, item(immersiveGeology, "ingot_magnesium"));
        MANGANESE_INGOT.put(immersiveGeology, item(immersiveGeology, "ingot_manganese"));
        MOLYBDENUM_INGOT.put(immersiveGeology, item(immersiveGeology, "ingot_molybdenum"));
        NEODYMIUM_INGOT.put(immersiveGeology, item(immersiveGeology, "ingot_neodymium"));
        PLATINUM_INGOT.put(immersiveGeology, item(immersiveGeology, "ingot_platinum"));
        SILICON_INGOT.put(immersiveGeology, item(immersiveGeology, "ingot_silicon"));
        STAINLESS_STEEL_INGOT.put(immersiveGeology, item(immersiveGeology, "ingot_stainless_steel"));
        THORIUM_INGOT.put(immersiveGeology, item(immersiveGeology, "ingot_thorium"));
        TIN_INGOT.put(immersiveGeology, item(immersiveGeology, "ingot_tin"));
        TITANIUM_INGOT.put(immersiveGeology, item(immersiveGeology, "ingot_titanium"));
        TUNGSTEN_INGOT.put(immersiveGeology, item(immersiveGeology, "ingot_tungsten"));
        UNOBTANIUM_INGOT.put(immersiveGeology, item(immersiveGeology, "ingot_unobtanium"));
        VANADIUM_INGOT.put(immersiveGeology, item(immersiveGeology, "ingot_vanadium"));
        ZIRCONIUM_INGOT.put(immersiveGeology, item(immersiveGeology, "ingot_zirconium"));
    }

    private static RegistryObject<Item> item(String modid, String name) {
        if (DatagenModLoader.isRunningDataGen()) {
            DeferredRegister<Item> registry = itemRegistries.computeIfAbsent(modid,
                    key -> DeferredRegister.create(Registries.ITEM, key));
            return registry.register(name, () -> new Item(new Item.Properties()));
        } else {
            return null;
        }
    }

    public static void registerModData() {
        var modBus = FMLJavaModLoadingContext.get().getModEventBus();

        for (var registry : itemRegistries.values()) {
            registry.register(modBus);
        }
    }

    public static class ModCompatIds {
        public static String thermal = "thermal";
        public static String appliedEnergistics = "ae2";
        public static String mekanism = "mekanism";
        public static String bigReactors = "bigreactors";
        public static String create = "create";
        public static String tinkers = "tconstruct";
        public static String immersiveEngineering = "immersiveengineering";
        public static String allTheOres = "alltheores";
        public static String gregTech = "gtceu";
        public static String railcraft = "railcraft";
        public static String immersiveGeology = "immersivegeology";
    }

}

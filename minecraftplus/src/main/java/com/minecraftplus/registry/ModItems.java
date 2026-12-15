package com.minecraftplus.registry;

import com.minecraftplus.MinecraftPlus;
import com.minecraftplus.item.*;
import net.minecraft.world.item.*;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MinecraftPlus.MODID);

    // ---- материалы ----
    public static final RegistryObject<Item> ALIEN_INGOT = plain("alien_ingot");
    public static final RegistryObject<Item> ALIEN_GEM = plain("alien_gem");
    public static final RegistryObject<Item> ROBOT_SCRAP = plain("robot_scrap");
    public static final RegistryObject<Item> ENERGY_CORE = plain("energy_core");
    public static final RegistryObject<Item> TITANIUM_INGOT = plain("titanium_ingot");
    public static final RegistryObject<Item> TITANIUM_PLATE = plain("titanium_plate");
    public static final RegistryObject<Item> CIRCUIT_BOARD = plain("circuit_board");
    public static final RegistryObject<Item> PLASMA_CHARGE = plain("plasma_charge");
    public static final RegistryObject<Item> STEEL_INGOT = plain("steel_ingot");
    public static final RegistryObject<Item> CRYSTALLINE_SHARD = plain("crystalline_shard");
    public static final RegistryObject<Item> MUTANT_FLESH = plain("mutant_flesh");
    public static final RegistryObject<Item> ALIEN_FRUIT = plain("alien_fruit");

    // ---- инструменты ----
    public static final RegistryObject<Item> ALIEN_PICKAXE = pickaxe("alien_pickaxe", Tiers.NETHERITE);
    public static final RegistryObject<Item> ALIEN_AXE = axe("alien_axe", Tiers.NETHERITE);
    public static final RegistryObject<Item> ALIEN_SHOVEL = shovel("alien_shovel", Tiers.NETHERITE);
    public static final RegistryObject<Item> ALIEN_SWORD = sword("alien_sword", Tiers.NETHERITE);
    public static final RegistryObject<Item> TITANIUM_PICKAXE = pickaxe("titanium_pickaxe", Tiers.DIAMOND);
    public static final RegistryObject<Item> TITANIUM_AXE = axe("titanium_axe", Tiers.DIAMOND);
    public static final RegistryObject<Item> TITANIUM_SHOVEL = shovel("titanium_shovel", Tiers.DIAMOND);
    public static final RegistryObject<Item> TITANIUM_SWORD = sword("titanium_sword", Tiers.DIAMOND);
    public static final RegistryObject<Item> STEEL_PICKAXE = pickaxe("steel_pickaxe", Tiers.IRON);
    public static final RegistryObject<Item> STEEL_AXE = axe("steel_axe", Tiers.IRON);
    public static final RegistryObject<Item> STEEL_SHOVEL = shovel("steel_shovel", Tiers.IRON);
    public static final RegistryObject<Item> STEEL_SWORD = sword("steel_sword", Tiers.IRON);

    // ---- броня ----
    public static final RegistryObject<Item> ALIEN_HELMET = armor("alien_helmet", ArmorItem.Type.HELMET);
    public static final RegistryObject<Item> ALIEN_CHESTPLATE = armor("alien_chestplate", ArmorItem.Type.CHESTPLATE);
    public static final RegistryObject<Item> ALIEN_LEGGINGS = armor("alien_leggings", ArmorItem.Type.LEGGINGS);
    public static final RegistryObject<Item> ALIEN_BOOTS = armor("alien_boots", ArmorItem.Type.BOOTS);

    // ---- оружие ----
    public static final RegistryObject<Item> PISTOL = ITEMS.register("pistol",
            () -> new GunItem(one().durability(300), 6.0F, 40.0D));
    public static final RegistryObject<Item> RIFLE = ITEMS.register("rifle",
            () -> new GunItem(one().durability(500), 9.0F, 80.0D));
    public static final RegistryObject<Item> SNIPER = ITEMS.register("sniper",
            () -> new GunItem(one().durability(400), 14.0F, 200.0D));
    public static final RegistryObject<Item> GRENADE = ITEMS.register("grenade",
            () -> new GrenadeItem(new Item.Properties()));
    public static final RegistryObject<Item> LEGENDARY_BLADE = ITEMS.register("legendary_blade",
            () -> new LegendaryBladeItem());

    // ---- посохи ----
    public static final RegistryObject<Item> STAFF_FIRE = ITEMS.register("staff_fire",
            () -> new StaffItem(one().durability(100), StaffItem.Element.FIRE));
    public static final RegistryObject<Item> STAFF_ICE = ITEMS.register("staff_ice",
            () -> new StaffItem(one().durability(100), StaffItem.Element.ICE));
    public static final RegistryObject<Item> STAFF_LIGHTNING = ITEMS.register("staff_lightning",
            () -> new StaffItem(one().durability(100), StaffItem.Element.LIGHTNING));
    public static final RegistryObject<Item> STAFF_HEALING = ITEMS.register("staff_healing",
            () -> new StaffItem(one().durability(100), StaffItem.Element.HEALING));

    // ---- особые ----
    public static final RegistryObject<Item> BOSS_BEACON = ITEMS.register("boss_beacon",
            () -> new BossBeaconItem(one().rarity(Rarity.EPIC)));
    public static final RegistryObject<Item> DRAGON_HORN = ITEMS.register("dragon_horn",
            () -> new DragonHornItem(one().rarity(Rarity.EPIC)));
    public static final RegistryObject<Item> AMULET_SPEED = ITEMS.register("amulet_speed",
            () -> new AmuletItem(one(), AmuletItem.Type.SPEED));
    public static final RegistryObject<Item> AMULET_STRENGTH = ITEMS.register("amulet_strength",
            () -> new AmuletItem(one(), AmuletItem.Type.STRENGTH));
    public static final RegistryObject<Item> AMULET_REGENERATION = ITEMS.register("amulet_regeneration",
            () -> new AmuletItem(one(), AmuletItem.Type.REGENERATION));

    // ---- яйца призыва ----
    public static final RegistryObject<Item> ROBOT_SPAWN_EGG = egg("robot_spawn_egg", ModEntities.ROBOT, 0x8FB6D4, 0x3A4A5A);
    public static final RegistryObject<Item> MUTANT_SPAWN_EGG = egg("mutant_spawn_egg", ModEntities.MUTANT, 0x6B8F5A, 0x2E3D26);
    public static final RegistryObject<Item> BEAST_SPAWN_EGG = egg("beast_spawn_egg", ModEntities.BEAST, 0x8A6B4A, 0x4A3320);
    public static final RegistryObject<Item> FLYING_MOB_SPAWN_EGG = egg("flying_mob_spawn_egg", ModEntities.FLYING_MOB, 0x9AA7C7, 0x3D4A66);
    public static final RegistryObject<Item> WATER_MOB_SPAWN_EGG = egg("water_mob_spawn_egg", ModEntities.WATER_MOB, 0x4AA7C7, 0x1D4A66);
    public static final RegistryObject<Item> PET_SPAWN_EGG = egg("pet_spawn_egg", ModEntities.PET, 0xD4A98F, 0x664A3D);
    public static final RegistryObject<Item> BOSS_SPAWN_EGG = egg("boss_spawn_egg", ModEntities.BOSS, 0x5A2E4F, 0xFF5500);
    public static final RegistryObject<Item> MACHINE_SPAWN_EGG = egg("machine_spawn_egg", ModEntities.MACHINE, 0xC74A4A, 0x661D1D);

    private static Item.Properties one() {
        return new Item.Properties().stacksTo(1);
    }

    private static RegistryObject<Item> plain(String name) {
        return ITEMS.register(name, () -> new Item(new Item.Properties()));
    }

    private static RegistryObject<Item> pickaxe(String name, Tiers tier) {
        return ITEMS.register(name, () -> new PickaxeItem(tier, new Item.Properties()));
    }

    private static RegistryObject<Item> axe(String name, Tiers tier) {
        return ITEMS.register(name, () -> new AxeItem(tier, new Item.Properties()));
    }

    private static RegistryObject<Item> shovel(String name, Tiers tier) {
        return ITEMS.register(name, () -> new ShovelItem(tier, new Item.Properties()));
    }

    private static RegistryObject<Item> sword(String name, Tiers tier) {
        return ITEMS.register(name, () -> new SwordItem(tier, new Item.Properties()));
    }

    private static RegistryObject<Item> armor(String name, ArmorItem.Type type) {
        return ITEMS.register(name, () -> new ArmorItem(ModArmorMaterials.ALIEN, type,
                new Item.Properties().durability(type.getDurability(38))));
    }

    private static RegistryObject<Item> egg(String name, net.minecraft.world.entity.EntityType<?> type, int primary, int secondary) {
        return ITEMS.register(name, () -> new SpawnEggItem(type, primary, secondary, new Item.Properties()));
    }
}

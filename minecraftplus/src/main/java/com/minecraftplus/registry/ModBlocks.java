package com.minecraftplus.registry;

import com.minecraftplus.MinecraftPlus;
import com.minecraftplus.block.ChargingStationBlock;
import com.minecraftplus.block.TechChestBlock;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, MinecraftPlus.MODID);

    public static final RegistryObject<Block> ALIEN_ORE = reg("alien_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE)
                    .strength(4.0F, 12.0F).requiresCorrectToolForDrops()
                    .sound(SoundType.NETHERITE), UniformInt.of(4, 9)));
    public static final RegistryObject<Block> ALIEN_BLOCK = reg("alien_block",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE)
                    .strength(6.0F, 20.0F).sound(SoundType.METAL)));
    public static final RegistryObject<Block> STEEL_BLOCK = reg("steel_block",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GRAY)
                    .strength(5.0F, 15.0F).sound(SoundType.METAL)));
    public static final RegistryObject<Block> TECH_CHEST = reg("tech_chest",
            () -> new TechChestBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_CYAN)
                    .strength(3.0F).sound(SoundType.WOOD)));
    public static final RegistryObject<Block> CHARGING_STATION = reg("charging_station",
            () -> new ChargingStationBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE)
                    .strength(3.5F).sound(SoundType.METAL)));
    public static final RegistryObject<Block> ALIEN_GRASS = reg("alien_grass",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIME)
                    .strength(0.6F).sound(SoundType.GRASS)));
    public static final RegistryObject<Block> ALIEN_STONE = reg("alien_stone",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_PURPLE)
                    .strength(2.0F, 8.0F).sound(SoundType.STONE)));

    private static RegistryObject<Block> reg(String name, java.util.function.Supplier<Block> supplier) {
        RegistryObject<Block> block = BLOCKS.register(name, supplier);
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        return block;
    }
}

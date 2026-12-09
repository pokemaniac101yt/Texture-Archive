package net.pokemaniac.texturemod.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
import net.pokemaniac.texturemod.TextureArchive;
import net.pokemaniac.texturemod.fluid.ModFluids;
import net.pokemaniac.texturemod.item.custom.ChiselItem;

import java.util.function.Function;

public class ModItems {

    // Item::new can be replaced with properties
    public static final Item WOODEN_CHISEL = registerItem("wooden_chisel", properties -> new ChiselItem(ToolMaterial.WOOD, properties));
    public static final Item STONE_CHISEL = registerItem("stone_chisel", properties -> new ChiselItem(ToolMaterial.STONE, properties));
    public static final Item COPPER_CHISEL = registerItem("copper_chisel", properties -> new ChiselItem(ToolMaterial.COPPER, properties));
    public static final Item IRON_CHISEL = registerItem("iron_chisel", properties -> new ChiselItem(ToolMaterial.IRON, properties));
    public static final Item GOLDEN_CHISEL = registerItem("golden_chisel", properties -> new ChiselItem(ToolMaterial.GOLD, properties));
    public static final Item DIAMOND_CHISEL = registerItem("diamond_chisel", properties -> new ChiselItem(ToolMaterial.DIAMOND, properties));
    public static final Item NETHERITE_CHISEL = registerItem("netherite_chisel", properties -> new ChiselItem(ToolMaterial.NETHERITE, properties));

    public static final Item LAVA_BUCKET_OLD = registerItem("lava_bucket_old", properties -> new BucketItem(ModFluids.LAVA_CLASSIC_0_0_13a.source(), properties.craftRemainder(Items.BUCKET).stacksTo(1)));
    public static final Item WATER_BUCKET_OLD = registerItem("water_bucket_old", properties -> new BucketItem(ModFluids.WATER_CLASSIC_0_0_12a.source(), properties.craftRemainder(Items.BUCKET).stacksTo(1)));


    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(TextureArchive.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(TextureArchive.MOD_ID, name)))));
    }

    public static void registerModItems() {
        TextureArchive.LOGGER.info("Registering Mod Items for" + TextureArchive.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(output -> {
            output.insertAfter(
                    Items.WOODEN_AXE,
                    WOODEN_CHISEL
            );
            output.insertAfter(
                    Items.STONE_AXE,
                    STONE_CHISEL
            );
            output.insertAfter(
                    Items.COPPER_AXE,
                    COPPER_CHISEL
            );
            output.insertAfter(
                    Items.IRON_AXE,
                    IRON_CHISEL
            );
            output.insertAfter(
                    Items.GOLDEN_AXE,
                    GOLDEN_CHISEL
            );
            output.insertAfter(
                    Items.DIAMOND_AXE,
                    DIAMOND_CHISEL
            );
            output.insertAfter(
                    Items.NETHERITE_AXE,
                    NETHERITE_CHISEL
            );
        });

    }
}

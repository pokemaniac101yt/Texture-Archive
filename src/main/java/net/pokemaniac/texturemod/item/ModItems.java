package net.pokemaniac.texturemod.item;

import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ToolMaterial;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.pokemaniac.texturemod.TextureArchive;
import net.pokemaniac.texturemod.fluid.ModFluids;
import net.pokemaniac.texturemod.item.custom.ChiselItem;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(TextureArchive.MOD_ID);

    public static final DeferredItem<Item> WOODEN_CHISEL = ITEMS.registerItem("wooden_chisel",
            properties -> new ChiselItem(ToolMaterial.WOOD, properties));
    public static final DeferredItem<Item> STONE_CHISEL = ITEMS.registerItem("stone_chisel",
            properties -> new ChiselItem(ToolMaterial.STONE, properties));
    public static final DeferredItem<Item> COPPER_CHISEL = ITEMS.registerItem("copper_chisel",
            properties -> new ChiselItem(ToolMaterial.COPPER, properties));
    public static final DeferredItem<Item> IRON_CHISEL = ITEMS.registerItem("iron_chisel",
            properties -> new ChiselItem(ToolMaterial.IRON, properties));
    public static final DeferredItem<Item> GOLDEN_CHISEL = ITEMS.registerItem("golden_chisel",
            properties -> new ChiselItem(ToolMaterial.GOLD, properties));
    public static final DeferredItem<Item> DIAMOND_CHISEL = ITEMS.registerItem("diamond_chisel",
            properties -> new ChiselItem(ToolMaterial.DIAMOND, properties));
    public static final DeferredItem<Item> NETHERITE_CHISEL = ITEMS.registerItem("netherite_chisel",
            properties -> new ChiselItem(ToolMaterial.NETHERITE, properties));


    public static final DeferredItem<BucketItem> WATER_BUCKET_OLD =
            ITEMS.registerItem("water_bucket_old",
                    properties -> new BucketItem(
                            ModFluids.WATER_CLASSIC_0_0_12a.get(),
                            properties
                                    .craftRemainder(Items.BUCKET)
                                    .stacksTo(1)
                    ));

    public static final DeferredItem<BucketItem> LAVA_BUCKET_OLD =
            ITEMS.registerItem("lava_bucket_old",
                    properties -> new BucketItem(
                            ModFluids.LAVA_CLASSIC_0_0_13a.get(),
                            properties
                                    .craftRemainder(Items.BUCKET)
                                    .stacksTo(1)
                    ));



    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}

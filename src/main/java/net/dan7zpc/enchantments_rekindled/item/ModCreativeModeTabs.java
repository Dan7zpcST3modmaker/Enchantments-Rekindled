package net.dan7zpc.enchantments_rekindled.item;

import net.dan7zpc.enchantments_rekindled.EnchantmentsRekindled;
import net.dan7zpc.enchantments_rekindled.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, EnchantmentsRekindled.MOD_ID);


    public static final Supplier<CreativeModeTab> ER_MOD_TAB = CREATIVE_MODE_TAB.register("mod_items_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.EXPERIOLITE.get()))
                    .title(Component.translatable("creativetab."+EnchantmentsRekindled.MOD_ID+".mod_items_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(Items.BOOK);
                        output.accept(ModItems.VOIDBOUND_BOOK);
                        output.accept(ModItems.GLIMMERING_BOOK);
                        output.accept(ModItems.NYCRIT);
                        output.accept(ModItems.EXPERIENCE_CRYSTAL);
                        output.accept(ModItems.EXPERIOLITE);
                        output.accept(ModItems.ETHERIUM_RUNIC_TEMPLATE);
                        output.accept(ModItems.ENCHANTMENT_UPGRADE_TEMPLATE);
                        output.accept(ModItems.EXPERIENCE_PRISM);
                        output.accept(ModBlocks.NYCRIT_BLOCK);
                        output.accept(ModBlocks.NYCRIT_ORE);
                        output.accept(ModBlocks.DEEPSLATE_NYCRIT_ORE);
                        output.accept(ModBlocks.ENCHANTMENTS_PEDESTAL);
                        output.accept(ModBlocks.ENCHANTMENTS_STONE);
                        output.accept(ModBlocks.ENCHANTMENTS_BRICKS);
                        output.accept(ModBlocks.SOAP_STONE);
                        output.accept(ModItems.ARCHETHER);
                        output.accept(ModItems.RAW_PROETHER);
                        output.accept(ModItems.PROETHER);
                        output.accept(ModItems.ETHERIUM);
                        output.accept(ModBlocks.TABLE_OF_KNOWLEDGE);
                        output.accept(ModBlocks.RITUAL_BLOCK);
                        output.accept(ModItems.VOIDPOWDER);
                        output.accept(ModItems.METAL_SCRAP);
                        output.accept(ModBlocks.METAL_SCRAP_BLOCK);
                        output.accept(ModItems.VOIDSTEEL_NUGGET);
                        output.accept(ModItems.VOIDSTEEL_INGOT);
                        output.accept(ModBlocks.VOIDSTEEL_BLOCK);
                        output.accept(ModItems.BROKER_SHARD);
                        output.accept(ModItems.NOCTETHER);
                        output.accept(ModItems.ABYSSAL_JAM);
                        output.accept(ModItems.ABYSSAL_CATALYST);
                        output.accept(ModItems.VOID_TRINKET);
                        output.accept(ModBlocks.BROKERITE);
                        output.accept(ModItems.VOIDOLITE);
                        output.accept(ModItems.ABYSSINE_RUNIC_TEMPLATE);
                        output.accept(ModItems.ABYSSAL_ESSENCE);
                        //output.accept(ModBlocks.ABYSSAL_BARRIER);
                        output.accept(ModItems.GLIMMER_ALLOY_INGOT);
                        output.accept(ModBlocks.NETHER_GLIMMER_ALLOY_ORE);
                        output.accept(ModBlocks.GLIMMER_ALLOY_BLOCK);
                        output.accept(ModBlocks.NETHER_BURNER_BLOCK);
                        output.accept(ModItems.PROLOGIUM);
                        output.accept(ModItems.RAW_INTERLUDIUM);
                        output.accept(ModItems.INTERLUDIUM);
                        output.accept(ModBlocks.INTERLUDIUM_BLOCK);
                        output.accept(ModItems.ABYSSINE);
                        output.accept(ModBlocks.ABYSSINE_BLOCK);
                        output.accept(ModBlocks.SLAG_BLOCK);
                    }).build());

    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TAB.register(eventBus);
    }
}

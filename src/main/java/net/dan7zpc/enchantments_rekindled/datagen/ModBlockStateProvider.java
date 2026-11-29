package net.dan7zpc.enchantments_rekindled.datagen;

import net.dan7zpc.enchantments_rekindled.EnchantmentsRekindled;
import net.dan7zpc.enchantments_rekindled.block.ModBlocks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, EnchantmentsRekindled.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(ModBlocks.NYCRIT_BLOCK);
        blockWithItem(ModBlocks.NYCRIT_ORE);
        blockWithItem(ModBlocks.ENCHANTMENTS_STONE);
        blockWithItem(ModBlocks.DEEPSLATE_NYCRIT_ORE);
        blockWithItem(ModBlocks.ABYSSAL_BARRIER);
        blockWithItem(ModBlocks.ENCHANTMENTS_BRICKS);
        blockWithItem(ModBlocks.SOAP_STONE);
        blockWithItem(ModBlocks.BROKER_STONE);
        blockWithItem(ModBlocks.BROKERITE);
        blockWithItem(ModBlocks.GLIMMER_ALLOY_BLOCK);
        blockWithItem(ModBlocks.NETHER_GLIMMER_ALLOY_ORE);
        blockWithItem(ModBlocks.VOIDSTEEL_BLOCK);
        blockWithItem(ModBlocks.INTERLUDIUM_BLOCK);
        blockWithItem(ModBlocks.ABYSSINE_BLOCK);
        blockWithItem(ModBlocks.SLAG_BLOCK);
        blockWithItem(ModBlocks.METAL_SCRAP_BLOCK);
    }

    private void blockWithItem (DeferredBlock<?> deferredBlock){
        simpleBlockWithItem(deferredBlock.get(),cubeAll(deferredBlock.get()));
    }
}

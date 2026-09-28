package net.rk.thingamajigs.datagen;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.rk.thingamajigs.Thingamajigs;
import net.rk.thingamajigs.block.TBlock;

import java.util.Optional;

public class Models extends ModelProvider {
    public Models(PackOutput output) {
        super(output, Thingamajigs.MODID);
    }

    public static ModelTemplate cubeAll = new ModelTemplate(
            Optional.of(Identifier.withDefaultNamespace("block/cube_all")),
            Optional.empty(),
            TextureSlot.ALL
    );

    @Override
    public void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        blockModels.createTrivialCube(TBlock.NOT_QUITE.get());


    }
}

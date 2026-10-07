package net.rk.thingamajigs.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.rk.thingamajigs.registry.LaserLightPatternDefinition;
import net.rk.thingamajigs.registry.TRegistries;

import java.util.Arrays;
import java.util.List;

public class LaserLightBE extends BlockEntity {
    public DyeColor laserColorByDye = DyeColor.WHITE;
    public int customColor = DyeColor.WHITE.getFireworkColor();
    public float xRot = 0.0f;
    public float yRot = 0.0f;
    public float zRot = 0.0f;
    public int height = 3;
    public float horizontalOscillation = 0.0f;
    public float verticalOscillation = 0.0f;
    public float horizontalOscillationMultiplier = 0.0f;
    public float verticalOscillationMultiplier = 0.0f;
    public String modes = "";
    public String colors = "";
    public String intervals = "";
    public String renderType = "default";
    public boolean useModes = false;

    public enum LaserMode implements StringRepresentable {
        NORMAL("normal"),
        FLASHING("flashing"),
        FADING("fading")
        ;
        public final String name;

        LaserMode(String modeName){
            name = modeName;
        }

        @Override
        public String getSerializedName() {
            return name;
        }
    }

    public LaserMode currentLaserMode = LaserMode.NORMAL;
    public int currentColor = 0;
    public int currentWaitInterval = 1;
    public String currentLaserPatternTranslation = "";
    public List<String> modesList = List.of();
    public List<String> colorsList = List.of();
    public List<String> intervalsList = List.of();
    public int index = 0;

    // format for lists: normal-flashing-flashing-normal
    // etc.: 1-20-90-5-6-117-7-89
    // more etc.: 12991239-219939193-1239921993-120129999

    public void prepareSpliteratorLists(){
        modesList = Arrays.stream(modes.split("-")).toList();
        colorsList = Arrays.stream(colors.split("-")).toList();
        intervalsList = Arrays.stream(intervals.split("-")).toList();
    }

    /**
     * A direct LaserLightPatternDefinition object can be passed in here
     * @param definition The LaserLightPatternDefinition to apply to this laser light
     */
    public void setLaserPatternDefinition(LaserLightPatternDefinition definition){
        if(definition != null){
            modes = definition.modes();
            colors = definition.colors();
            intervals = definition.durationTicks();
            currentLaserPatternTranslation = definition.patternNameTranslation();
        }
    }

    /**
     * Update the laser light to use a certain definition based on the id of the registered LaserLightPatternDefinition
     * @param indexOfPattern The id of the LaserLightPatternDefinition
     */
    public void updateLaserLight(int indexOfPattern){
        if(this.getLevel() != null){
            List<LaserLightPatternDefinition> definitions = this.getLevel().registryAccess().lookupOrThrow(TRegistries.LASER_LIGHT_PATTERN_KEY).stream().toList();

            currentLaserPatternTranslation = definitions.get(indexOfPattern).patternNameTranslation();
            modes = definitions.get(indexOfPattern).modes();
            colors = definitions.get(indexOfPattern).colors();
            intervals = definitions.get(indexOfPattern).durationTicks();
        }
    }

    public LaserLightBE(BlockPos worldPosition, BlockState blockState) {
        super(TBlockEntity.LASER_LIGHT_BE.get(), worldPosition, blockState);
    }

    public void updateBlock(){
        this.setChanged();
        if(this.getLevel() != null) {
            BlockState bs2 = this.getLevel().getBlockState(this.getBlockPos());
            this.getLevel().sendBlockUpdated(this.getBlockPos(), bs2, bs2, 3);
        }
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public void handleUpdateTag(ValueInput input) {
        this.loadAdditional(input);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return this.saveWithFullMetadata(registries);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.putInt("dye_laser_color",laserColorByDye.getId());
        output.putInt("custom_laser_color",customColor);

        output.putInt("height",height);
        output.putFloat("x_rot",xRot);
        output.putFloat("y_rot",yRot);
        output.putFloat("z_rot",zRot);
        output.putFloat("horz_osc",horizontalOscillation);
        output.putFloat("vert_osc",verticalOscillation);
        output.putFloat("horz_osc_multi",horizontalOscillationMultiplier);
        output.putFloat("vert_osc_multi",verticalOscillationMultiplier);

        output.putString("render_type",renderType);
        output.putBoolean("use_modes",useModes);

        output.putInt("index_of_values",index);

        output.putString("current_laser_mode","normal");
        output.putInt("current_color",currentColor);
        output.putInt("current_interval",currentWaitInterval);

        output.putString("modes_compressed",modes);
        output.putString("colors_compressed",colors);
        output.putString("intervals_compressed",intervals);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        laserColorByDye = DyeColor.byId(input.getIntOr("dye_laser_color", DyeColor.WHITE.getId()));
        customColor = input.getIntOr("custom_laser_color", DyeColor.WHITE.getTextureDiffuseColor());

        height = input.getIntOr("height",3);
        xRot = input.getFloatOr("x_rot",0.0f);
        yRot = input.getFloatOr("y_rot",0.0f);
        zRot = input.getFloatOr("z_rot",0.0f);
        horizontalOscillation = input.getFloatOr("horz_osc", 0.0f);
        verticalOscillation = input.getFloatOr("vert_osc", 0.0f);
        horizontalOscillationMultiplier = input.getFloatOr("horz_osc_multi", 0.0f);
        verticalOscillationMultiplier = input.getFloatOr("vert_osc_multi", 0.0f);

        renderType = input.getStringOr("render_type","default");
        useModes = input.getBooleanOr("use_modes",false);

        index = input.getIntOr("index_of_values", index);

        currentColor = input.getIntOr("current_color", DyeColor.WHITE.getTextureDiffuseColor());
        currentWaitInterval = input.getIntOr("current_interval", 20);

        modes = input.getStringOr("modes_compressed", "");
        colors = input.getStringOr("colors_compressed","");
        intervals = input.getStringOr("intervals_compressed", "");
    }

    public static void serverTick(Level level, BlockPos blockPos, BlockState blockState, LaserLightBE laserLight){
        if(level != null){
            if(level instanceof ServerLevel serverLevel){
                if(laserLight.useModes){
                    if(!laserLight.modesList.isEmpty() && !laserLight.colorsList.isEmpty() && !laserLight.intervalsList.isEmpty()){
                        if(laserLight.intervalsList.size() == laserLight.colorsList.size()
                                && laserLight.intervalsList.size() == laserLight.modesList.size()){
                            laserLight.prepareSpliteratorLists();
                            if(laserLight.index >= laserLight.intervalsList.size() - 1){
                                laserLight.index = 0;
                                laserLight.setChanged();
                            }
                            else{
                                if(level.getGameTime() % Integer.getInteger(laserLight.intervalsList.get(laserLight.index),20) == 0){
                                    try{
                                        laserLight.currentLaserMode = LaserMode.valueOf(laserLight.modesList.get(laserLight.index));
                                    }
                                    catch (Exception e){
                                        laserLight.currentLaserMode = LaserMode.NORMAL;
                                    }
                                    try {
                                        laserLight.currentColor = Integer.decode(laserLight.colorsList.get(laserLight.index));
                                    }
                                    catch (Exception e){
                                        laserLight.currentColor = DyeColor.WHITE.getTextureDiffuseColor();
                                    }
                                    try{
                                        laserLight.currentWaitInterval = Integer.decode(laserLight.intervalsList.get(laserLight.index));
                                    }
                                    catch (Exception e){
                                        laserLight.currentWaitInterval = 20;
                                    }
                                    laserLight.index++;
                                    laserLight.updateBlock();
                                }
                            }
                        }
                        else {
                            laserLight.index = 0;
                            laserLight.setChanged();
                        }
                    }
                }
                else{
                    if(laserLight.index != 0){
                        laserLight.currentColor = DyeColor.WHITE.getTextureDiffuseColor();
                        laserLight.currentLaserMode = LaserMode.NORMAL;
                        laserLight.currentLaserPatternTranslation = "laser_light_pattern_definition.thingamajigs.none";
                        laserLight.currentWaitInterval = 20;
                        laserLight.index = 0;
                        laserLight.setChanged();
                    }
                }
            }
        }
    }
}

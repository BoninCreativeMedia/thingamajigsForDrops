package net.rk.thingamajigs.registry;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.RegistryFileCodec;

public record LaserLightPatternDefinition(Identifier assetId, String patternNameTranslation, String modes, String colors, String durationTicks) {
    public static final Codec<LaserLightPatternDefinition> DIRECT_CODEC = RecordCodecBuilder.create(
            (i) ->
                    i.group(
                            Identifier.CODEC.fieldOf("asset_id").forGetter(LaserLightPatternDefinition::assetId),
                            Codec.STRING.fieldOf("translation_key").forGetter(LaserLightPatternDefinition::patternNameTranslation),
                            Codec.STRING.fieldOf("modes").forGetter(LaserLightPatternDefinition::modes),
                            Codec.STRING.fieldOf("colors").forGetter(LaserLightPatternDefinition::colors),
                            Codec.STRING.fieldOf("durationTicks").forGetter(LaserLightPatternDefinition::durationTicks)
                            ).apply(i, LaserLightPatternDefinition::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, LaserLightPatternDefinition> DIRECT_STREAM_CODEC =
            StreamCodec.composite(
                    Identifier.STREAM_CODEC, LaserLightPatternDefinition::assetId,
                    ByteBufCodecs.STRING_UTF8, LaserLightPatternDefinition::patternNameTranslation,
                    ByteBufCodecs.STRING_UTF8, LaserLightPatternDefinition::modes,
                    ByteBufCodecs.STRING_UTF8, LaserLightPatternDefinition::colors,
                    ByteBufCodecs.STRING_UTF8, LaserLightPatternDefinition::durationTicks,
                    LaserLightPatternDefinition::new);

    public static final Codec<Holder<LaserLightPatternDefinition>> CODEC =
            RegistryFileCodec.create(TRegistries.LASER_LIGHT_PATTERN_KEY, DIRECT_CODEC);

    public static final StreamCodec<RegistryFriendlyByteBuf, Holder<LaserLightPatternDefinition>> STREAM_CODEC =
            ByteBufCodecs.holder(TRegistries.LASER_LIGHT_PATTERN_KEY, DIRECT_STREAM_CODEC);

    @Override
    public Identifier assetId() {
        return assetId;
    }

    @Override
    public String patternNameTranslation() {
        return patternNameTranslation;
    }

    @Override
    public String durationTicks() {
        return durationTicks;
    }

    @Override
    public String colors() {
        return colors;
    }

    @Override
    public String modes() {
        return modes;
    }
}

package net.rk.thingamajigs.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ColorCollection;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.rk.thingamajigs.Thingamajigs;
import net.rk.thingamajigs.block.TBlocks;
import net.rk.thingamajigs.entity.TEntity;
import net.rk.thingamajigs.item.TItems;

public class Language extends LanguageProvider {
    public Language(PackOutput output) {
        super(output, Thingamajigs.MODID, "en_us");
    }

    public void addCategory(Thingamajigs.Category category, String nameValue, String descValue) {
        add("category.thingamajigs." + category.getSerializedName(), Component.literal(nameValue));
        add("category.thingamajigs." + category.getSerializedName() + ".desc", Component.literal(descValue));
    }

    public void addBlockWithDescription(Block block,String name,String desc){
        add(block.getDescriptionId(),name);
        add(block.getDescriptionId() + ".desc",desc);
    }

    public void paintings(){
        // anole
        add("painting.thingamajigs.anole.author","CMB");
        add("painting.thingamajigs.anole.title","Anolis sagrei");
        // blue people
        add("painting.thingamajigs.blue_people.author","CMB");
        add("painting.thingamajigs.blue_people.title","A Group Of Blue");
        // brick figure
        add("painting.thingamajigs.brick_figure.author","BM & CMB");
        add("painting.thingamajigs.brick_figure.title","The Brick Figure");
        // colors
        add("painting.thingamajigs.colors.author","CMB");
        add("painting.thingamajigs.colors.title","Colour Colors");
        // crossing
        add("painting.thingamajigs.crossing.author","CMB");
        add("painting.thingamajigs.crossing.title","Railroadways Crossing");
        // a farm painting
        add("painting.thingamajigs.farm.author","Unknown");
        add("painting.thingamajigs.farm.title","Ye Olde Farm");
        // finale world
        add("painting.thingamajigs.finale_world.author","CMB");
        add("painting.thingamajigs.finale_world.title","The Final Frontier");
        // a pile on fire
        add("painting.thingamajigs.fire_pile.author","CMB");
        add("painting.thingamajigs.fire_pile.title","A Pile On Fire");
        // flame bomber
        add("painting.thingamajigs.flame_bomber.author","CMB");
        add("painting.thingamajigs.flame_bomber.title","Island Destroyer");
        // historical place
        add("painting.thingamajigs.history_center.author","CMB");
        add("painting.thingamajigs.history_center.title","Historical Collection Place");
        // ice out of bounds
        add("painting.thingamajigs.icy_physics.author","CMB");
        add("painting.thingamajigs.icy_physics.title","Camera Out Of Ice");
        // isles
        add("painting.thingamajigs.island.author","CMB");
        add("painting.thingamajigs.island.title","Isles Map");
        // legacy mod version
        add("painting.thingamajigs.legacy.author","CMB");
        add("painting.thingamajigs.legacy.title","Classic Thingamajigs");
        // lilies
        add("painting.thingamajigs.lilies.author","CMB");
        add("painting.thingamajigs.lilies.title","Water Lilies");
        // a quite lovely world
        add("painting.thingamajigs.lovely.author","CMB");
        add("painting.thingamajigs.lovely.title","Quite A Lovely World");
        // the mansion
        add("painting.thingamajigs.mansion.author","CMB");
        add("painting.thingamajigs.mansion.title","The Mansion");
        // mysterious realm of strange and bizarre things
        add("painting.thingamajigs.mysterious.author","CMB");
        add("painting.thingamajigs.mysterious.title","A Rather Mysterious Zone");
        // oppose the twin of darkness
        add("painting.thingamajigs.oppose.author","CMB");
        add("painting.thingamajigs.oppose.title","Oppose The Threat And Accept The Aid");
        // portable light on door
        add("painting.thingamajigs.portable_light_switch.author","CMB");
        add("painting.thingamajigs.portable_light_switch.title","The Quirky Yet Handy Light");
        // railroad cabinet
        add("painting.thingamajigs.railroad_cabinet.author","CMB");
        add("painting.thingamajigs.railroad_cabinet.title","Cabinet Of Many Uses");
        // seasonings greetings
        add("painting.thingamajigs.seasonings_greetings.author","CMB");
        add("painting.thingamajigs.seasonings_greetings.title","Seasonings Greetings");
        // a field with a sign in it
        add("painting.thingamajigs.sign_field.author","CMB");
        add("painting.thingamajigs.sign_field.title","The Sign In The Field");
        // legendary speedy the cat
        add("painting.thingamajigs.speedy_cat.author","CMB");
        add("painting.thingamajigs.speedy_cat.title","The Shy But Fast One");
        // test card
        add("painting.thingamajigs.test_card_parody.author","CMB");
        add("painting.thingamajigs.test_card_parody.title","Famous Test Pattern Parody");
        // characters
        add("painting.thingamajigs.the_chars.author","CMB");
        add("painting.thingamajigs.the_chars.title","Abstract Characters");
        // players of the game
        add("painting.thingamajigs.the_players.author","BM & CMB");
        add("painting.thingamajigs.the_players.title","Players Ready To Play");
        // turtle
        add("painting.thingamajigs.turtle.author","CMB");
        add("painting.thingamajigs.turtle.title","Turtle In The Tallgrass");
        // vulture
        add("painting.thingamajigs.vulture.author","BM & CMB");
        add("painting.thingamajigs.vulture.title","Menacing Stare");
    }

    public void soundSubtitles(){
        add("thingamajigs.subtitle.horn","Alarm blares");
        add("thingamajigs.subtitle.code","Alarm rhythmically beeps");
        add("thingamajigs.subtitle.beep","Alarm beeps");
        add("thingamajigs.subtitle.doorbell","Doorbell chimes");
        add("thingamajigs.subtitle.poop","Something farts");
        add("thingamajigs.subtitle.poop_break","Something gases");
        add("thingamajigs.subtitle.poop_hit","Something squishes");
        add("thingamajigs.subtitle.poop_step","Something softly squishes");
        add("thingamajigs.subtitle.large_poop","Something loudly farts");
        add("thingamajigs.subtitle.air","Something hisses");
        add("thingamajigs.subtitle.water_noise","Something quietly drips");
        add("thingamajigs.subtitle.pop","Something loudly bursts");
        add("thingamajigs.subtitle.error","Something errors out");
        add("thingamajigs.subtitle.squeak","Something squeaks");
        add("thingamajigs.subtitle.plastic_shuffling","Something shuffles");
        add("thingamajigs.subtitle.static","Something makes noise");
        add("thingamajigs.subtitle.mobile_beep","Something beeps");
        add("thingamajigs.subtitle.birds_perhaps","Distorted bird noises");
        add("thingamajigs.subtitle.not_a_number","Distorted phone noises");
        add("thingamajigs.subtitle.no_service","Special information tones play");
        add("thingamajigs.subtitle.song_maybe","Distorted song plays");

        add("thingamajigs.subtitle.instrument.kick","Kick Drum bangs");
        add("thingamajigs.subtitle.instrument.snare","Snare Drum rattles");
        add("thingamajigs.subtitle.instrument.tom","Tom Drum rumbles");
        add("thingamajigs.subtitle.instrument.floor_tom","Floor Tom Drum rumbles muffled");
        add("thingamajigs.subtitle.instrument.hihat","Hi-Hat hisses");
        add("thingamajigs.subtitle.instrument.crash","Crash Cymbal smashes");
        add("thingamajigs.subtitle.instrument.conga","Conga clunks quickly");
        add("thingamajigs.subtitle.instrument.bongo","Bongo clunks quickly");

        add("thingamajigs.subtitle.metallic_hit","Instrument clangs");
        add("thingamajigs.subtitle.natural_hit","Instrument crinkles");
        add("thingamajigs.subtitle.paper_hit","Instrument crinkles");
        add("thingamajigs.subtitle.rattle_hit","Instrument rattles");
    }

    @Override
    protected void addTranslations() {
        soundSubtitles();
        paintings();
        // menus and containers
        add("itemGroup.thingamajigs.decorations","Thingamajigs");
        add("screen.thingamajigs.laser_light.title","Laser Light");
        add("button.thingamajigs.general.update","Update");

        add("label.screen.thingamajigs.laser_light.color","Color: %s");
        add("label.screen.thingamajigs.laser_light.translucent","Translucent: %s");
        add("label.screen.thingamajigs.laser_light.interval","Interval: %s");
        add("label.screen.thingamajigs.laser_light.oscillations","hOsc: %s hOscM: %s vOsc: %s vOscM: %s");
        add("label.screen.thingamajigs.laser_light.height_scale","Height: %s Scale: %s");
        add("checkbox.thingamajigs.laser_light.translucent_mode_toggle","Translucent");

        add("button.thingamajigs.laser_light.dec_hosc","< H-Osc");
        add("button.thingamajigs.laser_light.inc_hosc","H-Osc >");
        add("button.thingamajigs.laser_light.dec_hosc_multi","< H-Osc Multi");
        add("button.thingamajigs.laser_light.inc_hosc_multi","H-Osc Multi >");

        add("button.thingamajigs.laser_light.dec_vosc","< V-Osc");
        add("button.thingamajigs.laser_light.inc_vosc","V-Osc >");
        add("button.thingamajigs.laser_light.dec_vosc_multi","< V-Osc Multi");
        add("button.thingamajigs.laser_light.inc_vosc_multi","V-Osc Multi >");

        add("button.thingamajigs.laser_light.dec_interval","< Interval");
        add("button.thingamajigs.laser_light.inc_interval","Interval >");
        add("button.thingamajigs.laser_light.dec_scale","< Scale");
        add("button.thingamajigs.laser_light.inc_scale","Scale >");
        add("button.thingamajigs.laser_light.dec_height","< Height");
        add("button.thingamajigs.laser_light.inc_height","Height >");
        // rubber wood block set
        add(TBlocks.RUBBER_PLANKS.get(),"Rubber Planks");
        add(TBlocks.RUBBER_LOG.get(),"Rubber Log");
        add(TBlocks.RUBBER_WOOD.get(),"Rubber Wood");
        add(TBlocks.STRIPPED_RUBBER_LOG.get(),"Stripped Rubber Log");
        add(TBlocks.STRIPPED_RUBBER_WOOD.get(),"Stripped Rubber Wood");
        add(TBlocks.RUBBER_LEAVES.get(),"Rubber Leaves");
        add(TBlocks.RUBBER_SAPLING.get(),"Rubber Sapling");
        add(TBlocks.POTTED_RUBBER_SAPLING.get(),"Potted Rubber Sapling");
        add(TBlocks.RUBBER_SLAB.get(),"Rubber Slab");
        add(TBlocks.RUBBER_STAIRS.get(),"Rubber Stairs");
        add(TBlocks.RUBBER_SHELF.get(),"Rubber Shelf");
        add(TBlocks.RUBBER_FENCE.get(),"Rubber Fence");
        add(TBlocks.RUBBER_FENCE_GATE.get(),"Rubber Fence Gate");
        add(TBlocks.RUBBER_SIGN.get(),"Rubber Sign");
        add(TBlocks.RUBBER_WALL_SIGN.get(),"Rubber Wall Sign");
        add(TBlocks.RUBBER_WALL_HANGING_SIGN.get(),"Rubber Wall Hanging Sign");
        add(TBlocks.RUBBER_HANGING_SIGN.get(),"Rubber Hanging Sign");
        add(TBlocks.RUBBER_BUTTON.get(),"Rubber Button");
        add(TBlocks.RUBBER_PRESSURE_PLATE.get(),"Rubber Pressure Plate");
        add(TBlocks.RUBBER_DOOR.get(),"Rubber Door");
        add(TBlocks.RUBBER_TRAPDOOR.get(),"Rubber Trapdoor");
        add(TItems.RUBBER_BOAT.get(),"Rubber Boat");
        add(TItems.RUBBER_CHEST_BOAT.get(),"Rubber Chest Boat");
        add(TItems.RUBBER_SIGN.asItem(),"Rubber Sign");
        add(TItems.RUBBER_HANGING_SIGN.asItem(),"Rubber Hanging Sign");
        add(TEntity.RUBBER_BOAT.get(),"Rubber Boat");
        add(TEntity.RUBBER_CHEST_BOAT.get(),"Rubber Chest Boat");
        add(TBlocks.RUBBER_LANE.get(),"Rubber Lane");
        // lanes
        add(TBlocks.OAK_LANE.get(),"Oak Lane");
        add(TBlocks.SPRUCE_LANE.get(),"Spruce Lane");
        add(TBlocks.BIRCH_LANE.get(),"Birch Lane");
        add(TBlocks.JUNGLE_LANE.get(),"Jungle Lane");
        add(TBlocks.ACACIA_LANE.get(),"Acacia Lane");
        add(TBlocks.DARK_OAK_LANE.get(),"Dark Oak Lane");
        add(TBlocks.MANGROVE_LANE.get(),"Mangrove Lane");
        add(TBlocks.CHERRY_LANE.get(),"Cherry Lane");
        add(TBlocks.PALE_OAK_LANE.get(),"Pale Oak Lane");
        add(TBlocks.BAMBOO_LANE.get(),"Bamboo Lane");
        add(TBlocks.CRIMSON_LANE.get(),"Crimson Lane");
        add(TBlocks.WARPED_LANE.get(),"Warped Lane");
        // blocks
        addBlockWithDescription(TBlocks.NOT_QUITE.get(),"The Not Quite Block","It wanted to be self similar, but is not");
        addBlockWithDescription(TBlocks.CUSTOMIZABLE_COPYING_DECO.get(),"Customizable Copying Deco","Can be customized with the Customization, Randomize, and Rendering tools");
        add(TBlocks.BASIC_BATHROOM_TILE.get(),"Basic Bathroom Tile");
        add(TBlocks.MINIGOLF_GRASS_BLOCK.get(),"Minigolf Grass Block");
        add(TBlocks.MINIGOLF_HOLE.get(),"Minigolf Grass Hole Block");
        add(TBlocks.FAN_BLOCK_OFF.get(),"Stopped Fan Block");
        add(TBlocks.FAN_BLOCK.get(),"Slow Fan Block");
        add(TBlocks.FAN_BLOCK_FAST.get(),"Fast Fan Block");
        add(TBlocks.FAN_BLOCK_ULTRASONIC.get(),"Ultrasonic Fan Block");
        add(TBlocks.TECHNO_PILLAR.get(),"Techno Pillar");
        add(TBlocks.TECHNO_CORE.get(),"Techno Core");
        add(TBlocks.NEON_BLOCK.get(),"Neon Block");
        add(TBlocks.ALT_NEON_BLOCK.get(),"Alternative Neon Block");
        add(TBlocks.GRATE.get(),"Grate");
        add(TBlocks.BRICK_SIDEWALK.get(),"Brick Sidewalk");
        add(TBlocks.BRICK_SIDEWALK_HB.get(),"Herringbone Brick Sidewalk");
        add(TBlocks.STORE_FLOORING.get(),"Store Flooring Block");
        // wool
        add(TBlocks.OLD_TEAL_WOOL.get(),"Old Teal Wool");
        addBlockWithDescription(TBlocks.MYSTERIOUS_WOOL.get(),"Mysterious Wool","It's design comes from another dimension");
        add(TBlocks.LOVE_SEAT_WOOL.get(),"Love Seat Wool");
        // decorations
        addBlockWithDescription(TBlocks.LASER_LIGHT.get(),"Laser Light","Displays a highly customizable laser");
        add(TBlocks.HOSPITAL_BED.get(),"Hospital Bed");
        add(TBlocks.ELECTRIC_HOSPITAL_BED.get(),"Electric Hospital Bed");
        addBlockWithDescription(TBlocks.CEILING_FAN.get(),"Ceiling Fan","Right click with an empty hand to toggle on/off, and use wrenches/axes to toggle reversed spinning");
        addBlockWithDescription(TBlocks.TUBE_MAN_DECO.get(),"Tube Man","Right click with an empty hand to fill/empty it, dyes to change the color, and use wrenches/axes to rotate it");
        add(TBlocks.OLD_LEGENDARY_COMPUTER.get(),"Legendary Old Computer");
        add(TBlocks.HOLIDAY_WREATH.get(),"Holiday Wreath");
        add(TBlocks.FALL_WREATH.get(),"Fall Wreath");
        // torches
        add(TBlocks.CLEAR_BULB.get(),"Clear Bulb");
        add(TBlocks.WALL_CLEAR_BULB.get(),"Wall Clear Bulb");
        add(TBlocks.FULL_BULB.get(),"Full Bulb");
        add(TBlocks.WALL_FULL_BULB.get(),"Wall Full Bulb");
        add(TBlocks.CLEAR_LANTERN.get(),"Clear Lantern");
        add(TBlocks.WALL_CLEAR_LANTERN.get(),"Wall Clear Lantern");
        add(TBlocks.FULL_LANTERN.get(),"Full Lantern");
        add(TBlocks.WALL_FULL_LANTERN.get(),"Wall Full Lantern");
        add(TBlocks.RED_PAPER_LANTERN.get(),"Red Paper Lantern");
        add(TBlocks.WALL_RED_PAPER_LANTERN.get(),"Wall Red Paper Lantern");
        add(TBlocks.WHITE_PAPER_LANTERN.get(),"White Paper Lantern");
        add(TBlocks.WALL_WHITE_PAPER_LANTERN.get(),"Wall White Paper Lantern");
        add(TItems.CLEAR_BULB.asItem(),"Clear Bulb");
        add(TItems.FULL_BULB.asItem(),"Full Bulb");
        add(TItems.CLEAR_LANTERN.asItem(),"Clear Lantern");
        add(TItems.FULL_LANTERN.asItem(),"Full Lantern");
        add(TItems.RED_PAPER_LANTERN.asItem(),"Red Paper Lantern");
        add(TItems.WHITE_PAPER_LANTERN.asItem(),"White Paper Lantern");
        // glow blocks
        for(String color : ColorCollection.NAMES.asList()){
            if(color.equals(ColorCollection.NAMES.lightBlue())){
                add("block.thingamajigs." + color + "_glow_block","Light Blue Glow Block");
            }
            else if(color.equals(ColorCollection.NAMES.lightGray())){
                add("block.thingamajigs." + color + "_glow_block","Light Gray Glow Block");
            }
            else{
                add("block.thingamajigs." + color + "_glow_block",color.substring(0,1).toUpperCase() + color.substring(1).replaceAll("_"," ") + " Glow Block");
            }
        }
        // tables
        add(TBlocks.STONE_TABLE.get(),"Stone Table");
        // chairs
        add(TBlocks.STONE_CHAIR.get(),"Stone Chair");
        add(TBlocks.GOLD_CHAIR.get(),"Gold Chair");
        add(TBlocks.QUARTZ_CHAIR.get(),"Quartz Chair");
        add(TBlocks.NETHER_BRICK_CHAIR.get(),"Nether Brick Chair");
        add(TBlocks.PRISMARINE_CHAIR.get(),"Prismarine Chair");
        add(TBlocks.PURPUR_CHAIR.get(),"Purpur Chair");
        add(TBlocks.SCULK_CHAIR.get(),"Sculk Chair");
        add(TBlocks.POOP_CHAIR.get(),"Poop Chair");
        add(TBlocks.DIAMOND_CHAIR.get(),"Diamond Chair");
        add(TBlocks.IRON_CHAIR.get(),"Iron Chair");

        // items
        add(TItems.THINGAMAJIG.get(),"Thingamajig");
        add(TItems.THINGAMAJIG_GLOB.get(),"Thingamajig Glob");
        add(TItems.CUSTOMIZATION_TOOL.get(),"Customization Tool");
        add(TItems.RENDERING_TOOL.get(),"Rendering Tool");
        add(TItems.RANDOMIZE_AND_RESET_TOOL.get(),"Randomize Tool");
        add(TItems.TREE_RESIN.get(),"Tree Resin");
        add(TItems.RUBBER.get(),"Rubber");
        add(TItems.APPLIANCE_COMPONENT.get(),"Appliance Component");
        add(TItems.ARCADE_COMPONENT.get(),"Arcade Component");
        add(TItems.BASE_COMPONENT.get(),"Base Component");
        add(TItems.CAR_WASH_COMPONENT.get(),"Car Wash Component");
        add(TItems.COMPUTER_COMPONENT.get(),"Computer Component");
        add(TItems.FACTORY_COMPONENT.get(),"Factory Component");
        add(TItems.FURNITURE_COMPONENT.get(),"Furniture Component");
        add(TItems.GAME_CONSOLE_COMPONENT.get(),"Game Console Component");
        add(TItems.HEALTH_COMPONENT.get(),"Health Component");
        add(TItems.HOLIDAY_COMPONENT.get(),"Holiday Component");
        add(TItems.HOME_COMPONENT.get(),"Home Component");
        add(TItems.INFRASTRUCTURE_COMPONENT.get(),"Infrastructure Component");
        add(TItems.MINI_COMPONENT.get(),"Miniature Component");
        add(TItems.MISC_COMPONENT.get(),"Miscellaneous Component");
        add(TItems.MUSIC_COMPONENT.get(),"Music Component");
        add(TItems.PHONE_COMPONENT.get(),"Phone Component");
        add(TItems.SAFETY_COMPONENT.get(),"Safety Component");
        add(TItems.SCIENCE_COMPONENT.get(),"Science Component");
        add(TItems.SPORTS_COMPONENT.get(),"Sports Component");
        add(TItems.TECHNOLOGY_COMPONENT.get(),"Technology Component");
        add(TItems.TOY_COMPONENT.get(),"Toy Component");

        // descriptions
        add("item.thingamajigs.customization_tool.desc","Can rotate, translate and scale the Customizable Copying Deco, right click in inventory to change mutation mode");
        add("item.thingamajigs.rendering_tool.desc","Can change the Customizable Copying Deco render type, right click in inventory to change render mode");
        add("item.thingamajigs.randomize_and_reset_tool.desc","Can randomize the translation of the Customizable Copying Deco, right click in inventory to toggle facing rotation ability when resetting");
        add("item.thingamajigs.customization_tool.mode","Mutate Mode: %s");
        add("item.thingamajigs.rendering_tool.mode","Render Mode: %s");
        add("item.thingamajigs.randomize_and_reset_tool.rotate_when_resetting","Rotate When Resetting: %s");

        // categories
        addCategory(Thingamajigs.Category.APPLIANCE,"Appliance","Can craft electronic appliances used in many places");
        addCategory(Thingamajigs.Category.ARCADE,"Arcade","Can craft games and other machines usually seen in arcades");
        addCategory(Thingamajigs.Category.BASE,"Base","Can craft other components");
        addCategory(Thingamajigs.Category.CAR_WASH,"Car Wash","Can craft equipment usually found in car cleaning systems");
        addCategory(Thingamajigs.Category.COMPUTER,"Computer","Can craft electronic devices among other things");
        addCategory(Thingamajigs.Category.FACTORY,"Factory","Can craft things found in factories");
        addCategory(Thingamajigs.Category.FURNITURE,"Furniture","Can craft various types of furnishings");
        addCategory(Thingamajigs.Category.GAME_CONSOLE,"Game Console","Can craft various gaming consoles from many eras");
        addCategory(Thingamajigs.Category.HEALTH,"Health","Can craft hospital tools and other health equipment");
        addCategory(Thingamajigs.Category.HOLIDAY,"Holiday","Can craft certain time-of-year themed elements");
        addCategory(Thingamajigs.Category.HOME,"Home","Can craft things found in the household");
        addCategory(Thingamajigs.Category.INFRASTRUCTURE,"Infrastructure","Can craft structure pieces and other supporting objects");
        addCategory(Thingamajigs.Category.MINI,"Mini","Can craft tiny versions of bigger things");
        addCategory(Thingamajigs.Category.MISCELLANEOUS,"Miscellaneous","Can craft things that don't fit into other categories");
        addCategory(Thingamajigs.Category.MUSIC,"Music","Can craft musical instruments and electronic equipment");
        addCategory(Thingamajigs.Category.PHONE,"Phone","Can craft equipment old and new used in the phone network");
        addCategory(Thingamajigs.Category.SAFETY,"Safety","Can craft warning equipment and other objects");
        addCategory(Thingamajigs.Category.SCIENCE,"Science","Can craft scientific lab and other equipment");
        addCategory(Thingamajigs.Category.SPORTS,"Sports","Can craft fun and competitive sporting equipment");
        addCategory(Thingamajigs.Category.TECHNOLOGY,"Technology","Can craft electronic components and equipment");
        addCategory(Thingamajigs.Category.TOY,"Toy","Can craft plushy, plastic, wooden and other kinds of toys");
    }
}

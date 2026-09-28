package net.rk.thingamajigs;

import com.mojang.logging.LogUtils;

public class Utility{
    private static final Throwable BAD_HEX_COLOR_CODE = new Throwable("bad HEX color String provided as argument");
    public static int hexToInt(String hex){
        // for normal length that a hex code should be
        if(hex.length() >= 10){
            hex = "0x" + hex.substring(4,10);
        }// normal length codes
        else if (hex.length() == 8){
            // perfectly safe
        }// for shorthand hex codes
        else if(hex.length() == 3){
            hex = "0x" + hex.charAt(0) + hex.charAt(0) + hex.charAt(1) + hex.charAt(1) + hex.charAt(2) + hex.charAt(2);
        }
        else{
            LogUtils.getLogger().error(
                    "Hex color doesn't follow any known format! Value given: {}", hex);
            throw new IllegalArgumentException("Hex Colors cannot deviate from the required length of 10 or 3 characters!",BAD_HEX_COLOR_CODE);
        }

        if(!(hex.charAt(0) == '0' && hex.charAt(1) == 'x')){
            LogUtils.getLogger().error("Hex color doesn't follow full format, as such, 0xffffff has been selected as the hex instead.");
            hex = "0xffffff";
        }
        return Integer.decode(hex);
    }
}

package net.rk.thingamajigs;

import com.mojang.logging.LogUtils;
import net.minecraft.util.Mth;

import java.util.Random;

public class Utility{
    private static final Throwable BAD_HEX_COLOR_CODE = new Throwable("bad HEX color String provided as argument");
    public static final String HAS_ITEM = "has_item";

    public static final String cmbAuthorColor = "0x4433C0";
    public static final String bmAuthorColor = "0xE3C85E";

    /**
     * Get the decimal color form of an author name (the author color for 'CMB' is returned from this method)
     * @return The hex-to-integer converted decimal color
     */
    public static int getCMBAuthorColor(){
        return (int)hexToInt(cmbAuthorColor);
    }

    /**
     * Get the decimal color form of an author name (the author color for 'BM' is returned from this method)
     * @return The hex-to-integer converted decimal color
     */
    public static int getBMAuthorColor(){
        return (int)hexToInt(bmAuthorColor);
    }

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

    public static float nextFloatBetweenInclusive(float min, float max) {
        Random random = new Random();
        return random.nextFloat(max - min + 1) + min;
    }

    public static double nextDoubleBetweenInclusive(double min, double max) {
        Random random = new Random();
        return random.nextDouble(max - min + 1) + min;
    }

    public static int nextIntBetweenInclusive(int min, int max) {
        Random random = new Random();
        return random.nextInt(max - min + 1) + min;
    }

    /**
     * Converts degrees (e.g. 45 or 180) to radians (e.g. 0.1 or 1.2)
     * @param degrees The degrees (from -360 to 360 is the preferred use-case)
     * @return The radians result from the conversion
     */
    public static float degreesToRadians(float degrees){
        return (degrees * Mth.PI / 180);
    }

    /**
     * Converts radians to degrees (same as degreesToRadians function but opposite)
     * @param radians The radians to convert to degrees
     * @return The degrees result from the conversion
     */
    public static float radiansToDegrees(float radians){
        return (radians * 180 / Mth.PI);
    }


    /**
     * Converts a value from its old range to a new range (floats)
     * @param value The input float to change its value relative to another range
     * @param oldMin The old range minimum
     * @param oldMax The old range maximum
     * @param newMin The new range minimum
     * @param newMax The new range maximum
     * @return The converted float value
     */
    public static float convertFloatRangeToOther(float value,float oldMin,float oldMax,float newMin,float newMax){
        if(oldMin == oldMax){
            return -1.0f;
        }
        if(newMin == newMax){
            return -1.0f;
        }
        return ((value - oldMin) / (oldMax - oldMin)) * (newMax - newMin) + newMin;
    }

    /**
     * Converts a value from its old range to a new range (integers)
     * @param value The input int to change its value relative to another range
     * @param oldMin The old range minimum
     * @param oldMax The old range maximum
     * @param newMin The new range minimum
     * @param newMax The new range maximum
     * @return The converted int value
     */
    public static int convertIntRangeToOther(int value,int oldMin,int oldMax,int newMin,int newMax){
        if(oldMin == oldMax){
            return -1;
        }
        if(newMin == newMax){
            return -1;
        }
        return ((value - oldMin) / (oldMax - oldMin)) * (newMax - newMin) + newMin;
    }
}

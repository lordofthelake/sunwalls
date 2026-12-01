package io.noemata.sunwalls;

import android.content.Context;
import android.content.SharedPreferences;

final class Prefs {
    static final String[] THEMES = {"ringfall", "tidewater", "meridian", "canopy"};
    static final String[] NAMES = {"Ringfall", "Tidewater", "Meridian", "Canopy"};
    static SharedPreferences get(Context c) { return c.getSharedPreferences("cfg", Context.MODE_PRIVATE); }
    static String theme(Context c) { return get(c).getString("theme", "tidewater"); }
    static double lat(Context c) { return Double.longBitsToDouble(get(c).getLong("lat", Double.doubleToLongBits(Sun.DEFAULT_LAT))); }
    static double lon(Context c) { return Double.longBitsToDouble(get(c).getLong("lon", Double.doubleToLongBits(Sun.DEFAULT_LON))); }
    static boolean autoLocation(Context c) { return get(c).getBoolean("auto", false); }
    static void setLocation(Context c, double lat, double lon) {
        get(c).edit().putLong("lat", Double.doubleToLongBits(lat)).putLong("lon", Double.doubleToLongBits(lon)).apply();
    }
    /** Portrait frames (1800x2400) suit phones and upright tablets; landscape ones (2560x1600, in land/) sideways tablets. */
    static String asset(String theme, int frame, boolean landscape) {
        return String.format("%s%s_%02d.jpg", landscape ? "land/" : "", theme, frame);
    }

    /** Wide surfaces get the landscape set. Near-square surfaces (some tablet launchers) follow the screen orientation. */
    static boolean landscape(Context c, int w, int h) {
        if (w > h * 1.15f) return true;
        if (h > w * 1.15f) return false;
        return c.getResources().getConfiguration().orientation == android.content.res.Configuration.ORIENTATION_LANDSCAPE;
    }
}

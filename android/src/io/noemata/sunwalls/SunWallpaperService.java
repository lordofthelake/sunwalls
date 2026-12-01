package io.noemata.sunwalls;

import android.content.res.Configuration;
import android.service.wallpaper.WallpaperService;

import java.util.ArrayList;
import java.util.List;

public class SunWallpaperService extends WallpaperService {
    private final List<SunEngine> engines = new ArrayList<>();

    @Override public Engine onCreateEngine() {
        SunEngine e = new SunEngine(this);
        engines.add(e);
        return e;
    }

    void engineDestroyed(SunEngine e) { engines.remove(e); }

    @Override public void onConfigurationChanged(Configuration c) {
        super.onConfigurationChanged(c);
        for (SunEngine e : new ArrayList<>(engines)) e.onRotated();
    }
}

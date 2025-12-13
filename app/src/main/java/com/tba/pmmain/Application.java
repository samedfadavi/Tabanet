package com.tba.pmmain;

import com.tba.pm.FontsOverride;


public final class Application extends android.app.Application {




    @Override
    public void onCreate() {
        super.onCreate();

        FontsOverride.setDefaultFont(this, "DEFAULT", "fonts/Dast_Nevis.ttf");
        FontsOverride.setDefaultFont(this, "MONOSPACE", "fonts/Dast_Nevis.ttf");
        FontsOverride.setDefaultFont(this, "SERIF", "fonts/Dast_Nevis.ttf");
        FontsOverride.setDefaultFont(this, "SANS_SERIF", "fonts/Dast_Nevis.ttf");

    }
}
package com.tba.pm;

import retrofit2.Retrofit;

public final class Application extends android.app.Application {
    public IradeTajhiz iradeTajhiz = null;

    public IradeTajhiz getIradeTajhiz() {
        return iradeTajhiz;
    }

    @Override
    public void onCreate() {
        super.onCreate();

        FontsOverride.setDefaultFont(this, "DEFAULT", "fonts/irsans_sans.ttf");
        FontsOverride.setDefaultFont(this, "MONOSPACE", "fonts/irsans_sans.ttf");
        FontsOverride.setDefaultFont(this, "SERIF", "fonts/irsans_sans.ttf");
        FontsOverride.setDefaultFont(this, "SANS_SERIF", "fonts/irsans_sans.ttf");

    }
}
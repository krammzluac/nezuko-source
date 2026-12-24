package com.nezukosamp.game.ui.widgets.nezukomenu;

import v4.d;
import w0.e;

/* JADX INFO: loaded from: classes.dex */
public enum DisplaySubTab {
    GENERAL("General", a6.b.y()),
    CHAT("Chat Window", d.I()),
    VOICE("Voice Chat", q4.a.R());

    private final e icon;
    private final String title;

    DisplaySubTab(String str, e eVar) {
        this.title = str;
        this.icon = eVar;
    }

    public final e getIcon() {
        return this.icon;
    }

    public final String getTitle() {
        return this.title;
    }
}

package com.nezukosamp.game.ui.widgets.nezukomenu;

import i8.d;
import i8.l;
import w0.e;

/* JADX INFO: loaded from: classes.dex */
public enum NezukoSidebarTab {
    DISPLAY("Display", d.B()),
    CONTROL("Control", l.m());

    private final e icon;
    private final String title;

    NezukoSidebarTab(String str, e eVar) {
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

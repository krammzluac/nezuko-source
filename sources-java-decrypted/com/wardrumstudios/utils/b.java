package com.wardrumstudios.utils;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f3589s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ WarMedia f3590t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Context f3591u;

    public /* synthetic */ b(WarMedia warMedia, Context context, int i9) {
        this.f3589s = i9;
        this.f3590t = warMedia;
        this.f3591u = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f3589s;
        Context context = this.f3591u;
        WarMedia warMedia = this.f3590t;
        switch (i9) {
            case 0:
                warMedia.lambda$ShowExitDialog$3(context);
                break;
            default:
                warMedia.lambda$ShowSDErrorDialog$1(context);
                break;
        }
    }
}

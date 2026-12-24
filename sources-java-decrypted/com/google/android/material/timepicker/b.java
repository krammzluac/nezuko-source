package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f3494s;

    public b(ClockFaceView clockFaceView) {
        this.f3494s = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ClockFaceView clockFaceView = this.f3494s;
        if (!clockFaceView.isShown()) {
            return true;
        }
        clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = ((clockFaceView.getHeight() / 2) - clockFaceView.N.f3489v) - clockFaceView.V;
        if (height != clockFaceView.L) {
            clockFaceView.L = height;
            clockFaceView.m();
            int i9 = clockFaceView.L;
            ClockHandView clockHandView = clockFaceView.N;
            clockHandView.D = i9;
            clockHandView.invalidate();
        }
        return true;
    }
}

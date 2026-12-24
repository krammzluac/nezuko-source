package com.google.android.material.timepicker;

import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.nezukosamp.game.R;

/* JADX INFO: loaded from: classes.dex */
public final class c extends r2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f3495d;

    public c(ClockFaceView clockFaceView) {
        this.f3495d = clockFaceView;
    }

    @Override // r2.c
    public final void d(View view, s2.k kVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f7830a;
        AccessibilityNodeInfo accessibilityNodeInfo = kVar.f8467a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        int iIntValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
        if (iIntValue > 0) {
            View view2 = (View) this.f3495d.R.get(iIntValue - 1);
            if (Build.VERSION.SDK_INT >= 22) {
                accessibilityNodeInfo.setTraversalAfter(view2);
            }
        }
        kVar.k(s2.j.a(0, 1, iIntValue, 1, view.isSelected()));
        accessibilityNodeInfo.setClickable(true);
        kVar.b(s2.i.f8449e);
    }

    @Override // r2.c
    public final boolean g(View view, int i9, Bundle bundle) {
        if (i9 != 16) {
            return super.g(view, i9, bundle);
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        ClockFaceView clockFaceView = this.f3495d;
        view.getHitRect(clockFaceView.O);
        float fCenterX = clockFaceView.O.centerX();
        float fCenterY = clockFaceView.O.centerY();
        clockFaceView.N.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
        clockFaceView.N.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
        return true;
    }
}

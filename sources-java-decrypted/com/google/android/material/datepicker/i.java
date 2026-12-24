package com.google.android.material.datepicker;

import android.content.res.Resources;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.nezukosamp.game.R;

/* JADX INFO: loaded from: classes.dex */
public final class i extends r2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f3345e;

    public /* synthetic */ i(m mVar, int i9) {
        this.f3344d = i9;
        this.f3345e = mVar;
    }

    @Override // r2.c
    public final void d(View view, s2.k kVar) {
        Resources resources;
        int i9;
        AccessibilityNodeInfo accessibilityNodeInfo = kVar.f8467a;
        int i10 = this.f3344d;
        View.AccessibilityDelegate accessibilityDelegate = this.f7830a;
        switch (i10) {
            case 0:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                kVar.j(null);
                break;
            case 1:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                kVar.n(false);
                break;
            default:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                m mVar = this.f3345e;
                if (mVar.f3361x0.getVisibility() == 0) {
                    resources = mVar.C().getResources();
                    i9 = R.string.mtrl_picker_toggle_to_year_selection;
                } else {
                    resources = mVar.C().getResources();
                    i9 = R.string.mtrl_picker_toggle_to_day_selection;
                }
                kVar.l(resources.getString(i9));
                break;
        }
    }
}

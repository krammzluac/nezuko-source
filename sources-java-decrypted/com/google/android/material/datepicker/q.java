package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class q<S> extends w {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f3364n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public c f3365o0;

    @Override // androidx.fragment.app.r
    public final void o(Bundle bundle) {
        super.o(bundle);
        if (bundle == null) {
            bundle = this.f1464x;
        }
        this.f3364n0 = bundle.getInt("THEME_RES_ID_KEY");
        a2.a.s(bundle.getParcelable("DATE_SELECTOR_KEY"));
        this.f3365o0 = (c) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.r
    public final View p(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.cloneInContext(new ContextThemeWrapper(e(), this.f3364n0));
        throw null;
    }

    @Override // androidx.fragment.app.r
    public final void v(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.f3364n0);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f3365o0);
    }
}

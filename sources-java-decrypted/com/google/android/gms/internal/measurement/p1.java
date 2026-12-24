package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class p1 extends f1 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ int f3087w = 2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ Object f3088x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ Object f3089y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(g1 g1Var, Activity activity, t0 t0Var) {
        super((h1) g1Var.f2894t, true);
        this.f3088x = activity;
        this.f3089y = t0Var;
        this.z = g1Var;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final void a() {
        Bundle bundle;
        switch (this.f3087w) {
            case 0:
                s0 s0Var = ((h1) this.z).f2916g;
                q4.a.v(s0Var);
                s0Var.getMaxUserProperties((String) this.f3088x, (t0) this.f3089y);
                break;
            case 1:
                if (((Bundle) this.f3088x) != null) {
                    bundle = new Bundle();
                    if (((Bundle) this.f3088x).containsKey("com.google.app_measurement.screen_service")) {
                        Object obj = ((Bundle) this.f3088x).get("com.google.app_measurement.screen_service");
                        if (obj instanceof Bundle) {
                            bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                        }
                    }
                } else {
                    bundle = null;
                }
                s0 s0Var2 = ((h1) ((g1) this.z).f2894t).f2916g;
                q4.a.v(s0Var2);
                s0Var2.onActivityCreated(new r4.b((Activity) this.f3089y), bundle, this.f2869t);
                break;
            default:
                s0 s0Var3 = ((h1) ((g1) this.z).f2894t).f2916g;
                q4.a.v(s0Var3);
                s0Var3.onActivitySaveInstanceState(new r4.b((Activity) this.f3088x), (t0) this.f3089y, this.f2869t);
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final void b() {
        switch (this.f3087w) {
            case 0:
                ((t0) this.f3089y).c(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(g1 g1Var, Bundle bundle, Activity activity) {
        super((h1) g1Var.f2894t, true);
        this.f3088x = bundle;
        this.f3089y = activity;
        this.z = g1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(h1 h1Var, String str, t0 t0Var) {
        super(h1Var, true);
        this.f3088x = str;
        this.f3089y = t0Var;
        this.z = h1Var;
    }
}

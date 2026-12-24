package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class i1 extends f1 {
    public final /* synthetic */ Object A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ int f2951w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ String f2952x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ String f2953y;
    public final /* synthetic */ h1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(h1 h1Var, Activity activity, String str, String str2) {
        super(h1Var, true);
        this.f2951w = 2;
        this.A = activity;
        this.f2952x = str;
        this.f2953y = str2;
        this.z = h1Var;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final void a() {
        switch (this.f2951w) {
            case 0:
                s0 s0Var = this.z.f2916g;
                q4.a.v(s0Var);
                s0Var.getConditionalUserProperties(this.f2952x, this.f2953y, (t0) this.A);
                break;
            case 1:
                s0 s0Var2 = this.z.f2916g;
                q4.a.v(s0Var2);
                s0Var2.clearConditionalUserProperty(this.f2952x, this.f2953y, (Bundle) this.A);
                break;
            default:
                s0 s0Var3 = this.z.f2916g;
                q4.a.v(s0Var3);
                s0Var3.setCurrentScreen(new r4.b((Activity) this.A), this.f2952x, this.f2953y, this.f2868s);
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final void b() {
        switch (this.f2951w) {
            case 0:
                ((t0) this.A).c(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(h1 h1Var, String str, String str2, Object obj, int i9) {
        super(h1Var, true);
        this.f2951w = i9;
        this.f2952x = str;
        this.f2953y = str2;
        this.A = obj;
        this.z = h1Var;
    }
}

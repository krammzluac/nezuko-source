package com.google.android.gms.internal.measurement;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class l1 extends f1 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ int f2999w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ Object f3000x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ h1 f3001y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(h1 h1Var, Object obj, int i9) {
        super(h1Var, true);
        this.f2999w = i9;
        this.f3000x = obj;
        this.f3001y = h1Var;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final void a() {
        switch (this.f2999w) {
            case 0:
                s0 s0Var = this.f3001y.f2916g;
                q4.a.v(s0Var);
                s0Var.endAdUnitExposure((String) this.f3000x, this.f2869t);
                break;
            case 1:
                s0 s0Var2 = this.f3001y.f2916g;
                q4.a.v(s0Var2);
                s0Var2.beginAdUnitExposure((String) this.f3000x, this.f2869t);
                break;
            default:
                s0 s0Var3 = this.f3001y.f2916g;
                q4.a.v(s0Var3);
                s0Var3.setConditionalUserProperty((Bundle) this.f3000x, this.f2868s);
                break;
        }
    }
}

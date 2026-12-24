package com.google.android.gms.internal.measurement;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class q1 extends f1 {
    public final /* synthetic */ h1 C;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ String f3104x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ String f3105y;
    public final /* synthetic */ Bundle z;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Long f3103w = null;
    public final /* synthetic */ boolean A = true;
    public final /* synthetic */ boolean B = true;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(h1 h1Var, String str, String str2, Bundle bundle) {
        super(h1Var, true);
        this.f3104x = str;
        this.f3105y = str2;
        this.z = bundle;
        this.C = h1Var;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final void a() {
        Long l9 = this.f3103w;
        long jLongValue = l9 == null ? this.f2868s : l9.longValue();
        s0 s0Var = this.C.f2916g;
        q4.a.v(s0Var);
        s0Var.logEvent(this.f3104x, this.f3105y, this.z, this.A, this.B, jLongValue);
    }
}

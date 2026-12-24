package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class n1 extends f1 {
    public final /* synthetic */ h1 A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ String f3048w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ String f3049x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ boolean f3050y;
    public final /* synthetic */ t0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(h1 h1Var, String str, String str2, boolean z, t0 t0Var) {
        super(h1Var, true);
        this.f3048w = str;
        this.f3049x = str2;
        this.f3050y = z;
        this.z = t0Var;
        this.A = h1Var;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final void a() {
        s0 s0Var = this.A.f2916g;
        q4.a.v(s0Var);
        s0Var.getUserProperties(this.f3048w, this.f3049x, this.f3050y, this.z);
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final void b() {
        this.z.c(null);
    }
}

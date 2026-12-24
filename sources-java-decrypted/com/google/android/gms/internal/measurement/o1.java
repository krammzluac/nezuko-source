package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class o1 extends f1 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ String f3069w = "Error with data collection. Data lost.";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ Object f3070x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ h1 f3071y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(h1 h1Var, Object obj) {
        super(h1Var, false);
        this.f3070x = obj;
        this.f3071y = h1Var;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final void a() {
        s0 s0Var = this.f3071y.f2916g;
        q4.a.v(s0Var);
        s0Var.logHealthData(5, this.f3069w, new r4.b(this.f3070x), new r4.b(null), new r4.b(null));
    }
}

package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class m1 extends f1 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ int f3024w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ t0 f3025x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ h1 f3026y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(h1 h1Var, t0 t0Var, int i9) {
        super(h1Var, true);
        this.f3024w = i9;
        this.f3025x = t0Var;
        this.f3026y = h1Var;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final void a() {
        switch (this.f3024w) {
            case 0:
                s0 s0Var = this.f3026y.f2916g;
                q4.a.v(s0Var);
                s0Var.getCachedAppInstanceId(this.f3025x);
                break;
            case 1:
                s0 s0Var2 = this.f3026y.f2916g;
                q4.a.v(s0Var2);
                s0Var2.getGmpAppId(this.f3025x);
                break;
            case 2:
                s0 s0Var3 = this.f3026y.f2916g;
                q4.a.v(s0Var3);
                s0Var3.getCurrentScreenName(this.f3025x);
                break;
            case 3:
                s0 s0Var4 = this.f3026y.f2916g;
                q4.a.v(s0Var4);
                s0Var4.generateEventId(this.f3025x);
                break;
            default:
                s0 s0Var5 = this.f3026y.f2916g;
                q4.a.v(s0Var5);
                s0Var5.getCurrentScreenClass(this.f3025x);
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final void b() {
        int i9 = this.f3024w;
        t0 t0Var = this.f3025x;
        switch (i9) {
            case 0:
                t0Var.c(null);
                break;
            case 1:
                t0Var.c(null);
                break;
            case 2:
                t0Var.c(null);
                break;
            case 3:
                t0Var.c(null);
                break;
            default:
                t0Var.c(null);
                break;
        }
    }
}

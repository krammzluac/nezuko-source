package p0;

import s0.b0;
import s0.d0;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class i extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ float f7011s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ d0 f7012t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ boolean f7013u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ long f7014v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ long f7015w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(float f9, d0 d0Var, boolean z, long j5, long j9) {
        super(1);
        this.f7011s = f9;
        this.f7012t = d0Var;
        this.f7013u = z;
        this.f7014v = j5;
        this.f7015w = j9;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        b0 b0Var = (b0) obj;
        v4.d.m(b0Var, "$this$graphicsLayer");
        b0Var.f8364x = b0Var.I.getDensity() * this.f7011s;
        d0 d0Var = this.f7012t;
        v4.d.m(d0Var, "<set-?>");
        b0Var.F = d0Var;
        b0Var.G = this.f7013u;
        b0Var.f8365y = this.f7014v;
        b0Var.z = this.f7015w;
        return l.f10897a;
    }
}

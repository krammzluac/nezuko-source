package r;

/* JADX INFO: loaded from: classes.dex */
public final class r extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ boolean f7697s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ s0.n f7698t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ long f7699u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ float f7700v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ float f7701w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ long f7702x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ long f7703y;
    public final /* synthetic */ u0.k z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(boolean z, s0.n nVar, long j5, float f9, float f10, long j9, long j10, u0.k kVar) {
        super(1);
        this.f7697s = z;
        this.f7698t = nVar;
        this.f7699u = j5;
        this.f7700v = f9;
        this.f7701w = f10;
        this.f7702x = j9;
        this.f7703y = j10;
        this.z = kVar;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        g1.k0 k0Var = (g1.k0) obj;
        v4.d.m(k0Var, "$this$onDrawWithContent");
        k0Var.b();
        if (this.f7697s) {
            u0.f.f(k0Var, this.f7698t, 0L, 0L, this.f7699u, null, 246);
        } else {
            long j5 = this.f7699u;
            float fB = r0.a.b(j5);
            float f9 = this.f7700v;
            if (fB < f9) {
                float f10 = this.f7701w;
                u0.c cVar = k0Var.f4532s;
                float fD = r0.f.d(cVar.d());
                float f11 = this.f7701w;
                float f12 = fD - f11;
                float fB2 = r0.f.b(cVar.d()) - f11;
                s0.n nVar = this.f7698t;
                long j9 = this.f7699u;
                u0.b bVar = cVar.f8943t;
                long jB = bVar.b();
                bVar.a().e();
                bVar.f8940a.f8946a.a().n(f10, f10, f12, fB2, 0);
                u0.f.f(k0Var, nVar, 0L, 0L, j9, null, 246);
                bVar.a().a();
                bVar.c(jB);
            } else {
                u0.f.f(k0Var, this.f7698t, this.f7702x, this.f7703y, s7.z.J(f9, j5), this.z, 208);
            }
        }
        return y6.l.f10897a;
    }
}

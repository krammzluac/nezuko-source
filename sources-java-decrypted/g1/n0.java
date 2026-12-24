package g1;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends j7.i implements i7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ i7.c f4555s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ p0 f4556t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ long f4557u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ float f4558v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(i7.c cVar, p0 p0Var, long j5, float f9) {
        super(0);
        this.f4555s = cVar;
        this.f4556t = p0Var;
        this.f4557u = j5;
        this.f4558v = f9;
    }

    @Override // i7.a
    public final Object invoke() {
        long j5 = this.f4557u;
        float f9 = this.f4558v;
        i7.c cVar = this.f4555s;
        p0 p0Var = this.f4556t;
        if (cVar == null) {
            e1.h0.b(p0Var.a(), j5, f9);
        } else {
            e1.h0.f(p0Var.a(), j5, f9, cVar);
        }
        return y6.l.f10897a;
    }
}

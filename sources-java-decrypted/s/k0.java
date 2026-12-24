package s;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends j7.i implements i7.f {
    public final /* synthetic */ boolean A;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ t.m f8143s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ i7.a f8144t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ i7.c f8145u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ i7.f f8146v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ i7.f f8147w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ a1 f8148x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ r0 f8149y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(r0 r0Var, a1 a1Var, t.m mVar, i7.a aVar, i7.f fVar, i7.f fVar2, boolean z, boolean z8) {
        super(3);
        k1 k1Var = k1.f8150s;
        this.f8143s = mVar;
        this.f8144t = aVar;
        this.f8145u = k1Var;
        this.f8146v = fVar;
        this.f8147w = fVar2;
        this.f8148x = a1Var;
        this.f8149y = r0Var;
        this.z = z;
        this.A = z8;
    }

    @Override // i7.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj3).intValue();
        v4.d.m((n0.o) obj, "$this$composed");
        c0.d0 d0Var = (c0.d0) ((c0.m) obj2);
        d0Var.U(597193710);
        d0Var.U(-492369756);
        Object objA = d0Var.A();
        s5.e eVar = c0.l.f2533s;
        if (objA == eVar) {
            objA = c0.e0.z(null, c0.v2.f2645a);
            d0Var.e0(objA);
        }
        d0Var.q(false);
        c0.j1 j1Var = (c0.j1) objA;
        d0Var.U(511388516);
        boolean zE = d0Var.e(j1Var);
        t.m mVar = this.f8143s;
        boolean zE2 = zE | d0Var.e(mVar);
        Object objA2 = d0Var.A();
        if (zE2 || objA2 == eVar) {
            objA2 = new r.r0(j1Var, mVar, 2);
            d0Var.e0(objA2);
        }
        d0Var.q(false);
        c0.e0.b(mVar, (i7.c) objA2, d0Var);
        d0Var.U(-492369756);
        Object objA3 = d0Var.A();
        if (objA3 == eVar) {
            objA3 = s7.z.b(Integer.MAX_VALUE, null, 6);
            d0Var.e0(objA3);
        }
        d0Var.q(false);
        u7.g gVar = (u7.g) objA3;
        c0.j1 j1VarC = c0.e0.C(this.f8144t, d0Var);
        c0.j1 j1VarC2 = c0.e0.C(this.f8145u, d0Var);
        c0.j1 j1VarC3 = c0.e0.C(new a0(this.f8146v, this.f8147w, j1Var, mVar), d0Var);
        a1 a1Var = this.f8148x;
        c0.e0.c(a1Var, new g0(gVar, a1Var, j1VarC3, this.f8149y, null), d0Var);
        n0.l lVar = n0.l.f6638s;
        Object[] objArr = {this.f8149y, Boolean.valueOf(this.z), Boolean.valueOf(this.A)};
        j0 j0Var = new j0(this.z, j1VarC2, j1VarC, this.f8149y, gVar, this.A, null);
        b1.i iVar = b1.h0.f2198a;
        n0.o oVarM = j7.h.m(lVar, androidx.compose.ui.platform.t.M, new r.p1(objArr, 6, j0Var));
        d0Var.q(false);
        return oVarM;
    }
}

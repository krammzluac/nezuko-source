package r;

/* JADX INFO: loaded from: classes.dex */
public final class m extends j7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ float f7662s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ s0.d0 f7663t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ s0.n f7664u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(float f9, s0.n nVar, s0.d0 d0Var) {
        super(3);
        this.f7662s = f9;
        this.f7663t = d0Var;
        this.f7664u = nVar;
    }

    @Override // i7.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        n0.o oVar = (n0.o) obj;
        ((Number) obj3).intValue();
        v4.d.m(oVar, "$this$composed");
        c0.d0 d0Var = (c0.d0) ((c0.m) obj2);
        d0Var.U(-1498088849);
        d0Var.U(-492369756);
        Object objA = d0Var.A();
        if (objA == c0.l.f2533s) {
            objA = new g1.o1();
            d0Var.e0(objA);
        }
        d0Var.q(false);
        n0.o oVarC = oVar.c(j7.h.m(n0.l.f6638s, androidx.compose.ui.platform.t.M, new b1(new l(this.f7662s, this.f7663t, (g1.o1) objA, this.f7664u), 1)));
        d0Var.q(false);
        return oVarC;
    }
}

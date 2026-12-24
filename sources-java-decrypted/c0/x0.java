package c0;

/* JADX INFO: loaded from: classes.dex */
public final class x0 extends s1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o2 f2656b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(o2 o2Var, i7.a aVar) {
        super(aVar);
        v4.d.m(o2Var, "policy");
        v4.d.m(aVar, "defaultFactory");
        this.f2656b = o2Var;
    }

    @Override // c0.l0
    public final s2 a(Object obj, m mVar) {
        d0 d0Var = (d0) mVar;
        d0Var.U(-84026900);
        d0Var.U(-492369756);
        Object objA = d0Var.A();
        if (objA == l.f2533s) {
            objA = e0.z(obj, this.f2656b);
            d0Var.e0(objA);
        }
        d0Var.q(false);
        j1 j1Var = (j1) objA;
        ((n2) j1Var).a(obj);
        d0Var.q(false);
        return j1Var;
    }
}

package s7;

/* JADX INFO: loaded from: classes.dex */
public final class d1 extends b1 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final g1 f8605w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final e1 f8606x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final l f8607y;
    public final Object z;

    public d1(g1 g1Var, e1 e1Var, l lVar, Object obj) {
        this.f8605w = g1Var;
        this.f8606x = e1Var;
        this.f8607y = lVar;
        this.z = obj;
    }

    @Override // i7.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        l((Throwable) obj);
        return y6.l.f10897a;
    }

    @Override // s7.b1
    public final void l(Throwable th) {
        g1 g1Var = this.f8605w;
        g1Var.getClass();
        l lVarV = g1.V(this.f8607y);
        e1 e1Var = this.f8606x;
        Object obj = this.z;
        if (lVarV != null) {
            while (v4.d.O(lVarV.f8635w, false, new d1(g1Var, e1Var, lVarV, obj), 1) == k1.f8634s) {
                lVarV = g1.V(lVarV);
                if (lVarV == null) {
                }
            }
            return;
        }
        g1Var.o(g1Var.D(e1Var, obj));
    }
}

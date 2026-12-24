package s7;

/* JADX INFO: loaded from: classes.dex */
public final class t1 extends x7.u {
    private volatile boolean threadLocalIsSet;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ThreadLocal f8666w;

    /* JADX WARN: Illegal instructions before constructor call */
    public t1(c7.e eVar, c7.j jVar) {
        u1 u1Var = u1.f8668s;
        super(eVar, jVar.f(u1Var) == null ? jVar.H(u1Var) : jVar);
        this.f8666w = new ThreadLocal();
        if (eVar.getContext().f(c7.f.f2742s) instanceof u) {
            return;
        }
        Object objE = x7.a.e(jVar, null);
        x7.a.b(jVar, objE);
        h0(jVar, objE);
    }

    public final boolean g0() {
        boolean z = this.threadLocalIsSet && this.f8666w.get() == null;
        this.f8666w.remove();
        return !z;
    }

    public final void h0(c7.j jVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f8666w.set(new y6.e(jVar, obj));
    }

    @Override // x7.u, s7.g1
    public final void p(Object obj) {
        if (this.threadLocalIsSet) {
            y6.e eVar = (y6.e) this.f8666w.get();
            if (eVar != null) {
                x7.a.b((c7.j) eVar.f10885s, eVar.f10886t);
            }
            this.f8666w.remove();
        }
        Object objQ = j7.v.q(obj);
        c7.e eVar2 = this.f10675v;
        c7.j context = eVar2.getContext();
        Object objE = x7.a.e(context, null);
        t1 t1VarW0 = objE != x7.a.f10639f ? v4.d.w0(eVar2, context, objE) : null;
        try {
            this.f10675v.resumeWith(objQ);
        } finally {
            if (t1VarW0 == null || t1VarW0.g0()) {
                x7.a.b(context, objE);
            }
        }
    }
}

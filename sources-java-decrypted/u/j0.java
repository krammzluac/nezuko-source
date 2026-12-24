package u;

/* JADX INFO: loaded from: classes.dex */
public abstract class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f8885a;

    static {
        c cVar = h.f8865a;
        f8885a = q4.a.u0(1, t.f8926u, 0, new y(n0.a.f6626x));
    }

    public static final e1.v a(d dVar, n0.f fVar, c0.m mVar) {
        e1.v vVar;
        v4.d.m(dVar, "horizontalArrangement");
        c0.d0 d0Var = (c0.d0) mVar;
        d0Var.U(-837807694);
        if (v4.d.c(dVar, h.f8865a) && v4.d.c(fVar, n0.a.f6626x)) {
            vVar = f8885a;
        } else {
            d0Var.U(511388516);
            boolean zE = d0Var.e(dVar) | d0Var.e(fVar);
            Object objA = d0Var.A();
            if (zE || objA == c0.l.f2533s) {
                objA = q4.a.u0(1, new u(1, dVar), dVar.a(), new y(fVar));
                d0Var.e0(objA);
            }
            d0Var.q(false);
            vVar = (e1.v) objA;
        }
        d0Var.q(false);
        return vVar;
    }
}

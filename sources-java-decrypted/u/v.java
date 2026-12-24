package u;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f8930a;

    static {
        c cVar = h.f8865a;
        f8930a = q4.a.u0(2, t.f8925t, 0, new y());
    }

    public static final e1.v a(f fVar, c0.m mVar) {
        e1.v vVar;
        n0.e eVar = n0.a.z;
        c0.d0 d0Var = (c0.d0) mVar;
        d0Var.U(1089876336);
        int i9 = 0;
        if (v4.d.c(fVar, h.f8866b) && v4.d.c(eVar, eVar)) {
            vVar = f8930a;
        } else {
            d0Var.U(511388516);
            boolean zE = d0Var.e(eVar) | d0Var.e(fVar);
            Object objA = d0Var.A();
            if (zE || objA == c0.l.f2533s) {
                objA = q4.a.u0(2, new u(i9, fVar), fVar.a(), new y());
                d0Var.e0(objA);
            }
            d0Var.q(false);
            vVar = (e1.v) objA;
        }
        d0Var.q(false);
        return vVar;
    }
}

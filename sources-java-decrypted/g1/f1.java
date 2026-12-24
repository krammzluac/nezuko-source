package g1;

/* JADX INFO: loaded from: classes.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0.h f4495a;

    public f1() {
        d0.h hVar = new d0.h();
        hVar.f3807s = new i0[16];
        hVar.f3809u = 0;
        this.f4495a = hVar;
    }

    public static void a(i0 i0Var) {
        p0 p0Var = i0Var.Q;
        if (p0Var.f4564b == 5 && !p0Var.f4566d && !p0Var.f4565c && i0Var.K) {
            n0.n nVar = i0Var.P.f4611e;
            if ((nVar.f6641u & 256) != 0) {
                while (nVar != null) {
                    if ((nVar.f6640t & 256) != 0 && (nVar instanceof p)) {
                        p pVar = (p) nVar;
                        c1 c1VarP = h.p(pVar, 256);
                        n0.m mVar = ((e) pVar).C;
                        v4.d.k(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
                        ((e1.z) mVar).q(c1VarP);
                    }
                    if ((nVar.f6641u & 256) == 0) {
                        break;
                    } else {
                        nVar = nVar.f6643w;
                    }
                }
            }
        }
        int i9 = 0;
        i0Var.W = false;
        d0.h hVarM = i0Var.m();
        int i10 = hVarM.f3809u;
        if (i10 > 0) {
            Object[] objArr = hVarM.f3807s;
            do {
                a((i0) objArr[i9]);
                i9++;
            } while (i9 < i10);
        }
    }
}

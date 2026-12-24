package a0;

import c0.e0;
import c0.j1;
import q.f1;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f1 f100a = new f1(15, 0, q.y.f7328b);

    public static final e a(float f9, c0.m mVar, int i9, int i10) {
        c0.d0 d0Var = (c0.d0) mVar;
        d0Var.U(1635163520);
        boolean z = (i10 & 1) != 0;
        if ((i10 & 2) != 0) {
            f9 = Float.NaN;
        }
        j1 j1VarC = e0.C(new s0.r((i10 & 4) != 0 ? s0.r.f8402g : 0L), d0Var);
        Boolean boolValueOf = Boolean.valueOf(z);
        w1.d dVar = new w1.d(f9);
        d0Var.U(511388516);
        boolean zE = d0Var.e(boolValueOf) | d0Var.e(dVar);
        Object objA = d0Var.A();
        if (zE || objA == c0.l.f2533s) {
            objA = new e(z, f9, j1VarC);
            d0Var.e0(objA);
        }
        d0Var.q(false);
        e eVar = (e) objA;
        d0Var.q(false);
        return eVar;
    }
}

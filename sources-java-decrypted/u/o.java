package u;

import androidx.compose.ui.platform.f1;
import androidx.compose.ui.platform.h2;
import c0.u1;
import r.y1;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f8911a = new n(n0.a.f6621s, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f8912b = k.f8886a;

    public static final void a(n0.o oVar, c0.m mVar, int i9) {
        int i10;
        v4.d.m(oVar, "modifier");
        c0.d0 d0Var = (c0.d0) mVar;
        d0Var.V(-211209833);
        if ((i9 & 14) == 0) {
            i10 = (d0Var.e(oVar) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        int i11 = 0;
        if ((i10 & 11) == 2 && d0Var.x()) {
            d0Var.P();
        } else {
            d0Var.U(-1323940314);
            w1.b bVar = (w1.b) d0Var.k(f1.f973e);
            w1.i iVar = (w1.i) d0Var.k(f1.f979k);
            h2 h2Var = (h2) d0Var.k(f1.f984p);
            g1.m.f4551k.getClass();
            g1.k kVar = g1.l.f4535b;
            j0.b bVarG = androidx.compose.ui.layout.a.g(oVar);
            int i12 = (((((i10 << 3) & 112) | 384) << 9) & 7168) | 6;
            if (!(d0Var.f2429a instanceof c0.e)) {
                c0.e0.w();
                throw null;
            }
            d0Var.W();
            if (d0Var.L) {
                d0Var.l(kVar);
            } else {
                d0Var.g0();
            }
            d0Var.f2452x = false;
            c0.e0.G(d0Var, f8912b, g1.l.f4538e);
            c0.e0.G(d0Var, bVar, g1.l.f4537d);
            c0.e0.G(d0Var, iVar, g1.l.f4539f);
            y1.l((i12 >> 3) & 112, bVarG, y1.h(d0Var, h2Var, g1.l.f4540g, d0Var), d0Var, 2058660585);
            d0Var.q(false);
            d0Var.q(true);
            d0Var.q(false);
        }
        u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new i(i9, i11, oVar);
    }

    public static final e1.v b(n0.d dVar, boolean z, c0.m mVar) {
        e1.v vVar;
        v4.d.m(dVar, "alignment");
        c0.d0 d0Var = (c0.d0) mVar;
        d0Var.U(56522820);
        if (!v4.d.c(dVar, n0.a.f6621s) || z) {
            Boolean boolValueOf = Boolean.valueOf(z);
            d0Var.U(511388516);
            boolean zE = d0Var.e(boolValueOf) | d0Var.e(dVar);
            Object objA = d0Var.A();
            if (zE || objA == c0.l.f2533s) {
                objA = new n(dVar, z);
                d0Var.e0(objA);
            }
            d0Var.q(false);
            vVar = (e1.v) objA;
        } else {
            vVar = f8911a;
        }
        d0Var.q(false);
        return vVar;
    }
}

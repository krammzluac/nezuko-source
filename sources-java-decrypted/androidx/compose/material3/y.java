package androidx.compose.material3;

import androidx.compose.ui.platform.f1;
import androidx.compose.ui.platform.h2;
import b1.h0;
import c0.g2;
import c0.t2;

/* JADX INFO: loaded from: classes.dex */
public final class y extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ n0.o f828s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ s0.d0 f829t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ long f830u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ float f831v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ int f832w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ r.s f833x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ float f834y;
    public final /* synthetic */ i7.e z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(n0.o oVar, s0.d0 d0Var, long j5, float f9, int i9, r.s sVar, float f10, j0.b bVar) {
        super(2);
        this.f828s = oVar;
        this.f829t = d0Var;
        this.f830u = j5;
        this.f831v = f9;
        this.f832w = i9;
        this.f833x = sVar;
        this.f834y = f10;
        this.z = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003b  */
    /* JADX WARN: Code duplicated, block: B:13:0x005d  */
    /* JADX WARN: Code duplicated, block: B:16:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:18:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:19:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:22:0x011a  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        c0.d0 d0Var;
        t2 t2Var;
        long jB;
        long jB2;
        s0.d0 d0Var2;
        n0.o oVarM;
        r.s sVar;
        e1.v vVarB;
        w1.b bVar;
        w1.i iVar;
        h2 h2Var;
        g1.k kVar;
        j0.b bVarG;
        c0.m mVar = (c0.m) obj;
        int iIntValue = ((Number) obj2).intValue() & 11;
        y6.l lVar = y6.l.f10897a;
        if (iIntValue == 2) {
            c0.d0 d0Var3 = (c0.d0) mVar;
            if (d0Var3.x()) {
                d0Var3.P();
            } else {
                d0Var = (c0.d0) mVar;
                d0Var.U(-2079918090);
                t2Var = e.f773a;
                jB = ((c) d0Var.k(t2Var)).b();
                jB2 = this.f830u;
                if (s0.r.c(jB2, jB)) {
                    jB2 = e.b((c) d0Var.k(t2Var), this.f831v);
                }
                d0Var.q(false);
                n0.o oVar = this.f828s;
                float f9 = this.f834y;
                d0Var2 = this.f829t;
                n0.o oVarE = androidx.compose.ui.draw.a.e(oVar, f9, d0Var2, 24);
                oVarM = n0.l.f6638s;
                sVar = this.f833x;
                if (sVar != null) {
                    v4.d.m(d0Var2, "shape");
                    s0.n nVar = sVar.f7709b;
                    v4.d.m(nVar, "brush");
                    oVarM = j7.h.m(oVarM, androidx.compose.ui.platform.t.M, new r.m(sVar.f7708a, nVar, d0Var2));
                }
                n0.o oVarA = h0.a(q4.a.v0(androidx.compose.ui.draw.a.b(j7.h.l(oVarE.c(oVarM), jB2, d0Var2), d0Var2), false, w.f827s), lVar, new x(2, null));
                d0Var.U(733328855);
                vVarB = u.o.b(n0.a.f6621s, true, mVar);
                d0Var.U(-1323940314);
                bVar = (w1.b) d0Var.k(f1.f973e);
                iVar = (w1.i) d0Var.k(f1.f979k);
                h2Var = (h2) d0Var.k(f1.f984p);
                g1.m.f4551k.getClass();
                kVar = g1.l.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVarA);
                if (d0Var.f2429a instanceof c0.e) {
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
                c0.e0.G(mVar, vVarB, g1.l.f4538e);
                c0.e0.G(mVar, bVar, g1.l.f4537d);
                c0.e0.G(mVar, iVar, g1.l.f4539f);
                c0.e0.G(mVar, h2Var, g1.l.f4540g);
                d0Var.p();
                bVarG.invoke(new g2(mVar), mVar, 0);
                d0Var.U(2058660585);
                this.z.invoke(mVar, Integer.valueOf((this.f832w >> 21) & 14));
                a2.a.t(d0Var, false, true, false, false);
            }
        } else {
            d0Var = (c0.d0) mVar;
            d0Var.U(-2079918090);
            t2Var = e.f773a;
            jB = ((c) d0Var.k(t2Var)).b();
            jB2 = this.f830u;
            if (s0.r.c(jB2, jB)) {
                jB2 = e.b((c) d0Var.k(t2Var), this.f831v);
            }
            d0Var.q(false);
            n0.o oVar2 = this.f828s;
            float f10 = this.f834y;
            d0Var2 = this.f829t;
            n0.o oVarE2 = androidx.compose.ui.draw.a.e(oVar2, f10, d0Var2, 24);
            oVarM = n0.l.f6638s;
            sVar = this.f833x;
            if (sVar != null) {
                v4.d.m(d0Var2, "shape");
                s0.n nVar2 = sVar.f7709b;
                v4.d.m(nVar2, "brush");
                oVarM = j7.h.m(oVarM, androidx.compose.ui.platform.t.M, new r.m(sVar.f7708a, nVar2, d0Var2));
            }
            n0.o oVarA2 = h0.a(q4.a.v0(androidx.compose.ui.draw.a.b(j7.h.l(oVarE2.c(oVarM), jB2, d0Var2), d0Var2), false, w.f827s), lVar, new x(2, null));
            d0Var.U(733328855);
            vVarB = u.o.b(n0.a.f6621s, true, mVar);
            d0Var.U(-1323940314);
            bVar = (w1.b) d0Var.k(f1.f973e);
            iVar = (w1.i) d0Var.k(f1.f979k);
            h2Var = (h2) d0Var.k(f1.f984p);
            g1.m.f4551k.getClass();
            kVar = g1.l.f4535b;
            bVarG = androidx.compose.ui.layout.a.g(oVarA2);
            if (d0Var.f2429a instanceof c0.e) {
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
            c0.e0.G(mVar, vVarB, g1.l.f4538e);
            c0.e0.G(mVar, bVar, g1.l.f4537d);
            c0.e0.G(mVar, iVar, g1.l.f4539f);
            c0.e0.G(mVar, h2Var, g1.l.f4540g);
            d0Var.p();
            bVarG.invoke(new g2(mVar), mVar, 0);
            d0Var.U(2058660585);
            this.z.invoke(mVar, Integer.valueOf((this.f832w >> 21) & 14));
            a2.a.t(d0Var, false, true, false, false);
        }
        return lVar;
    }
}

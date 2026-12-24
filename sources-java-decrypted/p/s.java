package p;

import androidx.compose.ui.platform.f1;
import androidx.compose.ui.platform.h2;
import c0.g2;
import q.c1;
import q.g1;
import q.h1;
import q.y0;

/* JADX INFO: loaded from: classes.dex */
public final class s extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6967s = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f6968t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f6969u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f6970v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Object f6971w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ Object f6972x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(j0.b bVar, Object obj, Object obj2, Object obj3, int i9) {
        super(2);
        this.f6970v = bVar;
        this.f6968t = obj;
        this.f6971w = obj2;
        this.f6972x = obj3;
        this.f6969u = i9;
    }

    @Override // i7.e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f6967s) {
            case 0:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                break;
        }
        return lVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(c1 c1Var, int i9, q.z zVar, Object obj, i7.f fVar) {
        super(2);
        this.f6970v = c1Var;
        this.f6969u = i9;
        this.f6971w = zVar;
        this.f6968t = obj;
        this.f6972x = fVar;
    }

    public final void invoke(c0.m mVar, int i9) {
        int i10 = this.f6967s;
        int i11 = this.f6969u;
        Object obj = this.f6970v;
        switch (i10) {
            case 0:
                if ((i9 & 11) == 2) {
                    c0.d0 d0Var = (c0.d0) mVar;
                    if (d0Var.x()) {
                        d0Var.P();
                        return;
                    }
                }
                c1 c1Var = (c1) obj;
                int i12 = 0;
                r rVar = new r(i12, (q.z) this.f6971w);
                int i13 = i11 & 14;
                c0.d0 d0Var2 = (c0.d0) mVar;
                d0Var2.U(-1338768149);
                g1 g1Var = h1.f7191a;
                int i14 = i13 << 3;
                int i15 = i13 | (i14 & 896) | (i14 & 7168) | (i14 & 57344);
                d0Var2.U(-142660079);
                Object objB = c1Var.b();
                d0Var2.U(-438678252);
                Object obj2 = this.f6968t;
                float f9 = v4.d.c(objB, obj2) ? 1.0f : 0.0f;
                d0Var2.q(false);
                Float fValueOf = Float.valueOf(f9);
                Object value = c1Var.f7139c.getValue();
                d0Var2.U(-438678252);
                float f10 = v4.d.c(value, obj2) ? 1.0f : 0.0f;
                d0Var2.q(false);
                y0 y0VarQ = i8.d.q(c1Var, fValueOf, Float.valueOf(f10), (q.z) rVar.invoke(c1Var.c(), mVar, Integer.valueOf((i15 >> 3) & 112)), g1Var, "FloatAnimation", mVar);
                d0Var2.q(false);
                d0Var2.q(false);
                n0.l lVar = n0.l.f6638s;
                d0Var2.U(1157296644);
                boolean zE = d0Var2.e(y0VarQ);
                Object objA = d0Var2.A();
                if (zE || objA == c0.l.f2533s) {
                    objA = new q(y0VarQ, i12);
                    d0Var2.e0(objA);
                }
                d0Var2.q(false);
                n0.o oVarG = androidx.compose.ui.graphics.a.g(lVar, (i7.c) objA);
                i7.f fVar = (i7.f) this.f6972x;
                d0Var2.U(733328855);
                e1.v vVarB = u.o.b(n0.a.f6621s, false, mVar);
                d0Var2.U(-1323940314);
                w1.b bVar = (w1.b) d0Var2.k(f1.f973e);
                w1.i iVar = (w1.i) d0Var2.k(f1.f979k);
                h2 h2Var = (h2) d0Var2.k(f1.f984p);
                g1.m.f4551k.getClass();
                g1.k kVar = g1.l.f4535b;
                j0.b bVarG = androidx.compose.ui.layout.a.g(oVarG);
                if (d0Var2.f2429a instanceof c0.e) {
                    d0Var2.W();
                    if (d0Var2.L) {
                        d0Var2.l(kVar);
                    } else {
                        d0Var2.g0();
                    }
                    d0Var2.f2452x = false;
                    c0.e0.G(mVar, vVarB, g1.l.f4538e);
                    c0.e0.G(mVar, bVar, g1.l.f4537d);
                    c0.e0.G(mVar, iVar, g1.l.f4539f);
                    c0.e0.G(mVar, h2Var, g1.l.f4540g);
                    d0Var2.p();
                    bVarG.invoke(new g2(mVar), mVar, 0);
                    d0Var2.U(2058660585);
                    d0Var2.U(-2137368960);
                    fVar.invoke(obj2, mVar, Integer.valueOf((i11 >> 9) & 112));
                    a2.a.t(d0Var2, false, false, true, false);
                    d0Var2.q(false);
                    return;
                }
                c0.e0.w();
                throw null;
            default:
                v4.d.m(mVar, "nc");
                ((j0.b) obj).c(this.f6968t, this.f6971w, this.f6972x, mVar, i11 | 1);
                return;
        }
    }
}

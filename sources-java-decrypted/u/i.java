package u;

import androidx.compose.ui.platform.e1;
import androidx.compose.ui.platform.f1;
import androidx.compose.ui.platform.h2;
import c0.g2;

/* JADX INFO: loaded from: classes.dex */
public final class i extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8875s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f8876t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f8877u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(int i9, int i10, Object obj) {
        super(2);
        this.f8875s = i10;
        this.f8877u = obj;
        this.f8876t = i9;
    }

    @Override // i7.e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f8875s) {
            case 0:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                break;
            case 1:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                break;
        }
        return lVar;
    }

    public final void invoke(c0.m mVar, int i9) {
        int i10 = this.f8875s;
        int i11 = this.f8876t;
        Object obj = this.f8877u;
        switch (i10) {
            case 0:
                o.a((n0.o) obj, mVar, i11 | 1);
                return;
            case 1:
                if ((i9 & 11) == 2) {
                    c0.d0 d0Var = (c0.d0) mVar;
                    if (d0Var.x()) {
                        d0Var.P();
                        return;
                    }
                }
                i7.f fVar = (i7.f) obj;
                int i12 = (i11 >> 6) & 7168;
                c0.d0 d0Var2 = (c0.d0) mVar;
                d0Var2.U(-483455358);
                n0.l lVar = n0.l.f6638s;
                e1.v vVarA = v.a(h.f8866b, mVar);
                d0Var2.U(-1323940314);
                w1.b bVar = (w1.b) d0Var2.k(f1.f973e);
                w1.i iVar = (w1.i) d0Var2.k(f1.f979k);
                h2 h2Var = (h2) d0Var2.k(f1.f984p);
                g1.m.f4551k.getClass();
                g1.k kVar = g1.l.f4535b;
                j0.b bVarG = androidx.compose.ui.layout.a.g(lVar);
                int i13 = ((((i12 << 3) & 112) << 9) & 7168) | 6;
                if (d0Var2.f2429a instanceof c0.e) {
                    d0Var2.W();
                    if (d0Var2.L) {
                        d0Var2.l(kVar);
                    } else {
                        d0Var2.g0();
                    }
                    d0Var2.f2452x = false;
                    c0.e0.G(mVar, vVarA, g1.l.f4538e);
                    c0.e0.G(mVar, bVar, g1.l.f4537d);
                    c0.e0.G(mVar, iVar, g1.l.f4539f);
                    c0.e0.G(mVar, h2Var, g1.l.f4540g);
                    d0Var2.p();
                    bVarG.invoke(new g2(mVar), mVar, Integer.valueOf((i13 >> 3) & 112));
                    d0Var2.U(2058660585);
                    fVar.invoke(x.f8931a, mVar, Integer.valueOf(((i12 >> 6) & 112) | 6));
                    a2.a.t(d0Var2, false, true, false, false);
                    return;
                }
                c0.e0.w();
                throw null;
            default:
                ((e1) obj).a(mVar, c0.e0.H(i11 | 1));
                return;
        }
    }
}

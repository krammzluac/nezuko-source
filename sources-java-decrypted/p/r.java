package p;

import c0.g2;
import q.x0;

/* JADX INFO: loaded from: classes.dex */
public final class r extends j7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6965s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f6966t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(int i9, Object obj) {
        super(3);
        this.f6965s = i9;
        this.f6966t = obj;
    }

    public final n0.o a(n0.o oVar, c0.m mVar) {
        s5.e eVar = c0.l.f2533s;
        int i9 = this.f6965s;
        Object obj = this.f6966t;
        switch (i9) {
            case 1:
                v4.d.m(oVar, "$this$composed");
                c0.d0 d0Var = (c0.d0) mVar;
                d0Var.U(-992853993);
                v.a aVarU = j7.h.u(d0Var);
                d0Var.U(1157296644);
                boolean zE = d0Var.e(aVarU);
                Object objA = d0Var.A();
                if (zE || objA == eVar) {
                    v4.d.m(aVarU, "defaultParent");
                    objA = new v.i(aVarU);
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                v.i iVar = (v.i) objA;
                v.f fVar = (v.f) obj;
                if (fVar instanceof v.h) {
                    c0.e0.b(fVar, new r.p(fVar, 7, iVar), d0Var);
                }
                d0Var.q(false);
                return iVar;
            default:
                v4.d.m(oVar, "$this$composed");
                c0.d0 d0Var2 = (c0.d0) mVar;
                d0Var2.U(-852052847);
                v.a aVarU2 = j7.h.u(d0Var2);
                d0Var2.U(1157296644);
                boolean zE2 = d0Var2.e(aVarU2);
                Object objA2 = d0Var2.A();
                if (zE2 || objA2 == eVar) {
                    v4.d.m(aVarU2, "defaultParent");
                    objA2 = new v.p(aVarU2);
                    d0Var2.e0(objA2);
                }
                d0Var2.q(false);
                v.p pVar = (v.p) objA2;
                v.j jVar = (v.j) obj;
                pVar.getClass();
                v4.d.m(jVar, "<set-?>");
                pVar.f9088v = jVar;
                d0Var2.q(false);
                return pVar;
        }
    }

    @Override // i7.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i9 = this.f6965s;
        Object obj4 = this.f6966t;
        switch (i9) {
            case 0:
                ((Number) obj3).intValue();
                v4.d.m((x0) obj, "$this$animateFloat");
                c0.d0 d0Var = (c0.d0) ((c0.m) obj2);
                d0Var.U(438406499);
                q.z zVar = (q.z) obj4;
                d0Var.q(false);
                return zVar;
            case 1:
                ((Number) obj3).intValue();
                return a((n0.o) obj, (c0.m) obj2);
            case 2:
                ((Number) obj3).intValue();
                return a((n0.o) obj, (c0.m) obj2);
            default:
                c0.m mVar = ((g2) obj).f2485a;
                ((Number) obj3).intValue();
                v4.d.m(mVar, "$this$null");
                n0.o oVarR = j7.h.r((c0.m) obj2, (n0.o) obj4);
                c0.d0 d0Var2 = (c0.d0) mVar;
                d0Var2.U(509942095);
                g1.m.f4551k.getClass();
                c0.e0.G(mVar, oVarR, g1.l.f4536c);
                d0Var2.q(false);
                return y6.l.f10897a;
        }
    }
}

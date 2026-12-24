package c0;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends j7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f2381s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f2382t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f2383u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f2384v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a0(Object obj, Object obj2, Object obj3, int i9) {
        super(3);
        this.f2381s = i9;
        this.f2382t = obj;
        this.f2383u = obj2;
        this.f2384v = obj3;
    }

    @Override // i7.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i9 = this.f2381s;
        Object obj4 = this.f2383u;
        Object obj5 = this.f2382t;
        Object obj6 = this.f2384v;
        switch (i9) {
            case 0:
                e eVar = (e) obj;
                l2 l2Var = (l2) obj2;
                i0 i0Var = (i0) obj3;
                v4.d.m(eVar, "applier");
                v4.d.m(l2Var, "slots");
                v4.d.m(i0Var, "rememberManager");
                i2 i2Var = (i2) obj5;
                List list = (List) obj6;
                l2 l2VarG = i2Var.g();
                try {
                    int size = list.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        ((i7.f) list.get(i10)).invoke(eVar, l2VarG, i0Var);
                    }
                    l2VarG.f();
                    l2Var.e();
                    d dVar = (d) obj4;
                    dVar.getClass();
                    l2Var.v(i2Var, i2Var.b(dVar));
                    l2Var.k();
                    return y6.l.f10897a;
                } catch (Throwable th) {
                    l2VarG.f();
                    throw th;
                }
            default:
                ((Number) obj3).intValue();
                v4.d.m((n0.o) obj, "$this$composed");
                d0 d0Var = (d0) ((m) obj2);
                d0Var.U(1175567217);
                w1.b bVar = (w1.b) d0Var.k(androidx.compose.ui.platform.f1.f973e);
                androidx.compose.ui.platform.h2 h2Var = (androidx.compose.ui.platform.h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                d0Var.U(1157296644);
                boolean zE = d0Var.e(bVar);
                Object objA = d0Var.A();
                s5.e eVar2 = l.f2533s;
                if (zE || objA == eVar2) {
                    objA = new b1.d0(h2Var, bVar);
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                b1.d0 d0Var2 = (b1.d0) objA;
                b1.f0 f0Var = new b1.f0(d0Var2, (i7.e) obj6, null);
                d0Var.U(-54093371);
                c7.j jVarF = d0Var.f2430b.f();
                d0Var.U(1618982084);
                boolean zE2 = d0Var.e(d0Var2) | d0Var.e(obj5) | d0Var.e(obj4);
                Object objA2 = d0Var.A();
                if (zE2 || objA2 == eVar2) {
                    d0Var.e0(new f1(jVarF, f0Var));
                }
                d0Var.q(false);
                d0Var.q(false);
                d0Var.q(false);
                return d0Var2;
        }
    }
}

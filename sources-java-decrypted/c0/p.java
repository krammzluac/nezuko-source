package c0;

/* JADX INFO: loaded from: classes.dex */
public final class p extends j7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f2576s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f2577t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ i7.e f2578u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(i7.e eVar, Object obj) {
        super(3);
        this.f2578u = eVar;
        this.f2577t = obj;
    }

    @Override // i7.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i9 = this.f2576s;
        Object obj4 = this.f2577t;
        i7.e eVar = this.f2578u;
        switch (i9) {
            case 0:
                e eVar2 = (e) obj;
                v4.d.m(eVar2, "applier");
                v4.d.m((l2) obj2, "<anonymous parameter 1>");
                v4.d.m((i0) obj3, "<anonymous parameter 2>");
                eVar.invoke(eVar2.a(), obj4);
                return y6.l.f10897a;
            default:
                ((Number) obj3).intValue();
                v4.d.m((n0.o) obj, "$this$composed");
                d0 d0Var = (d0) ((m) obj2);
                d0Var.U(-906157935);
                w1.b bVar = (w1.b) d0Var.k(androidx.compose.ui.platform.f1.f973e);
                androidx.compose.ui.platform.h2 h2Var = (androidx.compose.ui.platform.h2) d0Var.k(androidx.compose.ui.platform.f1.f984p);
                d0Var.U(1157296644);
                boolean zE = d0Var.e(bVar);
                Object objA = d0Var.A();
                if (zE || objA == l.f2533s) {
                    objA = new b1.d0(h2Var, bVar);
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                b1.d0 d0Var2 = (b1.d0) objA;
                e0.d(d0Var2, obj4, new b1.e0(d0Var2, eVar, null), d0Var);
                d0Var.q(false);
                return d0Var2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Object obj, i7.e eVar) {
        super(3);
        this.f2577t = obj;
        this.f2578u = eVar;
    }
}

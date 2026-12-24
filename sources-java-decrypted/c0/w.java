package c0;

/* JADX INFO: loaded from: classes.dex */
public final class w extends j7.i implements i7.f {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final w f2646t = new w(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final w f2647u = new w(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final w f2648v = new w(2);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final w f2649w = new w(3);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final w f2650x = new w(4);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final w f2651y = new w(5);
    public static final w z = new w(6);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f2652s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(int i9) {
        super(3);
        this.f2652s = i9;
    }

    public final void a(e eVar, l2 l2Var, i0 i0Var) {
        switch (this.f2652s) {
            case 0:
                v4.d.m(eVar, "applier");
                v4.d.m(l2Var, "slots");
                v4.d.m(i0Var, "<anonymous parameter 2>");
                d0.z(l2Var, eVar, 0);
                l2Var.j();
                return;
            case 1:
                v4.d.m(eVar, "applier");
                v4.d.m(l2Var, "<anonymous parameter 1>");
                v4.d.m(i0Var, "<anonymous parameter 2>");
                Object objA = eVar.a();
                v4.d.k(objA, "null cannot be cast to non-null type androidx.compose.runtime.ComposeNodeLifecycleCallback");
                g1.i0 i0Var2 = (g1.i0) ((j) objA);
                if (i0Var2.Y) {
                    i0Var2.Y = false;
                } else {
                    i0Var2.J();
                }
                i0Var2.P.a();
                return;
            case 2:
                v4.d.m(eVar, "<anonymous parameter 0>");
                v4.d.m(l2Var, "slots");
                v4.d.m(i0Var, "<anonymous parameter 2>");
                l2Var.j();
                return;
            case 3:
                v4.d.m(eVar, "<anonymous parameter 0>");
                v4.d.m(l2Var, "slots");
                v4.d.m(i0Var, "rememberManager");
                e0.D(l2Var, i0Var);
                return;
            case 4:
                v4.d.m(eVar, "<anonymous parameter 0>");
                v4.d.m(l2Var, "slots");
                v4.d.m(i0Var, "<anonymous parameter 2>");
                if (l2Var.f2549m != 0) {
                    e0.q("Cannot reset when inserting".toString());
                    throw null;
                }
                l2Var.z();
                l2Var.f2554r = 0;
                l2Var.f2543g = l2Var.n() - l2Var.f2542f;
                l2Var.f2544h = 0;
                l2Var.f2545i = 0;
                l2Var.f2550n = 0;
                return;
            case 5:
                v4.d.m(eVar, "<anonymous parameter 0>");
                v4.d.m(l2Var, "slots");
                v4.d.m(i0Var, "<anonymous parameter 2>");
                l2Var.F();
                return;
            default:
                v4.d.m(eVar, "<anonymous parameter 0>");
                v4.d.m(l2Var, "slots");
                v4.d.m(i0Var, "<anonymous parameter 2>");
                l2Var.l(0);
                return;
        }
    }

    @Override // i7.f
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f2652s) {
            case 0:
                a((e) obj, (l2) obj2, (i0) obj3);
                break;
            case 1:
                a((e) obj, (l2) obj2, (i0) obj3);
                break;
            case 2:
                a((e) obj, (l2) obj2, (i0) obj3);
                break;
            case 3:
                a((e) obj, (l2) obj2, (i0) obj3);
                break;
            case 4:
                a((e) obj, (l2) obj2, (i0) obj3);
                break;
            case 5:
                a((e) obj, (l2) obj2, (i0) obj3);
                break;
            default:
                a((e) obj, (l2) obj2, (i0) obj3);
                break;
        }
        return lVar;
    }
}

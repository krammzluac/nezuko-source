package c0;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends j7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f2422s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f2423t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f2424u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(int i9, int i10, Object obj) {
        super(3);
        this.f2422s = i10;
        this.f2424u = obj;
        this.f2423t = i9;
    }

    public final void a(e eVar, l2 l2Var, i0 i0Var) {
        u1 u1Var;
        j0 j0Var;
        int i9 = this.f2422s;
        int i10 = this.f2423t;
        Object obj = this.f2424u;
        switch (i9) {
            case 0:
                v4.d.m(eVar, "<anonymous parameter 0>");
                v4.d.m(l2Var, "slots");
                v4.d.m(i0Var, "rememberManager");
                if (obj instanceof d2) {
                    i0Var.e((d2) obj);
                }
                Object objD = l2Var.D(i10, obj);
                if (!(objD instanceof d2)) {
                    if ((objD instanceof u1) && (j0Var = (u1Var = (u1) objD).f2630b) != null) {
                        u1Var.f2630b = null;
                        u1Var.f2634f = null;
                        u1Var.f2635g = null;
                        j0Var.F = true;
                        break;
                    }
                } else {
                    i0Var.d((d2) objD);
                    break;
                }
                break;
            default:
                v4.d.m(eVar, "applier");
                v4.d.m(l2Var, "slots");
                v4.d.m(i0Var, "<anonymous parameter 2>");
                d dVar = (d) obj;
                v4.d.m(dVar, "anchor");
                int iP = l2Var.p(l2Var.c(dVar));
                Object obj2 = e0.i(l2Var.f2538b, iP) ? l2Var.f2539c[l2Var.h(l2Var.g(l2Var.f2538b, iP))] : null;
                eVar.e();
                eVar.b(i10, obj2);
                break;
        }
    }

    @Override // i7.f
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f2422s) {
            case 0:
                a((e) obj, (l2) obj2, (i0) obj3);
                break;
            default:
                a((e) obj, (l2) obj2, (i0) obj3);
                break;
        }
        return lVar;
    }
}

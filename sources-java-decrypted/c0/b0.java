package c0;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends j7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f2396s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f2397t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0(int i9, Object obj) {
        super(3);
        this.f2396s = i9;
        this.f2397t = obj;
    }

    public final void a(e eVar, l2 l2Var, i0 i0Var) {
        int i9 = this.f2396s;
        Object obj = this.f2397t;
        switch (i9) {
            case 0:
                v4.d.m(eVar, "<anonymous parameter 0>");
                v4.d.m(l2Var, "<anonymous parameter 1>");
                v4.d.m(i0Var, "rememberManager");
                i7.a aVar = (i7.a) obj;
                v4.d.m(aVar, "effect");
                i0Var.f2507d.add(aVar);
                break;
            case 1:
                v4.d.m(eVar, "applier");
                v4.d.m(l2Var, "<anonymous parameter 1>");
                v4.d.m(i0Var, "<anonymous parameter 2>");
                for (Object obj2 : (Object[]) obj) {
                    eVar.c(obj2);
                }
                break;
            default:
                v4.d.m(eVar, "<anonymous parameter 0>");
                v4.d.m(l2Var, "slots");
                v4.d.m(i0Var, "<anonymous parameter 2>");
                d dVar = (d) obj;
                v4.d.m(dVar, "anchor");
                l2Var.l(l2Var.c(dVar));
                break;
        }
    }

    @Override // i7.f
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f2396s) {
            case 0:
                a((e) obj, (l2) obj2, (i0) obj3);
                break;
            case 1:
                a((e) obj, (l2) obj2, (i0) obj3);
                break;
            default:
                a((e) obj, (l2) obj2, (i0) obj3);
                break;
        }
        return lVar;
    }
}

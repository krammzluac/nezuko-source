package c0;

/* JADX INFO: loaded from: classes.dex */
public final class s extends j7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f2609s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f2610t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f2611u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ int f2612v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(Object obj, int i9, int i10, int i11) {
        super(3);
        this.f2609s = i11;
        this.f2610t = obj;
        this.f2611u = i9;
        this.f2612v = i10;
    }

    public final void a(e eVar, l2 l2Var, i0 i0Var) {
        s5.e eVar2 = l.f2533s;
        int i9 = this.f2609s;
        Object obj = this.f2610t;
        int i10 = this.f2612v;
        int i11 = this.f2611u;
        switch (i9) {
            case 0:
                v4.d.m(eVar, "<anonymous parameter 0>");
                v4.d.m(l2Var, "slots");
                v4.d.m(i0Var, "rememberManager");
                if (!v4.d.c(obj, l2Var.G(i11, i10))) {
                    e0.q("Slot table is out of sync".toString());
                    throw null;
                }
                i0Var.d((d2) obj);
                l2Var.D(i10, eVar2);
                return;
            default:
                v4.d.m(eVar, "<anonymous parameter 0>");
                v4.d.m(l2Var, "slots");
                v4.d.m(i0Var, "<anonymous parameter 2>");
                if (v4.d.c(obj, l2Var.G(i11, i10))) {
                    l2Var.D(i10, eVar2);
                    return;
                } else {
                    e0.q("Slot table is out of sync".toString());
                    throw null;
                }
        }
    }

    @Override // i7.f
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f2609s) {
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

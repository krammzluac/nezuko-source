package q;

/* JADX INFO: loaded from: classes.dex */
public final class b1 extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7121s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ c1 f7122t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f7123u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ int f7124v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b1(c1 c1Var, Object obj, int i9, int i10) {
        super(2);
        this.f7121s = i10;
        this.f7122t = c1Var;
        this.f7123u = obj;
        this.f7124v = i9;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        y6.l lVar = y6.l.f10897a;
        int i9 = this.f7124v;
        c1 c1Var = this.f7122t;
        Object obj3 = this.f7123u;
        int i10 = this.f7121s;
        switch (i10) {
            case 0:
                c0.m mVar = (c0.m) obj;
                ((Number) obj2).intValue();
                switch (i10) {
                    case 0:
                        c1Var.a(obj3, mVar, i9 | 1);
                        break;
                    default:
                        c1Var.h(obj3, mVar, i9 | 1);
                        break;
                }
                break;
            default:
                c0.m mVar2 = (c0.m) obj;
                ((Number) obj2).intValue();
                switch (i10) {
                    case 0:
                        c1Var.a(obj3, mVar2, i9 | 1);
                        break;
                    default:
                        c1Var.h(obj3, mVar2, i9 | 1);
                        break;
                }
                break;
        }
        return lVar;
    }
}

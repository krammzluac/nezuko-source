package c0;

/* JADX INFO: loaded from: classes.dex */
public final class h extends j7.i implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final h f2486t = new h(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final h f2487u = new h(1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f2488s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(int i9) {
        super(2);
        this.f2488s = i9;
    }

    @Override // i7.e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f2488s) {
            case 0:
                invoke((m) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((m) obj, ((Number) obj2).intValue());
                break;
        }
        return lVar;
    }

    public final void invoke(m mVar, int i9) {
        switch (this.f2488s) {
            case 0:
                if ((i9 & 11) == 2) {
                    d0 d0Var = (d0) mVar;
                    if (d0Var.x()) {
                        d0Var.P();
                        break;
                    }
                }
                break;
            default:
                if ((i9 & 11) == 2) {
                    d0 d0Var2 = (d0) mVar;
                    if (d0Var2.x()) {
                        d0Var2.P();
                        break;
                    }
                }
                break;
        }
    }
}

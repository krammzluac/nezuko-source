package l0;

/* JADX INFO: loaded from: classes.dex */
public final class n extends j7.i implements i7.c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final n f6207t = new n(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final n f6208u = new n(1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6209s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(int i9) {
        super(1);
        this.f6209s = i9;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        y6.l lVar = y6.l.f10897a;
        int i9 = this.f6209s;
        switch (i9) {
            case 0:
                m mVar = (m) obj;
                switch (i9) {
                    case 0:
                        v4.d.m(mVar, "it");
                        break;
                    default:
                        v4.d.m(mVar, "it");
                        break;
                }
                break;
            default:
                m mVar2 = (m) obj;
                switch (i9) {
                    case 0:
                        v4.d.m(mVar2, "it");
                        break;
                    default:
                        v4.d.m(mVar2, "it");
                        break;
                }
                break;
        }
        return lVar;
    }
}

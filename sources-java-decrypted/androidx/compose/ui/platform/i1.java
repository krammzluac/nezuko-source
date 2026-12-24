package androidx.compose.ui.platform;

/* JADX INFO: loaded from: classes.dex */
public final class i1 extends j7.i implements i7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f1018s = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f1019t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f1020u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f1021v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(k3.n nVar, k3.k kVar, boolean z) {
        super(0);
        this.f1020u = nVar;
        this.f1021v = kVar;
        this.f1019t = z;
    }

    @Override // i7.a
    public final /* bridge */ /* synthetic */ Object invoke() {
        y6.l lVar = y6.l.f10897a;
        switch (this.f1018s) {
            case 0:
                m0invoke();
                break;
            default:
                m0invoke();
                break;
        }
        return lVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(boolean z, t3.c cVar, String str) {
        super(0);
        this.f1019t = z;
        this.f1020u = cVar;
        this.f1021v = str;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m0invoke() {
        int i9 = this.f1018s;
        Object obj = this.f1021v;
        Object obj2 = this.f1020u;
        switch (i9) {
            case 0:
                if (this.f1019t) {
                    t3.c cVar = (t3.c) obj2;
                    String str = (String) obj;
                    cVar.getClass();
                    v4.d.m(str, "key");
                    cVar.f8787a.d(str);
                }
                break;
            default:
                ((k3.n) obj2).c((k3.k) obj);
                break;
        }
    }
}

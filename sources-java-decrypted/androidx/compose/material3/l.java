package androidx.compose.material3;

/* JADX INFO: loaded from: classes.dex */
public final class l extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f795s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ String f796t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ n0.o f797u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ long f798v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ int f799w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ int f800x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ Object f801y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(Object obj, String str, n0.o oVar, long j5, int i9, int i10, int i11) {
        super(2);
        this.f795s = i11;
        this.f801y = obj;
        this.f796t = str;
        this.f797u = oVar;
        this.f798v = j5;
        this.f799w = i9;
        this.f800x = i10;
    }

    @Override // i7.e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f795s) {
            case 0:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                break;
        }
        return lVar;
    }

    public final void invoke(c0.m mVar, int i9) {
        int i10 = this.f795s;
        int i11 = this.f799w;
        Object obj = this.f801y;
        switch (i10) {
            case 0:
                n.b((w0.e) obj, this.f796t, this.f797u, this.f798v, mVar, c0.e0.H(i11 | 1), this.f800x);
                break;
            default:
                n.a((v0.a) obj, this.f796t, this.f797u, this.f798v, mVar, c0.e0.H(i11 | 1), this.f800x);
                break;
        }
    }
}

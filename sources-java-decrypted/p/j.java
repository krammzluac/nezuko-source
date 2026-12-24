package p;

/* JADX INFO: loaded from: classes.dex */
public final class j extends j7.i implements i7.e {
    public final /* synthetic */ Object A;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6929s = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ n0.o f6930t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ i7.f f6931u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ int f6932v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ int f6933w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ Object f6934x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ Object f6935y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(n0.o oVar, s0.d0 d0Var, androidx.compose.material3.a aVar, androidx.compose.material3.b bVar, r.s sVar, i7.f fVar, int i9, int i10) {
        super(2);
        this.f6930t = oVar;
        this.f6934x = d0Var;
        this.f6935y = aVar;
        this.z = bVar;
        this.A = sVar;
        this.f6931u = fVar;
        this.f6932v = i9;
        this.f6933w = i10;
    }

    @Override // i7.e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f6929s) {
            case 0:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                break;
        }
        return lVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(q.e0 e0Var, n0.o oVar, z zVar, a0 a0Var, String str, i7.f fVar, int i9, int i10) {
        super(2);
        this.f6934x = e0Var;
        this.f6930t = oVar;
        this.f6935y = zVar;
        this.z = a0Var;
        this.A = str;
        this.f6931u = fVar;
        this.f6932v = i9;
        this.f6933w = i10;
    }

    public final void invoke(c0.m mVar, int i9) {
        int i10 = this.f6929s;
        int i11 = this.f6932v;
        Object obj = this.A;
        Object obj2 = this.z;
        Object obj3 = this.f6935y;
        Object obj4 = this.f6934x;
        switch (i10) {
            case 0:
                q4.a.b((q.e0) obj4, this.f6930t, (z) obj3, (a0) obj2, (String) obj, this.f6931u, mVar, i11 | 1, this.f6933w);
                break;
            default:
                j7.h.a(this.f6930t, (s0.d0) obj4, (androidx.compose.material3.a) obj3, (androidx.compose.material3.b) obj2, (r.s) obj, this.f6931u, mVar, c0.e0.H(i11 | 1), this.f6933w);
                break;
        }
    }
}

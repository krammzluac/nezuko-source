package u;

/* JADX INFO: loaded from: classes.dex */
public final class q extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ n0.o f8917s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ n0.d f8918t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ boolean f8919u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ i7.f f8920v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ int f8921w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ int f8922x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(n0.o oVar, n0.d dVar, boolean z, i7.f fVar, int i9, int i10) {
        super(2);
        this.f8917s = oVar;
        this.f8918t = dVar;
        this.f8919u = z;
        this.f8920v = fVar;
        this.f8921w = i9;
        this.f8922x = i10;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        q4.a.c(this.f8917s, this.f8918t, this.f8919u, this.f8920v, (c0.m) obj, this.f8921w | 1, this.f8922x);
        return y6.l.f10897a;
    }
}

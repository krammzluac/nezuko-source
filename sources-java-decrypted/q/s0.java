package q;

/* JADX INFO: loaded from: classes.dex */
public final class s0 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ j7.s f7290s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ float f7291t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ h f7292u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ m f7293v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ i7.c f7294w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(j7.s sVar, float f9, h hVar, m mVar, i7.c cVar) {
        super(1);
        this.f7290s = sVar;
        this.f7291t = f9;
        this.f7292u = hVar;
        this.f7293v = mVar;
        this.f7294w = cVar;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        Object obj2 = this.f7290s.f5715s;
        v4.d.j(obj2);
        i8.d.v((k) obj2, jLongValue, this.f7291t, this.f7292u, this.f7293v, this.f7294w);
        return y6.l.f10897a;
    }
}

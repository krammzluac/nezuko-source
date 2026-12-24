package q;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ double f7222s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ double f7223t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ double f7224u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ double f7225v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ double f7226w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(double d9, double d10, double d11, double d12, double d13) {
        super(1);
        this.f7222s = d9;
        this.f7223t = d10;
        this.f7224u = d11;
        this.f7225v = d12;
        this.f7226w = d13;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        return Double.valueOf((Math.exp(this.f7225v * dDoubleValue) * this.f7224u) + (Math.exp(this.f7223t * dDoubleValue) * this.f7222s) + this.f7226w);
    }
}

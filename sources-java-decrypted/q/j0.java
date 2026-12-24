package q;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ double f7210s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ double f7211t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ double f7212u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(double d9, double d10, double d11) {
        super(1);
        this.f7210s = d9;
        this.f7211t = d10;
        this.f7212u = d11;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        double d9 = this.f7211t;
        double d10 = dDoubleValue * d9;
        return Double.valueOf(Math.exp(d10) * ((this.f7212u * d9) + ((((double) 1) + d10) * this.f7210s)));
    }
}

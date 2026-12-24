package q;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7201s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ double f7202t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ double f7203u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ double f7204v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ double f7205w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i0(double d9, double d10, double d11, double d12, int i9) {
        super(1);
        this.f7201s = i9;
        this.f7202t = d9;
        this.f7203u = d10;
        this.f7204v = d11;
        this.f7205w = d12;
    }

    public final Double a(double d9) {
        int i9 = this.f7201s;
        double d10 = this.f7205w;
        double d11 = this.f7204v;
        double d12 = this.f7203u;
        double d13 = this.f7202t;
        switch (i9) {
            case 0:
                return Double.valueOf((Math.exp(d11 * d9) * ((d12 * d9) + d13)) + d10);
            default:
                return Double.valueOf((Math.exp(d10 * d9) * d11 * d10) + (Math.exp(d12 * d9) * d13 * d12));
        }
    }

    @Override // i7.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.f7201s) {
            case 0:
                break;
        }
        return a(((Number) obj).doubleValue());
    }
}

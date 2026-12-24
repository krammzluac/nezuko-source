package q;

/* JADX INFO: loaded from: classes.dex */
public final class z0 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ c1 f7336s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ float f7337t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(c1 c1Var, float f9) {
        super(1);
        this.f7336s = c1Var;
        this.f7337t = f9;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        c1 c1Var = this.f7336s;
        if (!c1Var.d()) {
            c1Var.e(this.f7337t, jLongValue);
        }
        return y6.l.f10897a;
    }
}

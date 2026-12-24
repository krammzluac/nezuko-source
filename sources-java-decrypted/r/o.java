package r;

/* JADX INFO: loaded from: classes.dex */
public final class o extends j7.i implements i7.c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final o f7677t = new o(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final o f7678u = new o(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final o f7679v = new o(2);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7680s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(int i9) {
        super(1);
        this.f7680s = i9;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f7680s) {
            case 0:
                g1.k0 k0Var = (g1.k0) obj;
                v4.d.m(k0Var, "$this$onDrawWithContent");
                k0Var.b();
                return lVar;
            case 1:
                q0.h hVar = (q0.h) obj;
                v4.d.m(hVar, "$this$focusProperties");
                hVar.b(false);
                return lVar;
            default:
                return new j2(((Number) obj).intValue());
        }
    }
}

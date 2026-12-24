package u;

/* JADX INFO: loaded from: classes.dex */
public final class z extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8934s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ e1.i0 f8935t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(e1.i0 i0Var, int i9) {
        super(1);
        this.f8934s = i9;
        this.f8935t = i0Var;
    }

    public final void a(e1.h0 h0Var) {
        e1.i0 i0Var = this.f8935t;
        switch (this.f8934s) {
            case 0:
                v4.d.m(h0Var, "$this$layout");
                e1.h0.c(h0Var, i0Var, 0, 0);
                break;
            case 1:
                v4.d.m(h0Var, "$this$layout");
                e1.h0.c(h0Var, i0Var, 0, 0);
                break;
            case 2:
                v4.d.m(h0Var, "$this$layout");
                e1.h0.c(h0Var, i0Var, 0, 0);
                break;
            default:
                v4.d.m(h0Var, "$this$layout");
                e1.h0.d(h0Var, i0Var, 0, 0);
                break;
        }
    }

    @Override // i7.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f8934s) {
            case 0:
                a((e1.h0) obj);
                break;
            case 1:
                a((e1.h0) obj);
                break;
            case 2:
                a((e1.h0) obj);
                break;
            default:
                a((e1.h0) obj);
                break;
        }
        return lVar;
    }
}

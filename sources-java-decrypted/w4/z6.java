package w4;

/* JADX INFO: loaded from: classes.dex */
public final class z6 extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y6 f10423f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z6(y6 y6Var, x5 x5Var, int i9) {
        super(x5Var);
        this.f10422e = i9;
        this.f10423f = y6Var;
    }

    @Override // w4.o
    public final void c() {
        int i9 = this.f10422e;
        y6 y6Var = this.f10423f;
        switch (i9) {
            case 0:
                y6Var.o();
                if (y6Var.F()) {
                    y6Var.e().f10090n.d("Inactivity, disconnecting from the service");
                    y6Var.E();
                }
                break;
            default:
                y6Var.e().f10085i.d("Tasks have been queued for a long time");
                break;
        }
    }
}

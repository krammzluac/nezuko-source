package w4;

/* JADX INFO: loaded from: classes.dex */
public final class m6 extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e6 f10009f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m6(e6 e6Var, o5 o5Var, int i9) {
        super(o5Var);
        this.f10008e = i9;
        this.f10009f = e6Var;
    }

    @Override // w4.o
    public final void c() {
        int i9 = this.f10008e;
        e6 e6Var = this.f10009f;
        switch (i9) {
            case 0:
                e6Var.S();
                break;
            default:
                if (((o5) e6Var.f7062a).l()) {
                    e6Var.f9807p.b(2000L);
                }
                break;
        }
    }
}

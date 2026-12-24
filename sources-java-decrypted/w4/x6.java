package w4;

/* JADX INFO: loaded from: classes.dex */
public final class x6 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10303s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ w6 f10304t;

    public /* synthetic */ x6(w6 w6Var, int i9) {
        this.f10303s = i9;
        this.f10304t = w6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f10303s;
        w6 w6Var = this.f10304t;
        switch (i9) {
            case 0:
                w6Var.f10267e = w6Var.f10272j;
                break;
            default:
                w6Var.f10272j = null;
                break;
        }
    }
}

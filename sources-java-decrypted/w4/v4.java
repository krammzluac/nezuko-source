package w4;

/* JADX INFO: loaded from: classes.dex */
public final class v4 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10238s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f10239t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f10240u;

    public /* synthetic */ v4(Object obj, boolean z, int i9) {
        this.f10238s = i9;
        this.f10239t = z;
        this.f10240u = obj;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006d  */
    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f10238s;
        Object obj = this.f10240u;
        switch (i9) {
            case 0:
                ((w4) obj).f10261a.D();
                break;
            default:
                e6 e6Var = (e6) obj;
                boolean zJ = ((o5) e6Var.f7062a).j();
                o5 o5Var = (o5) e6Var.f7062a;
                boolean z = false;
                boolean z8 = o5Var.A != null && o5Var.A.booleanValue();
                o5 o5Var2 = (o5) e6Var.f7062a;
                boolean z9 = this.f10239t;
                o5Var2.A = Boolean.valueOf(z9);
                if (z8 == z9) {
                    p4 p4Var = ((o5) e6Var.f7062a).f10049i;
                    o5.i(p4Var);
                    p4Var.f10090n.c(Boolean.valueOf(z9), "Default data collection state already set to");
                }
                if (((o5) e6Var.f7062a).j() != zJ) {
                    boolean zJ2 = ((o5) e6Var.f7062a).j();
                    o5 o5Var3 = (o5) e6Var.f7062a;
                    if (o5Var3.A != null && o5Var3.A.booleanValue()) {
                        z = true;
                    }
                    if (zJ2 != z) {
                        p4 p4Var2 = ((o5) e6Var.f7062a).f10049i;
                        o5.i(p4Var2);
                        p4Var2.f10087k.b(Boolean.valueOf(z9), Boolean.valueOf(zJ), "Default data collection is different than actual status");
                    }
                } else {
                    p4 p4Var3 = ((o5) e6Var.f7062a).f10049i;
                    o5.i(p4Var3);
                    p4Var3.f10087k.b(Boolean.valueOf(z9), Boolean.valueOf(zJ), "Default data collection is different than actual status");
                }
                e6Var.V();
                break;
        }
    }
}

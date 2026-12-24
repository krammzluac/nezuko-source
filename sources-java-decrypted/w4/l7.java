package w4;

/* JADX INFO: loaded from: classes.dex */
public final class l7 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f9987s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ long f9988t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ j7 f9989u;

    public /* synthetic */ l7(j7 j7Var, long j5, int i9) {
        this.f9987s = i9;
        this.f9988t = j5;
        this.f9989u = j7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f9987s;
        j7 j7Var = this.f9989u;
        switch (i9) {
            case 0:
                long j5 = this.f9988t;
                j7Var.o();
                j7Var.y();
                p4 p4VarE = j7Var.e();
                p4VarE.f10090n.c(Long.valueOf(j5), "Activity paused, time");
                com.google.android.gms.internal.measurement.r4 r4Var = j7Var.f9931g;
                ((p4.b) ((j7) r4Var.f3124u).g()).getClass();
                m7 m7Var = new m7(r4Var, System.currentTimeMillis(), j5);
                r4Var.f3123t = m7Var;
                ((j7) r4Var.f3124u).f9927c.postDelayed(m7Var, 2000L);
                if (j7Var.k().D()) {
                    j7Var.f9930f.f10030c.a();
                }
                break;
            default:
                j7Var.o();
                j7Var.y();
                p4 p4VarE2 = j7Var.e();
                long j9 = this.f9988t;
                p4VarE2.f10090n.c(Long.valueOf(j9), "Activity resumed, time");
                boolean zA = j7Var.k().A(null, y.K0);
                n7 n7Var = j7Var.f9930f;
                if (!zA ? j7Var.k().D() || j7Var.m().f10297t.b() : j7Var.k().D() || j7Var.f9928d) {
                    n7Var.f10031d.o();
                    n7Var.f10030c.a();
                    n7Var.f10028a = j9;
                    n7Var.f10029b = j9;
                }
                com.google.android.gms.internal.measurement.r4 r4Var2 = j7Var.f9931g;
                ((j7) r4Var2.f3124u).o();
                m7 m7Var2 = (m7) r4Var2.f3123t;
                if (m7Var2 != null) {
                    ((j7) r4Var2.f3124u).f9927c.removeCallbacks(m7Var2);
                }
                ((j7) r4Var2.f3124u).m().f10297t.a(false);
                j7 j7Var2 = (j7) r4Var2.f3124u;
                j7Var2.o();
                j7Var2.f9928d = false;
                y3.z zVar = j7Var.f9929e;
                ((j7) zVar.f10818t).o();
                if (((o5) ((j7) zVar.f10818t).f7062a).j()) {
                    ((p4.b) ((j7) zVar.f10818t).g()).getClass();
                    zVar.w(false, System.currentTimeMillis());
                }
                break;
        }
    }
}

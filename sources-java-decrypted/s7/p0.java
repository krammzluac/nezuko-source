package s7;

/* JADX INFO: loaded from: classes.dex */
public abstract class p0 extends u {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f8649x = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f8650u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f8651v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public z6.j f8652w;

    public final void K(boolean z) {
        long j5 = this.f8650u - (z ? 4294967296L : 1L);
        this.f8650u = j5;
        if (j5 <= 0 && this.f8651v) {
            shutdown();
        }
    }

    public final void L(g0 g0Var) {
        z6.j jVar = this.f8652w;
        if (jVar == null) {
            jVar = new z6.j();
            this.f8652w = jVar;
        }
        jVar.g(g0Var);
    }

    public abstract Thread M();

    public final void N(boolean z) {
        this.f8650u = (z ? 4294967296L : 1L) + this.f8650u;
        if (z) {
            return;
        }
        this.f8651v = true;
    }

    public final boolean O() {
        return this.f8650u >= 4294967296L;
    }

    public abstract long P();

    public final boolean Q() {
        z6.j jVar = this.f8652w;
        if (jVar == null) {
            return false;
        }
        g0 g0Var = (g0) (jVar.isEmpty() ? null : jVar.r());
        if (g0Var == null) {
            return false;
        }
        g0Var.run();
        return true;
    }

    public void R(long j5, m0 m0Var) {
        a0.B.V(j5, m0Var);
    }

    public abstract void shutdown();
}

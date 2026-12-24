package e1;

/* JADX INFO: loaded from: classes.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4108s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4109t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f4110u = q4.a.e(0, 0);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f4111v = k0.f4115a;

    public final long H() {
        int i9 = this.f4108s;
        long j5 = this.f4110u;
        return a6.b.c((i9 - ((int) (j5 >> 32))) / 2, (this.f4109t - ((int) (j5 & 4294967295L))) / 2);
    }

    public int I() {
        return (int) (this.f4110u & 4294967295L);
    }

    public int J() {
        return (int) (this.f4110u >> 32);
    }

    public abstract void K(long j5, float f9, i7.c cVar);

    public final void L() {
        this.f4108s = v4.d.u((int) (this.f4110u >> 32), w1.a.h(this.f4111v), w1.a.f(this.f4111v));
        this.f4109t = v4.d.u((int) (this.f4110u & 4294967295L), w1.a.g(this.f4111v), w1.a.e(this.f4111v));
    }

    public final void M(long j5) {
        if (w1.h.a(this.f4110u, j5)) {
            return;
        }
        this.f4110u = j5;
        L();
    }

    public final void N(long j5) {
        if (w1.a.b(this.f4111v, j5)) {
            return;
        }
        this.f4111v = j5;
        L();
    }
}

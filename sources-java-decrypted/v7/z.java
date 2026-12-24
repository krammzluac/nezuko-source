package v7;

/* JADX INFO: loaded from: classes.dex */
public final class z implements s7.i0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final b0 f9394s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f9395t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Object f9396u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final c7.e f9397v;

    public z(b0 b0Var, long j5, Object obj, s7.h hVar) {
        this.f9394s = b0Var;
        this.f9395t = j5;
        this.f9396u = obj;
        this.f9397v = hVar;
    }

    @Override // s7.i0
    public final void a() {
        b0 b0Var = this.f9394s;
        synchronized (b0Var) {
            if (this.f9395t < b0Var.q()) {
                return;
            }
            Object[] objArr = b0Var.z;
            v4.d.j(objArr);
            long j5 = this.f9395t;
            if (objArr[((int) j5) & (objArr.length - 1)] == this) {
                c0.c(objArr, j5, c0.f9307a);
                b0Var.l();
            }
        }
    }
}

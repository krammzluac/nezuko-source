package v7;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends w7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f9313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s7.h f9314b;

    @Override // w7.d
    public final boolean a(w7.b bVar) {
        b0 b0Var = (b0) bVar;
        if (this.f9313a >= 0) {
            return false;
        }
        long j5 = b0Var.A;
        if (j5 < b0Var.B) {
            b0Var.B = j5;
        }
        this.f9313a = j5;
        return true;
    }

    @Override // w7.d
    public final c7.e[] b(w7.b bVar) {
        long j5 = this.f9313a;
        this.f9313a = -1L;
        this.f9314b = null;
        return ((b0) bVar).w(j5);
    }
}

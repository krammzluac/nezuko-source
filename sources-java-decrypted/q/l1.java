package q;

/* JADX INFO: loaded from: classes.dex */
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f7238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q f7239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q f7240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q f7241d;

    public l1(b0 b0Var) {
        v4.d.m(b0Var, "floatDecaySpec");
        this.f7238a = b0Var;
    }

    public final q a(long j5, q qVar, q qVar2) {
        v4.d.m(qVar, "initialValue");
        v4.d.m(qVar2, "initialVelocity");
        if (this.f7240c == null) {
            this.f7240c = i8.d.O(qVar);
        }
        q qVar3 = this.f7240c;
        if (qVar3 == null) {
            v4.d.q0("velocityVector");
            throw null;
        }
        int iB = qVar3.b();
        for (int i9 = 0; i9 < iB; i9++) {
            q qVar4 = this.f7240c;
            if (qVar4 == null) {
                v4.d.q0("velocityVector");
                throw null;
            }
            qVar.a(i9);
            float fA = qVar2.a(i9);
            p.m0 m0Var = (p.m0) this.f7238a;
            m0Var.getClass();
            long j9 = j5 / 1000000;
            p.g0 g0VarA = m0Var.f6949a.a(fA);
            long j10 = g0VarA.f6919c;
            qVar4.e(i9, (((Math.signum(g0VarA.f6917a) * p.b.a(j10 > 0 ? j9 / j10 : 1.0f).f6885b) * g0VarA.f6918b) / j10) * 1000.0f);
        }
        q qVar5 = this.f7240c;
        if (qVar5 != null) {
            return qVar5;
        }
        v4.d.q0("velocityVector");
        throw null;
    }
}

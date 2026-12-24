package q;

/* JADX INFO: loaded from: classes.dex */
public final class u implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l1 f7298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g1 f7299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f7300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f7301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f7302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f7303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f7304g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f7305h;

    public u(v vVar, g1 g1Var, Object obj, q qVar) {
        q qVar2 = qVar;
        v4.d.m(vVar, "animationSpec");
        v4.d.m(g1Var, "typeConverter");
        v4.d.m(qVar2, "initialVelocityVector");
        l1 l1Var = new l1(vVar.f7315a);
        this.f7298a = l1Var;
        this.f7299b = g1Var;
        this.f7300c = obj;
        q qVar3 = (q) g1Var.f7187a.invoke(obj);
        this.f7301d = qVar3;
        this.f7302e = i8.d.n(qVar);
        String str = "initialValue";
        v4.d.m(qVar3, "initialValue");
        if (l1Var.f7241d == null) {
            l1Var.f7241d = i8.d.O(qVar3);
        }
        q qVar4 = l1Var.f7241d;
        if (qVar4 == null) {
            v4.d.q0("targetVector");
            throw null;
        }
        int iB = qVar4.b();
        int i9 = 0;
        while (i9 < iB) {
            q qVar5 = l1Var.f7241d;
            if (qVar5 == null) {
                v4.d.q0("targetVector");
                throw null;
            }
            float fA = qVar3.a(i9);
            float fA2 = qVar2.a(i9);
            a3.f fVar = ((p.m0) l1Var.f7238a).f6949a;
            double dB = fVar.b(fA2);
            int i10 = iB;
            double d9 = p.h0.f6927a;
            q qVar6 = qVar3;
            qVar5.e(i9, (Math.signum(fA2) * ((float) (Math.exp((d9 / (d9 - 1.0d)) * dB) * ((double) (fVar.f266a * fVar.f267b))))) + fA);
            i9++;
            qVar2 = qVar;
            str = str;
            iB = i10;
            qVar3 = qVar6;
        }
        String str2 = str;
        q qVar7 = l1Var.f7241d;
        if (qVar7 == null) {
            v4.d.q0("targetVector");
            throw null;
        }
        this.f7304g = g1Var.f7188b.invoke(qVar7);
        l1 l1Var2 = this.f7298a;
        q qVar8 = this.f7301d;
        l1Var2.getClass();
        v4.d.m(qVar8, str2);
        if (l1Var2.f7240c == null) {
            l1Var2.f7240c = i8.d.O(qVar8);
        }
        q qVar9 = l1Var2.f7240c;
        if (qVar9 == null) {
            v4.d.q0("velocityVector");
            throw null;
        }
        int iB2 = qVar9.b();
        long jMax = 0;
        for (int i11 = 0; i11 < iB2; i11++) {
            qVar8.a(i11);
            jMax = Math.max(jMax, ((long) (Math.exp(((p.m0) l1Var2.f7238a).f6949a.b(qVar.a(i11)) / (((double) p.h0.f6927a) - 1.0d)) * 1000.0d)) * 1000000);
        }
        this.f7305h = jMax;
        q qVarN = i8.d.n(this.f7298a.a(jMax, this.f7301d, qVar));
        this.f7303f = qVarN;
        int iB3 = qVarN.b();
        for (int i12 = 0; i12 < iB3; i12++) {
            q qVar10 = this.f7303f;
            float fA3 = qVar10.a(i12);
            this.f7298a.getClass();
            this.f7298a.getClass();
            qVar10.e(i12, v4.d.t(fA3, -0.0f, 0.0f));
        }
    }

    @Override // q.h
    public final boolean a() {
        return false;
    }

    @Override // q.h
    public final Object b(long j5) {
        if (i.a(this, j5)) {
            return this.f7304g;
        }
        i7.c cVar = this.f7299b.f7188b;
        l1 l1Var = this.f7298a;
        l1Var.getClass();
        q qVar = this.f7301d;
        v4.d.m(qVar, "initialValue");
        q qVar2 = this.f7302e;
        v4.d.m(qVar2, "initialVelocity");
        if (l1Var.f7239b == null) {
            l1Var.f7239b = i8.d.O(qVar);
        }
        q qVar3 = l1Var.f7239b;
        String str = "valueVector";
        if (qVar3 == null) {
            v4.d.q0("valueVector");
            throw null;
        }
        int iB = qVar3.b();
        int i9 = 0;
        while (i9 < iB) {
            q qVar4 = l1Var.f7239b;
            if (qVar4 == null) {
                v4.d.q0(str);
                throw null;
            }
            float fA = qVar.a(i9);
            float fA2 = qVar2.a(i9);
            p.m0 m0Var = (p.m0) l1Var.f7238a;
            m0Var.getClass();
            long j9 = j5 / 1000000;
            p.g0 g0VarA = m0Var.f6949a.a(fA2);
            String str2 = str;
            long j10 = g0VarA.f6919c;
            qVar4.e(i9, (Math.signum(g0VarA.f6917a) * g0VarA.f6918b * p.b.a(j10 > 0 ? j9 / j10 : 1.0f).f6884a) + fA);
            i9++;
            str = str2;
        }
        String str3 = str;
        q qVar5 = l1Var.f7239b;
        if (qVar5 != null) {
            return cVar.invoke(qVar5);
        }
        v4.d.q0(str3);
        throw null;
    }

    @Override // q.h
    public final long c() {
        return this.f7305h;
    }

    @Override // q.h
    public final g1 d() {
        return this.f7299b;
    }

    @Override // q.h
    public final Object e() {
        return this.f7304g;
    }

    @Override // q.h
    public final /* synthetic */ boolean f(long j5) {
        return i.a(this, j5);
    }

    @Override // q.h
    public final q g(long j5) {
        if (i.a(this, j5)) {
            return this.f7303f;
        }
        return this.f7298a.a(j5, this.f7301d, this.f7302e);
    }
}

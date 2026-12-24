package q;

/* JADX INFO: loaded from: classes.dex */
public final class u0 implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j1 f7306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g1 f7307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f7308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f7309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f7310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f7311f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f7312g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f7313h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q f7314i;

    public u0(l lVar, g1 g1Var, Object obj, Object obj2, q qVar) {
        v4.d.m(lVar, "animationSpec");
        v4.d.m(g1Var, "typeConverter");
        j1 j1VarD = lVar.d(g1Var);
        v4.d.m(j1VarD, "animationSpec");
        this.f7306a = j1VarD;
        this.f7307b = g1Var;
        this.f7308c = obj;
        this.f7309d = obj2;
        i7.c cVar = g1Var.f7187a;
        q qVar2 = (q) cVar.invoke(obj);
        this.f7310e = qVar2;
        q qVar3 = (q) cVar.invoke(obj2);
        this.f7311f = qVar3;
        q qVarN = qVar != null ? i8.d.n(qVar) : i8.d.O((q) cVar.invoke(obj));
        this.f7312g = qVarN;
        this.f7313h = j1VarD.d(qVar2, qVar3, qVarN);
        this.f7314i = j1VarD.e(qVar2, qVar3, qVarN);
    }

    @Override // q.h
    public final boolean a() {
        this.f7306a.a();
        return false;
    }

    @Override // q.h
    public final Object b(long j5) {
        if (i.a(this, j5)) {
            return this.f7309d;
        }
        q qVarB = this.f7306a.b(j5, this.f7310e, this.f7311f, this.f7312g);
        int iB = qVarB.b();
        for (int i9 = 0; i9 < iB; i9++) {
            if (!(!Float.isNaN(qVarB.a(i9)))) {
                throw new IllegalStateException(("AnimationVector cannot contain a NaN. " + qVarB + ". Animation: " + this + ", playTimeNanos: " + j5).toString());
            }
        }
        return this.f7307b.f7188b.invoke(qVarB);
    }

    @Override // q.h
    public final long c() {
        return this.f7313h;
    }

    @Override // q.h
    public final g1 d() {
        return this.f7307b;
    }

    @Override // q.h
    public final Object e() {
        return this.f7309d;
    }

    @Override // q.h
    public final /* synthetic */ boolean f(long j5) {
        return i.a(this, j5);
    }

    @Override // q.h
    public final q g(long j5) {
        return !i.a(this, j5) ? this.f7306a.c(j5, this.f7310e, this.f7311f, this.f7312g) : this.f7314i;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.f7308c + " -> " + this.f7309d + ",initial velocity: " + this.f7312g + ", duration: " + (c() / 1000000) + " ms,animationSpec: " + this.f7306a;
    }
}

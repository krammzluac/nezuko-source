package l0;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f6191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6192f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6193g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i7.c f6194h;

    public j0(i iVar, i7.c cVar, boolean z) {
        i7.c cVarF;
        super(0, m.f6202w);
        this.f6191e = iVar;
        this.f6192f = false;
        this.f6193g = z;
        this.f6194h = o.j(cVar, (iVar == null || (cVarF = iVar.f()) == null) ? ((b) o.f6217h.get()).f6155e : cVarF, false);
    }

    @Override // l0.i
    public final void c() {
        i iVar;
        this.f6186c = true;
        if (!this.f6193g || (iVar = this.f6191e) == null) {
            return;
        }
        iVar.c();
    }

    @Override // l0.i
    public final int d() {
        return s().d();
    }

    @Override // l0.i
    public final m e() {
        return s().e();
    }

    @Override // l0.i
    public final i7.c f() {
        return this.f6194h;
    }

    @Override // l0.i
    public final boolean g() {
        return s().g();
    }

    @Override // l0.i
    public final i7.c h() {
        return null;
    }

    @Override // l0.i
    public final void j(i iVar) {
        v4.d.m(iVar, "snapshot");
        w.a();
        throw null;
    }

    @Override // l0.i
    public final void k(i iVar) {
        v4.d.m(iVar, "snapshot");
        w.a();
        throw null;
    }

    @Override // l0.i
    public final void l() {
        s().l();
    }

    @Override // l0.i
    public final void m(e0 e0Var) {
        v4.d.m(e0Var, "state");
        s().m(e0Var);
    }

    @Override // l0.i
    public final i r(i7.c cVar) {
        i7.c cVarJ = o.j(cVar, this.f6194h, true);
        return !this.f6192f ? o.g(s().r(null), cVarJ, true) : s().r(cVarJ);
    }

    public final i s() {
        i iVar = this.f6191e;
        if (iVar != null) {
            return iVar;
        }
        Object obj = o.f6217h.get();
        v4.d.l(obj, "currentGlobalSnapshot.get()");
        return (i) obj;
    }
}

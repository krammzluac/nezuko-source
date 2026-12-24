package l0;

/* JADX INFO: loaded from: classes.dex */
public final class e extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f6170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i7.c f6171f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(int i9, m mVar, i7.c cVar, i iVar) {
        super(i9, mVar);
        v4.d.m(mVar, "invalid");
        v4.d.m(iVar, "parent");
        this.f6170e = iVar;
        iVar.j(this);
        if (cVar != null) {
            i7.c cVarF = iVar.f();
            if (cVarF != null) {
                cVar = new a(cVar, cVarF, 1);
            }
        } else {
            cVar = iVar.f();
        }
        this.f6171f = cVar;
    }

    @Override // l0.i
    public final void c() {
        if (this.f6186c) {
            return;
        }
        int i9 = this.f6185b;
        i iVar = this.f6170e;
        if (i9 != iVar.d()) {
            a();
        }
        iVar.k(this);
        this.f6186c = true;
        synchronized (o.f6211b) {
            int i10 = this.f6187d;
            if (i10 >= 0) {
                o.s(i10);
                this.f6187d = -1;
            }
        }
    }

    @Override // l0.i
    public final i7.c f() {
        return this.f6171f;
    }

    @Override // l0.i
    public final boolean g() {
        return true;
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
    }

    @Override // l0.i
    public final void m(e0 e0Var) {
        v4.d.m(e0Var, "state");
        g4.b bVar = o.f6210a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot".toString());
    }

    @Override // l0.i
    public final i r(i7.c cVar) {
        return new e(this.f6185b, this.f6184a, cVar, this.f6170e);
    }
}

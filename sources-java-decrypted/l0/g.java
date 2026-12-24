package l0;

/* JADX INFO: loaded from: classes.dex */
public final class g extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i7.c f6174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6175f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(int i9, m mVar, i7.c cVar) {
        super(i9, mVar);
        v4.d.m(mVar, "invalid");
        this.f6174e = cVar;
        this.f6175f = 1;
    }

    @Override // l0.i
    public final void c() {
        if (this.f6186c) {
            return;
        }
        k(this);
        this.f6186c = true;
        synchronized (o.f6211b) {
            int i9 = this.f6187d;
            if (i9 >= 0) {
                o.s(i9);
                this.f6187d = -1;
            }
        }
    }

    @Override // l0.i
    public final i7.c f() {
        return this.f6174e;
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
        this.f6175f++;
    }

    @Override // l0.i
    public final void k(i iVar) {
        v4.d.m(iVar, "snapshot");
        int i9 = this.f6175f - 1;
        this.f6175f = i9;
        if (i9 == 0) {
            a();
        }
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
        o.d(this);
        return new e(this.f6185b, this.f6184a, cVar, this);
    }
}

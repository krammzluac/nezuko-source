package l0;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c f6188l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f6189m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f6190n;

    public i0(c cVar, i7.c cVar2, i7.c cVar3, boolean z, boolean z8) {
        i7.c cVar4;
        i7.c cVar5;
        super(0, m.f6202w, o.j(cVar2, (cVar == null || (cVar5 = cVar.f6155e) == null) ? ((b) o.f6217h.get()).f6155e : cVar5, z), o.b(cVar3, (cVar == null || (cVar4 = cVar.f6156f) == null) ? ((b) o.f6217h.get()).f6156f : cVar4));
        this.f6188l = cVar;
        this.f6189m = z;
        this.f6190n = z8;
    }

    public final c A() {
        c cVar = this.f6188l;
        if (cVar != null) {
            return cVar;
        }
        Object obj = o.f6217h.get();
        v4.d.l(obj, "currentGlobalSnapshot.get()");
        return (c) obj;
    }

    @Override // l0.c, l0.i
    public final void c() {
        c cVar;
        this.f6186c = true;
        if (!this.f6190n || (cVar = this.f6188l) == null) {
            return;
        }
        cVar.c();
    }

    @Override // l0.i
    public final int d() {
        return A().d();
    }

    @Override // l0.i
    public final m e() {
        return A().e();
    }

    @Override // l0.c, l0.i
    public final boolean g() {
        return A().g();
    }

    @Override // l0.c, l0.i
    public final void j(i iVar) {
        v4.d.m(iVar, "snapshot");
        w.a();
        throw null;
    }

    @Override // l0.c, l0.i
    public final void k(i iVar) {
        v4.d.m(iVar, "snapshot");
        w.a();
        throw null;
    }

    @Override // l0.c, l0.i
    public final void l() {
        A().l();
    }

    @Override // l0.c, l0.i
    public final void m(e0 e0Var) {
        v4.d.m(e0Var, "state");
        A().m(e0Var);
    }

    @Override // l0.i
    public final void p(int i9) {
        w.a();
        throw null;
    }

    @Override // l0.i
    public final void q(m mVar) {
        v4.d.m(mVar, "value");
        w.a();
        throw null;
    }

    @Override // l0.c, l0.i
    public final i r(i7.c cVar) {
        i7.c cVarJ = o.j(cVar, this.f6155e, true);
        return !this.f6189m ? o.g(A().r(null), cVarJ, true) : A().r(cVarJ);
    }

    @Override // l0.c
    public final q4.a t() {
        return A().t();
    }

    @Override // l0.c
    public final Set u() {
        return A().u();
    }

    @Override // l0.c
    public final void y(HashSet hashSet) {
        w.a();
        throw null;
    }

    @Override // l0.c
    public final c z(i7.c cVar, i7.c cVar2) {
        i7.c cVarJ = o.j(cVar, this.f6155e, true);
        i7.c cVarB = o.b(cVar2, this.f6156f);
        return !this.f6189m ? new i0(A().z(null, cVarB), cVarJ, cVarB, false, true) : A().z(cVarJ, cVarB);
    }
}

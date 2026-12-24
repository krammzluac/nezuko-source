package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class SavedStateHandleController implements t {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f1522s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final m0 f1523t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1524u;

    public SavedStateHandleController(String str, m0 m0Var) {
        this.f1522s = str;
        this.f1523t = m0Var;
    }

    public final void a(p pVar, t3.c cVar) {
        v4.d.m(cVar, "registry");
        v4.d.m(pVar, "lifecycle");
        if (!(!this.f1524u)) {
            throw new IllegalStateException("Already attached to lifecycleOwner".toString());
        }
        this.f1524u = true;
        pVar.a(this);
        cVar.c(this.f1522s, this.f1523t.f1568e);
    }

    @Override // androidx.lifecycle.t
    public final void f(v vVar, n nVar) {
        if (nVar == n.ON_DESTROY) {
            this.f1524u = false;
            vVar.getLifecycle().b(this);
        }
    }
}

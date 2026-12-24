package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class SavedStateHandleAttacher implements t {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final p0 f1521s;

    public SavedStateHandleAttacher(p0 p0Var) {
        this.f1521s = p0Var;
    }

    @Override // androidx.lifecycle.t
    public final void f(v vVar, n nVar) {
        if (nVar != n.ON_CREATE) {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + nVar).toString());
        }
        vVar.getLifecycle().b(this);
        p0 p0Var = this.f1521s;
        if (p0Var.f1583b) {
            return;
        }
        p0Var.f1584c = p0Var.f1582a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        p0Var.f1583b = true;
    }
}

package androidx.lifecycle;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends x0 implements w0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public t3.c f1525s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public p f1526t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Bundle f1527u;

    @Override // androidx.lifecycle.w0
    public final t0 a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        if (this.f1526t == null) {
            throw new UnsupportedOperationException("AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        t3.c cVar = this.f1525s;
        v4.d.j(cVar);
        p pVar = this.f1526t;
        v4.d.j(pVar);
        SavedStateHandleController savedStateHandleControllerB = o0.b(cVar, pVar, canonicalName, this.f1527u);
        m0 m0Var = savedStateHandleControllerB.f1523t;
        v4.d.m(m0Var, "handle");
        k3.i iVar = new k3.i(m0Var);
        iVar.c(savedStateHandleControllerB);
        return iVar;
    }

    @Override // androidx.lifecycle.x0
    public final void b(t0 t0Var) {
        t3.c cVar = this.f1525s;
        if (cVar != null) {
            p pVar = this.f1526t;
            v4.d.j(pVar);
            o0.a(t0Var, cVar, pVar);
        }
    }

    @Override // androidx.lifecycle.w0
    public final t0 d(Class cls, h3.d dVar) {
        String str = (String) dVar.f4814a.get(u0.f1600t);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        t3.c cVar = this.f1525s;
        if (cVar == null) {
            return new k3.i(o0.c(dVar));
        }
        v4.d.j(cVar);
        p pVar = this.f1526t;
        v4.d.j(pVar);
        SavedStateHandleController savedStateHandleControllerB = o0.b(cVar, pVar, str, this.f1527u);
        m0 m0Var = savedStateHandleControllerB.f1523t;
        v4.d.m(m0Var, "handle");
        k3.i iVar = new k3.i(m0Var);
        iVar.c(savedStateHandleControllerB);
        return iVar;
    }
}

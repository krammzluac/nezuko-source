package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultLifecycleObserverAdapter implements t {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final f f1515s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final t f1516t;

    public DefaultLifecycleObserverAdapter(f fVar, t tVar) {
        v4.d.m(fVar, "defaultLifecycleObserver");
        this.f1515s = fVar;
        this.f1516t = tVar;
    }

    @Override // androidx.lifecycle.t
    public final void f(v vVar, n nVar) {
        int i9 = g.f1549a[nVar.ordinal()];
        f fVar = this.f1515s;
        switch (i9) {
            case 1:
                fVar.d(vVar);
                break;
            case 2:
                fVar.j(vVar);
                break;
            case 3:
                fVar.b(vVar);
                break;
            case 4:
                fVar.h(vVar);
                break;
            case 5:
                fVar.i(vVar);
                break;
            case 6:
                fVar.c(vVar);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        t tVar = this.f1516t;
        if (tVar != null) {
            tVar.f(vVar, nVar);
        }
    }
}

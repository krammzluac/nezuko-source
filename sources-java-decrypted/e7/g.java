package e7;

import c7.j;
import c7.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends a {
    public g(c7.e eVar) {
        super(eVar);
        if (eVar != null && eVar.getContext() != k.f2744s) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext".toString());
        }
    }

    @Override // c7.e
    public final j getContext() {
        return k.f2744s;
    }
}

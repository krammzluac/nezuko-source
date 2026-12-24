package h3;

import androidx.lifecycle.t0;
import androidx.lifecycle.w0;

/* JADX INFO: loaded from: classes.dex */
public final class c implements w0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final e[] f4815s;

    public c(e... eVarArr) {
        v4.d.m(eVarArr, "initializers");
        this.f4815s = eVarArr;
    }

    @Override // androidx.lifecycle.w0
    public final t0 a(Class cls) {
        throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
    }

    @Override // androidx.lifecycle.w0
    public final t0 d(Class cls, d dVar) {
        t0 t0Var = null;
        for (e eVar : this.f4815s) {
            if (v4.d.c(eVar.f4816a, cls)) {
                Object objInvoke = eVar.f4817b.invoke(dVar);
                t0Var = objInvoke instanceof t0 ? (t0) objInvoke : null;
            }
        }
        if (t0Var != null) {
            return t0Var;
        }
        throw new IllegalArgumentException("No initializer set for given class ".concat(cls.getName()));
    }
}

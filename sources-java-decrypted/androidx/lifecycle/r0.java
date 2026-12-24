package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class r0 extends x0 implements w0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Application f1588s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final v0 f1589t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Bundle f1590u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final p f1591v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final t3.c f1592w;

    public r0(Application application, t3.e eVar, Bundle bundle) {
        v0 v0Var;
        v4.d.m(eVar, "owner");
        this.f1592w = eVar.getSavedStateRegistry();
        this.f1591v = eVar.getLifecycle();
        this.f1590u = bundle;
        this.f1588s = application;
        if (application != null) {
            if (v0.f1602w == null) {
                v0.f1602w = new v0(application);
            }
            v0Var = v0.f1602w;
            v4.d.j(v0Var);
        } else {
            v0Var = new v0(null);
        }
        this.f1589t = v0Var;
    }

    @Override // androidx.lifecycle.w0
    public final t0 a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return c(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.x0
    public final void b(t0 t0Var) {
        p pVar = this.f1591v;
        if (pVar != null) {
            t3.c cVar = this.f1592w;
            v4.d.j(cVar);
            o0.a(t0Var, cVar, pVar);
        }
    }

    public final t0 c(Class cls, String str) {
        p pVar = this.f1591v;
        if (pVar == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = b.class.isAssignableFrom(cls);
        Application application = this.f1588s;
        Constructor constructorA = s0.a(cls, (!zIsAssignableFrom || application == null) ? s0.f1595b : s0.f1594a);
        if (constructorA == null) {
            if (application != null) {
                return this.f1589t.a(cls);
            }
            if (u0.f1601u == null) {
                u0.f1601u = new u0();
            }
            u0 u0Var = u0.f1601u;
            v4.d.j(u0Var);
            return u0Var.a(cls);
        }
        t3.c cVar = this.f1592w;
        v4.d.j(cVar);
        SavedStateHandleController savedStateHandleControllerB = o0.b(cVar, pVar, str, this.f1590u);
        m0 m0Var = savedStateHandleControllerB.f1523t;
        t0 t0VarB = (!zIsAssignableFrom || application == null) ? s0.b(cls, constructorA, m0Var) : s0.b(cls, constructorA, application, m0Var);
        t0VarB.c(savedStateHandleControllerB);
        return t0VarB;
    }

    @Override // androidx.lifecycle.w0
    public final t0 d(Class cls, h3.d dVar) {
        u0 u0Var = u0.f1600t;
        LinkedHashMap linkedHashMap = dVar.f4814a;
        String str = (String) linkedHashMap.get(u0Var);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(o0.f1579a) == null || linkedHashMap.get(o0.f1580b) == null) {
            if (this.f1591v != null) {
                return c(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(u0.f1599s);
        boolean zIsAssignableFrom = b.class.isAssignableFrom(cls);
        Constructor constructorA = s0.a(cls, (!zIsAssignableFrom || application == null) ? s0.f1595b : s0.f1594a);
        if (constructorA == null) {
            return this.f1589t.d(cls, dVar);
        }
        return (!zIsAssignableFrom || application == null) ? s0.b(cls, constructorA, o0.c(dVar)) : s0.b(cls, constructorA, application, o0.c(dVar));
    }
}

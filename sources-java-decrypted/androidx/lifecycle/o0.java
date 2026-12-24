package androidx.lifecycle;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u0 f1579a = new u0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u0 f1580b = new u0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u0 f1581c = new u0();

    public static final void a(t0 t0Var, t3.c cVar, p pVar) {
        Object obj;
        v4.d.m(cVar, "registry");
        v4.d.m(pVar, "lifecycle");
        HashMap map = t0Var.f1596a;
        if (map == null) {
            obj = null;
        } else {
            synchronized (map) {
                obj = t0Var.f1596a.get("androidx.lifecycle.savedstate.vm.tag");
            }
        }
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) obj;
        if (savedStateHandleController == null || savedStateHandleController.f1524u) {
            return;
        }
        savedStateHandleController.a(pVar, cVar);
        f(pVar, cVar);
    }

    public static final SavedStateHandleController b(t3.c cVar, p pVar, String str, Bundle bundle) {
        Bundle bundleA = cVar.a(str);
        Class[] clsArr = m0.f1563f;
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, v1.s.l(bundleA, bundle));
        savedStateHandleController.a(pVar, cVar);
        f(pVar, cVar);
        return savedStateHandleController;
    }

    public static final m0 c(h3.d dVar) {
        u0 u0Var = f1579a;
        LinkedHashMap linkedHashMap = dVar.f4814a;
        t3.e eVar = (t3.e) linkedHashMap.get(u0Var);
        if (eVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        z0 z0Var = (z0) linkedHashMap.get(f1580b);
        if (z0Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) linkedHashMap.get(f1581c);
        String str = (String) linkedHashMap.get(u0.f1600t);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        t3.b bVarB = eVar.getSavedStateRegistry().b();
        p0 p0Var = bVarB instanceof p0 ? (p0) bVarB : null;
        if (p0Var == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        q0 q0VarE = e(z0Var);
        m0 m0Var = (m0) q0VarE.f1587d.get(str);
        if (m0Var != null) {
            return m0Var;
        }
        Class[] clsArr = m0.f1563f;
        if (!p0Var.f1583b) {
            p0Var.f1584c = p0Var.f1582a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
            p0Var.f1583b = true;
        }
        Bundle bundle2 = p0Var.f1584c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = p0Var.f1584c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = p0Var.f1584c;
        if (bundle5 != null && bundle5.isEmpty()) {
            p0Var.f1584c = null;
        }
        m0 m0VarL = v1.s.l(bundle3, bundle);
        q0VarE.f1587d.put(str, m0VarL);
        return m0VarL;
    }

    public static final void d(t3.e eVar) {
        v4.d.m(eVar, "<this>");
        o oVar = ((x) eVar.getLifecycle()).f1608c;
        if (oVar != o.f1574t && oVar != o.f1575u) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (eVar.getSavedStateRegistry().b() == null) {
            p0 p0Var = new p0(eVar.getSavedStateRegistry(), (z0) eVar);
            eVar.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider", p0Var);
            eVar.getLifecycle().a(new SavedStateHandleAttacher(p0Var));
        }
    }

    public static final q0 e(z0 z0Var) {
        v4.d.m(z0Var, "<this>");
        ArrayList arrayList = new ArrayList();
        Class clsA = j7.t.a(q0.class).a();
        v4.d.k(clsA, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        arrayList.add(new h3.e(clsA));
        h3.e[] eVarArr = (h3.e[]) arrayList.toArray(new h3.e[0]);
        return (q0) new d.e(z0Var, new h3.c((h3.e[]) Arrays.copyOf(eVarArr, eVarArr.length))).h(q0.class, "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static void f(final p pVar, final t3.c cVar) {
        o oVar = ((x) pVar).f1608c;
        if (oVar == o.f1574t || oVar.compareTo(o.f1576v) >= 0) {
            cVar.d();
        } else {
            pVar.a(new t() { // from class: androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1
                @Override // androidx.lifecycle.t
                public final void f(v vVar, n nVar) {
                    if (nVar == n.ON_START) {
                        pVar.b(this);
                        cVar.d();
                    }
                }
            });
        }
    }
}

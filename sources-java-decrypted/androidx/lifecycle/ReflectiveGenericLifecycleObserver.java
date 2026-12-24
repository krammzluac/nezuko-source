package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
class ReflectiveGenericLifecycleObserver implements t {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Object f1519s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final c f1520t;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.f1519s = obj;
        e eVar = e.f1546c;
        Class<?> cls = obj.getClass();
        c cVar = (c) eVar.f1547a.get(cls);
        this.f1520t = cVar == null ? eVar.a(cls, null) : cVar;
    }

    @Override // androidx.lifecycle.t
    public final void f(v vVar, n nVar) {
        HashMap map = this.f1520t.f1542a;
        List list = (List) map.get(nVar);
        Object obj = this.f1519s;
        c.a(list, vVar, nVar, obj);
        c.a((List) map.get(n.ON_ANY), vVar, nVar, obj);
    }
}

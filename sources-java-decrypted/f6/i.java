package f6;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class i implements d, h6.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final h f4380h = new h(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f4385e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f4387g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f4381a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f4382b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f4383c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f4384d = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReference f4386f = new AtomicReference();

    public i(List list, List list2, g gVar) {
        n nVar = new n();
        this.f4385e = nVar;
        this.f4387g = gVar;
        ArrayList<c> arrayList = new ArrayList();
        arrayList.add(c.b(nVar, n.class, i6.b.class, i6.a.class));
        arrayList.add(c.b(this, h6.a.class, new Class[0]));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar != null) {
                arrayList.add(cVar);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(it2.next());
        }
        ArrayList arrayList3 = new ArrayList();
        synchronized (this) {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((k6.a) it3.next()).get();
                    if (componentRegistrar != null) {
                        arrayList.addAll(this.f4387g.a(componentRegistrar));
                        it3.remove();
                    }
                } catch (o e9) {
                    it3.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e9);
                }
            }
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                for (Object obj : ((c) it4.next()).f4371b.toArray()) {
                    if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                        if (this.f4384d.contains(obj.toString())) {
                            it4.remove();
                            break;
                        }
                        this.f4384d.add(obj.toString());
                    }
                }
            }
            if (this.f4381a.isEmpty()) {
                i8.d.s(arrayList);
            } else {
                ArrayList arrayList4 = new ArrayList(this.f4381a.keySet());
                arrayList4.addAll(arrayList);
                i8.d.s(arrayList4);
            }
            for (c cVar2 : arrayList) {
                this.f4381a.put(cVar2, new p(new a6.c(this, 1, cVar2)));
            }
            arrayList3.addAll(h(arrayList));
            arrayList3.addAll(i());
            g();
        }
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            ((Runnable) it5.next()).run();
        }
        Boolean bool = (Boolean) this.f4386f.get();
        if (bool != null) {
            f(this.f4381a, bool.booleanValue());
        }
    }

    @Override // f6.d
    public final synchronized k6.a a(t tVar) {
        try {
            if (tVar == null) {
                throw new NullPointerException("Null interface requested.");
            }
        } catch (Throwable th) {
            throw th;
        }
        return (k6.a) this.f4382b.get(tVar);
    }

    @Override // f6.d
    public final Object b(Class cls) {
        return e(t.a(cls));
    }

    @Override // f6.d
    public final k6.a c(Class cls) {
        return a(t.a(cls));
    }

    @Override // f6.d
    public final Set d(t tVar) {
        return (Set) j(tVar).get();
    }

    @Override // f6.d
    public final Object e(t tVar) {
        k6.a aVarA = a(tVar);
        if (aVarA == null) {
            return null;
        }
        return aVarA.get();
    }

    public final void f(Map map, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : map.entrySet()) {
            c cVar = (c) entry.getKey();
            k6.a aVar = (k6.a) entry.getValue();
            int i9 = cVar.f4373d;
            if (i9 == 1 || (i9 == 2 && z)) {
                aVar.get();
            }
        }
        n nVar = this.f4385e;
        synchronized (nVar) {
            arrayDeque = nVar.f4397b;
            if (arrayDeque != null) {
                nVar.f4397b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                a2.a.v(it.next());
                throw null;
            }
        }
    }

    public final void g() {
        for (c cVar : this.f4381a.keySet()) {
            for (l lVar : cVar.f4372c) {
                if (lVar.f4394b == 2 && !this.f4383c.containsKey(lVar.f4393a)) {
                    HashMap map = this.f4383c;
                    t tVar = lVar.f4393a;
                    Set setEmptySet = Collections.emptySet();
                    q qVar = new q();
                    qVar.f4402b = null;
                    qVar.f4401a = Collections.newSetFromMap(new ConcurrentHashMap());
                    qVar.f4401a.addAll(setEmptySet);
                    map.put(tVar, qVar);
                } else if (this.f4382b.containsKey(lVar.f4393a)) {
                    continue;
                } else {
                    int i9 = lVar.f4394b;
                    if (i9 == 1) {
                        throw new m(String.format("Unsatisfied dependency for component %s: %s", cVar, lVar.f4393a));
                    }
                    if (i9 != 2) {
                        HashMap map2 = this.f4382b;
                        t tVar2 = lVar.f4393a;
                        g6.j jVar = r.f4403c;
                        h hVar = r.f4404d;
                        r rVar = new r();
                        rVar.f4405a = jVar;
                        rVar.f4406b = hVar;
                        map2.put(tVar2, rVar);
                    }
                }
            }
        }
    }

    public final ArrayList h(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.f4374e == 0) {
                k6.a aVar = (k6.a) this.f4381a.get(cVar);
                for (t tVar : cVar.f4371b) {
                    HashMap map = this.f4382b;
                    if (map.containsKey(tVar)) {
                        arrayList2.add(new q1.j((r) ((k6.a) map.get(tVar)), 5, aVar));
                    } else {
                        map.put(tVar, aVar);
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList i() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f4381a.entrySet()) {
            c cVar = (c) entry.getKey();
            if (cVar.f4374e != 0) {
                k6.a aVar = (k6.a) entry.getValue();
                for (t tVar : cVar.f4371b) {
                    if (!map.containsKey(tVar)) {
                        map.put(tVar, new HashSet());
                    }
                    ((Set) map.get(tVar)).add(aVar);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            Object key = entry2.getKey();
            HashMap map2 = this.f4383c;
            if (map2.containsKey(key)) {
                q qVar = (q) map2.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new q1.j(qVar, 6, (k6.a) it.next()));
                }
            } else {
                t tVar2 = (t) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                q qVar2 = new q();
                qVar2.f4402b = null;
                qVar2.f4401a = Collections.newSetFromMap(new ConcurrentHashMap());
                qVar2.f4401a.addAll(set);
                map2.put(tVar2, qVar2);
            }
        }
        return arrayList;
    }

    public final synchronized k6.a j(t tVar) {
        q qVar = (q) this.f4383c.get(tVar);
        if (qVar != null) {
            return qVar;
        }
        return f4380h;
    }
}

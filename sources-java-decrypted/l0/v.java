package l0;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class v implements Map, e0, k7.d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public u f6227s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final p f6228t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final p f6229u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final p f6230v;

    public v() {
        g0.c cVar = g0.c.f4432u;
        this.f6227s = new u(j6.d.f());
        this.f6228t = new p(this, 0);
        this.f6229u = new p(this, 1);
        this.f6230v = new p(this, 2);
    }

    public final u a() {
        u uVar = this.f6227s;
        v4.d.k(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return (u) o.r(uVar, this);
    }

    @Override // l0.e0
    public final f0 b() {
        return this.f6227s;
    }

    @Override // java.util.Map
    public final void clear() {
        i iVarI;
        u uVar = this.f6227s;
        v4.d.k(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        u uVar2 = (u) o.h(uVar);
        g0.c cVar = g0.c.f4432u;
        g0.c cVarF = j6.d.f();
        if (cVarF != uVar2.f6225c) {
            u uVar3 = this.f6227s;
            v4.d.k(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (o.f6211b) {
                iVarI = o.i();
                u uVar4 = (u) o.u(uVar3, this, iVarI);
                synchronized (w.f6231a) {
                    uVar4.f6225c = cVarF;
                    uVar4.f6226d++;
                }
            }
            o.m(iVarI, this);
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return a().f6225c.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return a().f6225c.containsValue(obj);
    }

    @Override // l0.e0
    public final void d(f0 f0Var) {
        this.f6227s = (u) f0Var;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.f6228t;
    }

    @Override // l0.e0
    public final /* synthetic */ f0 f(f0 f0Var, f0 f0Var2, f0 f0Var3) {
        return null;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return a().f6225c.get(obj);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return a().f6225c.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.f6229u;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        e0.e eVar;
        int i9;
        Object objPut;
        i iVarI;
        boolean z;
        do {
            Object obj3 = w.f6231a;
            synchronized (obj3) {
                u uVar = this.f6227s;
                v4.d.k(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                u uVar2 = (u) o.h(uVar);
                eVar = uVar2.f6225c;
                i9 = uVar2.f6226d;
            }
            v4.d.j(eVar);
            g0.e eVar2 = new g0.e((g0.c) eVar);
            objPut = eVar2.put(obj, obj2);
            g0.c cVarA = eVar2.a();
            if (v4.d.c(cVarA, eVar)) {
                break;
            }
            u uVar3 = this.f6227s;
            v4.d.k(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (o.f6211b) {
                iVarI = o.i();
                u uVar4 = (u) o.u(uVar3, this, iVarI);
                synchronized (obj3) {
                    if (uVar4.f6226d == i9) {
                        uVar4.c(cVarA);
                        z = true;
                        uVar4.f6226d++;
                    } else {
                        z = false;
                    }
                }
            }
            o.m(iVarI, this);
        } while (!z);
        return objPut;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0060 */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void putAll(Map map) {
        e0.e eVar;
        int i9;
        i iVarI;
        boolean z;
        v4.d.m(map, "from");
        do {
            Object obj = w.f6231a;
            synchronized (obj) {
                u uVar = this.f6227s;
                v4.d.k(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                u uVar2 = (u) o.h(uVar);
                eVar = uVar2.f6225c;
                i9 = uVar2.f6226d;
            }
            v4.d.j(eVar);
            g0.e eVar2 = new g0.e((g0.c) eVar);
            eVar2.putAll(map);
            g0.c cVarA = eVar2.a();
            if (v4.d.c(cVarA, eVar)) {
                return;
            }
            u uVar3 = this.f6227s;
            v4.d.k(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (o.f6211b) {
                iVarI = o.i();
                u uVar4 = (u) o.u(uVar3, this, iVarI);
                synchronized (obj) {
                    try {
                        if (uVar4.f6226d == i9) {
                            uVar4.c(cVarA);
                            z = true;
                            uVar4.f6226d++;
                        } else {
                            z = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            o.m(iVarI, this);
        } while (!z);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        e0.e eVar;
        int i9;
        Object objRemove;
        i iVarI;
        boolean z;
        do {
            Object obj2 = w.f6231a;
            synchronized (obj2) {
                u uVar = this.f6227s;
                v4.d.k(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                u uVar2 = (u) o.h(uVar);
                eVar = uVar2.f6225c;
                i9 = uVar2.f6226d;
            }
            v4.d.j(eVar);
            g0.e eVar2 = new g0.e((g0.c) eVar);
            objRemove = eVar2.remove(obj);
            g0.c cVarA = eVar2.a();
            if (v4.d.c(cVarA, eVar)) {
                break;
            }
            u uVar3 = this.f6227s;
            v4.d.k(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (o.f6211b) {
                iVarI = o.i();
                u uVar4 = (u) o.u(uVar3, this, iVarI);
                synchronized (obj2) {
                    if (uVar4.f6226d == i9) {
                        uVar4.c(cVarA);
                        z = true;
                        uVar4.f6226d++;
                    } else {
                        z = false;
                    }
                }
            }
            o.m(iVarI, this);
        } while (!z);
        return objRemove;
    }

    @Override // java.util.Map
    public final int size() {
        return a().f6225c.size();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f6230v;
    }
}

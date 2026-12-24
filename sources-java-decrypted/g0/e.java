package g0;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AbstractMap implements Map, k7.d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c f4438s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public s5.e f4439t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public n f4440u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Object f4441v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4442w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f4443x;

    public e(c cVar) {
        v4.d.m(cVar, "map");
        this.f4438s = cVar;
        this.f4439t = new s5.e(12);
        this.f4440u = cVar.f4433s;
        this.f4443x = cVar.f4434t;
    }

    public final c a() {
        n nVar = this.f4440u;
        c cVar = this.f4438s;
        if (nVar != cVar.f4433s) {
            this.f4439t = new s5.e(12);
            cVar = new c(this.f4440u, this.f4443x);
        }
        this.f4438s = cVar;
        return cVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Set entrySet() {
        return new g(0, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Set keySet() {
        return new g(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        n nVar = n.f4456e;
        v4.d.k(nVar, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.f4440u = nVar;
        d(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f4440u.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public final void d(int i9) {
        this.f4443x = i9;
        this.f4442w++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        return this.f4440u.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f4441v = null;
        this.f4440u = this.f4440u.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f4441v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        v4.d.m(map, "from");
        c cVarA = null;
        c cVar = map instanceof c ? (c) map : null;
        if (cVar == null) {
            e eVar = map instanceof e ? (e) map : null;
            if (eVar != null) {
                cVarA = eVar.a();
            }
        } else {
            cVarA = cVar;
        }
        if (cVarA == null) {
            super.putAll(map);
            return;
        }
        i0.a aVar = new i0.a();
        aVar.f5141a = 0;
        int i9 = this.f4443x;
        n nVar = this.f4440u;
        n nVar2 = cVarA.f4433s;
        v4.d.k(nVar2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.f4440u = nVar.m(nVar2, 0, aVar, this);
        int i10 = (cVarA.f4434t + i9) - aVar.f5141a;
        if (i9 != i10) {
            d(i10);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        this.f4441v = null;
        n nVarN = this.f4440u.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (nVarN == null) {
            n nVar = n.f4456e;
            v4.d.k(nVar, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
            nVarN = nVar;
        }
        this.f4440u = nVarN;
        return this.f4441v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f4443x;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new j(this);
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i9 = this.f4443x;
        n nVarO = this.f4440u.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (nVarO == null) {
            n nVar = n.f4456e;
            v4.d.k(nVar, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
            nVarO = nVar;
        }
        this.f4440u = nVarO;
        return i9 != this.f4443x;
    }
}

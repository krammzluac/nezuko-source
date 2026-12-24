package l0;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements List, k7.b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final s f6180s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f6181t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f6182u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f6183v;

    public h0(s sVar, int i9, int i10) {
        v4.d.m(sVar, "parentList");
        this.f6180s = sVar;
        this.f6181t = i9;
        this.f6182u = sVar.g();
        this.f6183v = i10 - i9;
    }

    @Override // java.util.List
    public final void add(int i9, Object obj) {
        b();
        int i10 = this.f6181t + i9;
        s sVar = this.f6180s;
        sVar.add(i10, obj);
        this.f6183v++;
        this.f6182u = sVar.g();
    }

    @Override // java.util.List
    public final boolean addAll(int i9, Collection collection) {
        v4.d.m(collection, "elements");
        b();
        int i10 = i9 + this.f6181t;
        s sVar = this.f6180s;
        boolean zAddAll = sVar.addAll(i10, collection);
        if (zAddAll) {
            this.f6183v = collection.size() + this.f6183v;
            this.f6182u = sVar.g();
        }
        return zAddAll;
    }

    public final void b() {
        if (this.f6180s.g() != this.f6182u) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x006d */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void clear() {
        int i9;
        e0.d dVar;
        i iVarI;
        boolean z;
        if (this.f6183v > 0) {
            b();
            s sVar = this.f6180s;
            int i10 = this.f6181t;
            int i11 = this.f6183v + i10;
            sVar.getClass();
            do {
                Object obj = t.f6224a;
                synchronized (obj) {
                    r rVar = sVar.f6223s;
                    v4.d.k(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                    r rVar2 = (r) o.h(rVar);
                    i9 = rVar2.f6222d;
                    dVar = rVar2.f6221c;
                }
                v4.d.j(dVar);
                f0.f fVarM = dVar.m();
                fVarM.subList(i10, i11).clear();
                e0.d dVarF = fVarM.f();
                if (v4.d.c(dVarF, dVar)) {
                    break;
                }
                r rVar3 = sVar.f6223s;
                v4.d.k(rVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                synchronized (o.f6211b) {
                    iVarI = o.i();
                    r rVar4 = (r) o.u(rVar3, sVar, iVarI);
                    synchronized (obj) {
                        try {
                            if (rVar4.f6222d == i9) {
                                rVar4.c(dVarF);
                                z = true;
                                rVar4.f6222d++;
                            } else {
                                z = false;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                o.m(iVarI, sVar);
            } while (!z);
            this.f6183v = 0;
            this.f6182u = this.f6180s.g();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        v4.d.m(collection, "elements");
        Collection collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i9) {
        b();
        t.a(i9, this.f6183v);
        return this.f6180s.get(this.f6181t + i9);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        b();
        int i9 = this.f6183v;
        int i10 = this.f6181t;
        Iterator it = v4.d.v0(i10, i9 + i10).iterator();
        while (it.hasNext()) {
            int iB = ((o7.d) it).b();
            if (v4.d.c(obj, this.f6180s.get(iB))) {
                return iB - i10;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f6183v == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        b();
        int i9 = this.f6183v;
        int i10 = this.f6181t;
        for (int i11 = (i9 + i10) - 1; i11 >= i10; i11--) {
            if (v4.d.c(obj, this.f6180s.get(i11))) {
                return i11 - i10;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final Object remove(int i9) {
        b();
        int i10 = this.f6181t + i9;
        s sVar = this.f6180s;
        Object objRemove = sVar.remove(i10);
        this.f6183v--;
        this.f6182u = sVar.g();
        return objRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        v4.d.m(collection, "elements");
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0073 */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean retainAll(Collection collection) {
        int i9;
        e0.d dVar;
        i iVarI;
        boolean z;
        v4.d.m(collection, "elements");
        b();
        s sVar = this.f6180s;
        int i10 = this.f6181t;
        int i11 = this.f6183v + i10;
        sVar.getClass();
        int size = sVar.size();
        do {
            Object obj = t.f6224a;
            synchronized (obj) {
                r rVar = sVar.f6223s;
                v4.d.k(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                r rVar2 = (r) o.h(rVar);
                i9 = rVar2.f6222d;
                dVar = rVar2.f6221c;
            }
            v4.d.j(dVar);
            f0.f fVarM = dVar.m();
            fVarM.subList(i10, i11).retainAll(collection);
            e0.d dVarF = fVarM.f();
            if (v4.d.c(dVarF, dVar)) {
                break;
            }
            r rVar3 = sVar.f6223s;
            v4.d.k(rVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (o.f6211b) {
                iVarI = o.i();
                r rVar4 = (r) o.u(rVar3, sVar, iVarI);
                synchronized (obj) {
                    try {
                        if (rVar4.f6222d == i9) {
                            rVar4.c(dVarF);
                            rVar4.f6222d++;
                            z = true;
                        } else {
                            z = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            o.m(iVarI, sVar);
        } while (!z);
        int size2 = size - sVar.size();
        if (size2 > 0) {
            this.f6182u = this.f6180s.g();
            this.f6183v -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i9, Object obj) {
        t.a(i9, this.f6183v);
        b();
        int i10 = i9 + this.f6181t;
        s sVar = this.f6180s;
        Object obj2 = sVar.set(i10, obj);
        this.f6182u = sVar.g();
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f6183v;
    }

    @Override // java.util.List
    public final List subList(int i9, int i10) {
        if (i9 < 0 || i9 > i10 || i10 > this.f6183v) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        b();
        int i11 = this.f6181t;
        return new h0(this.f6180s, i9 + i11, i10 + i11);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return j7.h.v(this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        b();
        int i9 = this.f6181t + this.f6183v;
        s sVar = this.f6180s;
        sVar.add(i9, obj);
        this.f6183v++;
        this.f6182u = sVar.g();
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        v4.d.m(collection, "elements");
        return addAll(this.f6183v, collection);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i9) {
        b();
        j7.q qVar = new j7.q();
        qVar.f5713s = i9 - 1;
        return new g0(qVar, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        v4.d.m(objArr, "array");
        return j7.h.w(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }
}

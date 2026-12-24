package l0;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class s implements List, e0, k7.b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public r f6223s;

    /* JADX WARN: Bottom block not found for handler: all -> 0x0051 */
    @Override // java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void add(int i9, Object obj) {
        int i10;
        e0.d dVar;
        i iVarI;
        boolean z;
        do {
            Object obj2 = t.f6224a;
            synchronized (obj2) {
                r rVar = this.f6223s;
                v4.d.k(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                r rVar2 = (r) o.h(rVar);
                i10 = rVar2.f6222d;
                dVar = rVar2.f6221c;
            }
            v4.d.j(dVar);
            e0.d dVarAdd = dVar.add(i9, obj);
            if (v4.d.c(dVarAdd, dVar)) {
                return;
            }
            r rVar3 = this.f6223s;
            v4.d.k(rVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (o.f6211b) {
                iVarI = o.i();
                r rVar4 = (r) o.u(rVar3, this, iVarI);
                synchronized (obj2) {
                    try {
                        if (rVar4.f6222d == i10) {
                            rVar4.c(dVarAdd);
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
            o.m(iVarI, this);
        } while (!z);
    }

    @Override // java.util.List
    public final boolean addAll(int i9, Collection collection) {
        v4.d.m(collection, "elements");
        return n(new r.f(i9, collection));
    }

    @Override // l0.e0
    public final f0 b() {
        return this.f6223s;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        i iVarI;
        r rVar = this.f6223s;
        v4.d.k(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        synchronized (o.f6211b) {
            iVarI = o.i();
            r rVar2 = (r) o.u(rVar, this, iVarI);
            synchronized (t.f6224a) {
                rVar2.c(f0.i.f4319t);
                rVar2.f6222d++;
            }
        }
        o.m(iVarI, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return h().f6221c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        v4.d.m(collection, "elements");
        return h().f6221c.containsAll(collection);
    }

    @Override // l0.e0
    public final void d(f0 f0Var) {
        f0Var.f6173b = this.f6223s;
        this.f6223s = (r) f0Var;
    }

    @Override // l0.e0
    public final /* synthetic */ f0 f(f0 f0Var, f0 f0Var2, f0 f0Var3) {
        return null;
    }

    public final int g() {
        r rVar = this.f6223s;
        v4.d.k(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return ((r) o.h(rVar)).f6222d;
    }

    @Override // java.util.List
    public final Object get(int i9) {
        return h().f6221c.get(i9);
    }

    public final r h() {
        r rVar = this.f6223s;
        v4.d.k(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return (r) o.r(rVar, this);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return h().f6221c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return h().f6221c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return h().f6221c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new a0(this, 0);
    }

    public final boolean n(i7.c cVar) {
        int i9;
        e0.d dVar;
        Object objInvoke;
        i iVarI;
        boolean z;
        do {
            Object obj = t.f6224a;
            synchronized (obj) {
                r rVar = this.f6223s;
                v4.d.k(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                r rVar2 = (r) o.h(rVar);
                i9 = rVar2.f6222d;
                dVar = rVar2.f6221c;
            }
            v4.d.j(dVar);
            f0.f fVarM = dVar.m();
            objInvoke = cVar.invoke(fVarM);
            e0.d dVarF = fVarM.f();
            if (v4.d.c(dVarF, dVar)) {
                break;
            }
            r rVar3 = this.f6223s;
            v4.d.k(rVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (o.f6211b) {
                iVarI = o.i();
                r rVar4 = (r) o.u(rVar3, this, iVarI);
                synchronized (obj) {
                    if (rVar4.f6222d == i9) {
                        rVar4.c(dVarF);
                        z = true;
                        rVar4.f6222d++;
                    } else {
                        z = false;
                    }
                }
            }
            o.m(iVarI, this);
        } while (!z);
        return ((Boolean) objInvoke).booleanValue();
    }

    @Override // java.util.List
    public final Object remove(int i9) {
        int i10;
        e0.d dVar;
        i iVarI;
        boolean z;
        Object obj = get(i9);
        do {
            Object obj2 = t.f6224a;
            synchronized (obj2) {
                r rVar = this.f6223s;
                v4.d.k(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                r rVar2 = (r) o.h(rVar);
                i10 = rVar2.f6222d;
                dVar = rVar2.f6221c;
            }
            v4.d.j(dVar);
            e0.d dVarL = dVar.l(i9);
            if (v4.d.c(dVarL, dVar)) {
                break;
            }
            r rVar3 = this.f6223s;
            v4.d.k(rVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (o.f6211b) {
                iVarI = o.i();
                r rVar4 = (r) o.u(rVar3, this, iVarI);
                synchronized (obj2) {
                    if (rVar4.f6222d == i10) {
                        rVar4.c(dVarL);
                        z = true;
                        rVar4.f6222d++;
                    } else {
                        z = false;
                    }
                }
            }
            o.m(iVarI, this);
        } while (!z);
        return obj;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0060 */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean removeAll(Collection collection) {
        int i9;
        e0.d dVar;
        int i10;
        i iVarI;
        v4.d.m(collection, "elements");
        do {
            Object obj = t.f6224a;
            synchronized (obj) {
                r rVar = this.f6223s;
                v4.d.k(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                r rVar2 = (r) o.h(rVar);
                i9 = rVar2.f6222d;
                dVar = rVar2.f6221c;
            }
            v4.d.j(dVar);
            i10 = 0;
            e0.d dVarK = ((f0.c) dVar).k(new f0.b(i10, collection));
            if (v4.d.c(dVarK, dVar)) {
                return false;
            }
            r rVar3 = this.f6223s;
            v4.d.k(rVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (o.f6211b) {
                iVarI = o.i();
                r rVar4 = (r) o.u(rVar3, this, iVarI);
                synchronized (obj) {
                    try {
                        if (rVar4.f6222d == i9) {
                            rVar4.c(dVarK);
                            rVar4.f6222d++;
                            i10 = 1;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            o.m(iVarI, this);
        } while (i10 == 0);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        v4.d.m(collection, "elements");
        return n(new f0.b(2, collection));
    }

    @Override // java.util.List
    public final Object set(int i9, Object obj) {
        int i10;
        e0.d dVar;
        i iVarI;
        boolean z;
        Object obj2 = get(i9);
        do {
            Object obj3 = t.f6224a;
            synchronized (obj3) {
                r rVar = this.f6223s;
                v4.d.k(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                r rVar2 = (r) o.h(rVar);
                i10 = rVar2.f6222d;
                dVar = rVar2.f6221c;
            }
            v4.d.j(dVar);
            e0.d dVar2 = dVar.set(i9, obj);
            if (v4.d.c(dVar2, dVar)) {
                break;
            }
            r rVar3 = this.f6223s;
            v4.d.k(rVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (o.f6211b) {
                iVarI = o.i();
                r rVar4 = (r) o.u(rVar3, this, iVarI);
                synchronized (obj3) {
                    if (rVar4.f6222d == i10) {
                        rVar4.c(dVar2);
                        z = true;
                        rVar4.f6222d++;
                    } else {
                        z = false;
                    }
                }
            }
            o.m(iVarI, this);
        } while (!z);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return h().f6221c.size();
    }

    @Override // java.util.List
    public final List subList(int i9, int i10) {
        if (i9 < 0 || i9 > i10 || i10 > size()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        return new h0(this, i9, i10);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return j7.h.v(this);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0058 */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean addAll(Collection collection) {
        int i9;
        e0.d dVar;
        boolean z;
        i iVarI;
        v4.d.m(collection, "elements");
        do {
            Object obj = t.f6224a;
            synchronized (obj) {
                r rVar = this.f6223s;
                v4.d.k(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                r rVar2 = (r) o.h(rVar);
                i9 = rVar2.f6222d;
                dVar = rVar2.f6221c;
            }
            v4.d.j(dVar);
            e0.d dVarAddAll = dVar.addAll(collection);
            z = false;
            if (v4.d.c(dVarAddAll, dVar)) {
                return false;
            }
            r rVar3 = this.f6223s;
            v4.d.k(rVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (o.f6211b) {
                iVarI = o.i();
                r rVar4 = (r) o.u(rVar3, this, iVarI);
                synchronized (obj) {
                    try {
                        if (rVar4.f6222d == i9) {
                            rVar4.c(dVarAddAll);
                            rVar4.f6222d++;
                            z = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            o.m(iVarI, this);
        } while (!z);
        return true;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i9) {
        return new a0(this, i9);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        v4.d.m(objArr, "array");
        return j7.h.w(this, objArr);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0053 */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean add(Object obj) {
        int i9;
        e0.d dVar;
        boolean z;
        i iVarI;
        do {
            Object obj2 = t.f6224a;
            synchronized (obj2) {
                r rVar = this.f6223s;
                v4.d.k(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                r rVar2 = (r) o.h(rVar);
                i9 = rVar2.f6222d;
                dVar = rVar2.f6221c;
            }
            v4.d.j(dVar);
            e0.d dVarAdd = dVar.add(obj);
            z = false;
            if (v4.d.c(dVarAdd, dVar)) {
                return false;
            }
            r rVar3 = this.f6223s;
            v4.d.k(rVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (o.f6211b) {
                iVarI = o.i();
                r rVar4 = (r) o.u(rVar3, this, iVarI);
                synchronized (obj2) {
                    try {
                        if (rVar4.f6222d == i9) {
                            rVar4.c(dVarAdd);
                            rVar4.f6222d++;
                            z = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            o.m(iVarI, this);
        } while (!z);
        return true;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x005d */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean remove(Object obj) {
        int i9;
        e0.d dVar;
        boolean z;
        i iVarI;
        do {
            Object obj2 = t.f6224a;
            synchronized (obj2) {
                r rVar = this.f6223s;
                v4.d.k(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                r rVar2 = (r) o.h(rVar);
                i9 = rVar2.f6222d;
                dVar = rVar2.f6221c;
            }
            v4.d.j(dVar);
            f0.c cVar = (f0.c) dVar;
            int iIndexOf = cVar.indexOf(obj);
            f0.c cVarL = cVar;
            if (iIndexOf != -1) {
                cVarL = cVar.l(iIndexOf);
            }
            z = false;
            if (v4.d.c(cVarL, dVar)) {
                return false;
            }
            r rVar3 = this.f6223s;
            v4.d.k(rVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (o.f6211b) {
                iVarI = o.i();
                r rVar4 = (r) o.u(rVar3, this, iVarI);
                synchronized (obj2) {
                    try {
                        if (rVar4.f6222d == i9) {
                            rVar4.c(cVarL);
                            rVar4.f6222d++;
                            z = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            o.m(iVarI, this);
        } while (!z);
        return true;
    }
}

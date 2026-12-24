package o;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Collection {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ i.d f6798s;

    public j(i.d dVar) {
        this.f6798s = dVar;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f6798s.d();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f6798s.i(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f6798s.g() == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new g(this.f6798s, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        i.d dVar = this.f6798s;
        int i9 = dVar.i(obj);
        if (i9 < 0) {
            return false;
        }
        dVar.k(i9);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        i.d dVar = this.f6798s;
        int iG = dVar.g();
        int i9 = 0;
        boolean z = false;
        while (i9 < iG) {
            if (collection.contains(dVar.e(i9, 1))) {
                dVar.k(i9);
                i9--;
                iG--;
                z = true;
            }
            i9++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        i.d dVar = this.f6798s;
        int iG = dVar.g();
        int i9 = 0;
        boolean z = false;
        while (i9 < iG) {
            if (!collection.contains(dVar.e(i9, 1))) {
                dVar.k(i9);
                i9--;
                iG--;
                z = true;
            }
            i9++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f6798s.g();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        i.d dVar = this.f6798s;
        int iG = dVar.g();
        Object[] objArr = new Object[iG];
        for (int i9 = 0; i9 < iG; i9++) {
            objArr[i9] = dVar.e(i9, 1);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.f6798s.t(1, objArr);
    }
}

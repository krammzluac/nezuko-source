package d0;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class e implements List, k7.b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final h f3801s;

    public e(h hVar) {
        v4.d.m(hVar, "vector");
        this.f3801s = hVar;
    }

    @Override // java.util.List
    public final void add(int i9, Object obj) {
        this.f3801s.a(i9, obj);
    }

    @Override // java.util.List
    public final boolean addAll(int i9, Collection collection) {
        v4.d.m(collection, "elements");
        return this.f3801s.e(i9, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f3801s.g();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f3801s.h(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        v4.d.m(collection, "elements");
        h hVar = this.f3801s;
        hVar.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!hVar.h(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i9) {
        j7.h.g(i9, this);
        return this.f3801s.f3807s[i9];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        h hVar = this.f3801s;
        int i9 = hVar.f3809u;
        if (i9 > 0) {
            Object[] objArr = hVar.f3807s;
            int i10 = 0;
            while (!v4.d.c(obj, objArr[i10])) {
                i10++;
                if (i10 >= i9) {
                }
            }
            return i10;
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f3801s.j();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new g(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        h hVar = this.f3801s;
        int i9 = hVar.f3809u;
        if (i9 > 0) {
            int i10 = i9 - 1;
            Object[] objArr = hVar.f3807s;
            while (!v4.d.c(obj, objArr[i10])) {
                i10--;
                if (i10 < 0) {
                }
            }
            return i10;
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new g(0, this);
    }

    @Override // java.util.List
    public final Object remove(int i9) {
        j7.h.g(i9, this);
        return this.f3801s.m(i9);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        v4.d.m(collection, "elements");
        h hVar = this.f3801s;
        hVar.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        int i9 = hVar.f3809u;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            hVar.l(it.next());
        }
        return i9 != hVar.f3809u;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        v4.d.m(collection, "elements");
        h hVar = this.f3801s;
        hVar.getClass();
        int i9 = hVar.f3809u;
        for (int i10 = i9 - 1; -1 < i10; i10--) {
            if (!collection.contains(hVar.f3807s[i10])) {
                hVar.m(i10);
            }
        }
        return i9 != hVar.f3809u;
    }

    @Override // java.util.List
    public final Object set(int i9, Object obj) {
        j7.h.g(i9, this);
        Object[] objArr = this.f3801s.f3807s;
        Object obj2 = objArr[i9];
        objArr[i9] = obj;
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f3801s.f3809u;
    }

    @Override // java.util.List
    public final List subList(int i9, int i10) {
        j7.h.h(i9, i10, this);
        return new f(i9, i10, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return j7.h.v(this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.f3801s.b(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        v4.d.m(collection, "elements");
        h hVar = this.f3801s;
        hVar.getClass();
        return hVar.e(hVar.f3809u, collection);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i9) {
        return new g(i9, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f3801s.l(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        v4.d.m(objArr, "array");
        return j7.h.w(this, objArr);
    }
}

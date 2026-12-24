package d0;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class f implements List, k7.b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final List f3802s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f3803t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3804u;

    public f(int i9, int i10, List list) {
        v4.d.m(list, "list");
        this.f3802s = list;
        this.f3803t = i9;
        this.f3804u = i10;
    }

    @Override // java.util.List
    public final void add(int i9, Object obj) {
        this.f3802s.add(i9 + this.f3803t, obj);
        this.f3804u++;
    }

    @Override // java.util.List
    public final boolean addAll(int i9, Collection collection) {
        v4.d.m(collection, "elements");
        this.f3802s.addAll(i9 + this.f3803t, collection);
        this.f3804u = collection.size() + this.f3804u;
        return collection.size() > 0;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i9 = this.f3804u - 1;
        int i10 = this.f3803t;
        if (i10 <= i9) {
            while (true) {
                this.f3802s.remove(i9);
                if (i9 == i10) {
                    break;
                } else {
                    i9--;
                }
            }
        }
        this.f3804u = i10;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        int i9 = this.f3804u;
        for (int i10 = this.f3803t; i10 < i9; i10++) {
            if (v4.d.c(this.f3802s.get(i10), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        v4.d.m(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i9) {
        j7.h.g(i9, this);
        return this.f3802s.get(i9 + this.f3803t);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int i9 = this.f3804u;
        int i10 = this.f3803t;
        for (int i11 = i10; i11 < i9; i11++) {
            if (v4.d.c(this.f3802s.get(i11), obj)) {
                return i11 - i10;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f3804u == this.f3803t;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new g(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i9 = this.f3804u - 1;
        int i10 = this.f3803t;
        if (i10 > i9) {
            return -1;
        }
        while (!v4.d.c(this.f3802s.get(i9), obj)) {
            if (i9 == i10) {
                return -1;
            }
            i9--;
        }
        return i9 - i10;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new g(0, this);
    }

    @Override // java.util.List
    public final Object remove(int i9) {
        j7.h.g(i9, this);
        Object objRemove = this.f3802s.remove(i9 + this.f3803t);
        this.f3804u--;
        return objRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        v4.d.m(collection, "elements");
        int i9 = this.f3804u;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return i9 != this.f3804u;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        v4.d.m(collection, "elements");
        int i9 = this.f3804u;
        int i10 = i9 - 1;
        int i11 = this.f3803t;
        if (i11 <= i10) {
            while (true) {
                List list = this.f3802s;
                if (!collection.contains(list.get(i10))) {
                    list.remove(i10);
                    this.f3804u--;
                }
                if (i10 == i11) {
                    break;
                }
                i10--;
            }
        }
        return i9 != this.f3804u;
    }

    @Override // java.util.List
    public final Object set(int i9, Object obj) {
        j7.h.g(i9, this);
        return this.f3802s.set(i9 + this.f3803t, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f3804u - this.f3803t;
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
        int i9 = this.f3804u;
        this.f3804u = i9 + 1;
        this.f3802s.add(i9, obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        v4.d.m(collection, "elements");
        this.f3802s.addAll(this.f3804u, collection);
        this.f3804u = collection.size() + this.f3804u;
        return collection.size() > 0;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i9) {
        return new g(i9, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i9 = this.f3804u;
        for (int i10 = this.f3803t; i10 < i9; i10++) {
            List list = this.f3802s;
            if (v4.d.c(list.get(i10), obj)) {
                list.remove(i10);
                this.f3804u--;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        v4.d.m(objArr, "array");
        return j7.h.w(this, objArr);
    }
}

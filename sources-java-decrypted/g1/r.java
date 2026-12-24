package g1;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* JADX INFO: loaded from: classes.dex */
public final class r implements List, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f4581s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f4582t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ s f4583u;

    public r(s sVar, int i9, int i10) {
        this.f4583u = sVar;
        this.f4581s = i9;
        this.f4582t = i10;
    }

    @Override // java.util.List
    public final void add(int i9, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i9, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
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
        return this.f4583u.f4585s[i9 + this.f4581s];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int i9 = this.f4581s;
        int i10 = this.f4582t;
        if (i9 > i10) {
            return -1;
        }
        int i11 = i9;
        while (!v4.d.c(this.f4583u.f4585s[i11], obj)) {
            if (i11 == i10) {
                return -1;
            }
            i11++;
        }
        return i11 - i9;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i9 = this.f4581s;
        return new q(this.f4583u, i9, i9, this.f4582t);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i9 = this.f4582t;
        int i10 = this.f4581s;
        if (i10 > i9) {
            return -1;
        }
        while (!v4.d.c(this.f4583u.f4585s[i9], obj)) {
            if (i9 == i10) {
                return -1;
            }
            i9--;
        }
        return i9 - i10;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        int i9 = this.f4581s;
        return new q(this.f4583u, i9, i9, this.f4582t);
    }

    @Override // java.util.List
    public final Object remove(int i9) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final Object set(int i9, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f4582t - this.f4581s;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i9, int i10) {
        int i11 = this.f4581s;
        return new r(this.f4583u, i9 + i11, i11 + i10);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return j7.h.v(this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i9) {
        int i10 = this.f4581s;
        int i11 = this.f4582t;
        return new q(this.f4583u, i9 + i10, i10, i11);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        v4.d.m(objArr, "array");
        return j7.h.w(this, objArr);
    }
}

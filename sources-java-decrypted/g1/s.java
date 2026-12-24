package g1;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* JADX INFO: loaded from: classes.dex */
public final class s implements List, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Object[] f4585s = new Object[16];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long[] f4586t = new long[16];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4587u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4588v;

    @Override // java.util.List
    public final void add(int i9, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i9, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final long b() {
        long jA = h.a(Float.POSITIVE_INFINITY, false);
        int i9 = this.f4587u + 1;
        int iK = v4.d.K(this);
        if (i9 <= iK) {
            while (true) {
                long j5 = this.f4586t[i9];
                boolean z = ((int) (j5 & 4294967295L)) != 0;
                if (z == (((int) (jA & 4294967295L)) != 0) ? ((int) Math.signum(Float.intBitsToFloat((int) (j5 >> 32)) - Float.intBitsToFloat((int) (jA >> 32)))) < 0 : z) {
                    jA = j5;
                }
                if (Float.intBitsToFloat((int) (jA >> 32)) < 0.0f && ((int) (jA & 4294967295L)) != 0) {
                    return jA;
                }
                if (i9 != iK) {
                    i9++;
                }
            }
        }
        return jA;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f4587u = -1;
        f();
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

    public final void d(Object obj, float f9, boolean z, i7.a aVar) {
        int i9 = this.f4587u;
        int i10 = i9 + 1;
        this.f4587u = i10;
        Object[] objArr = this.f4585s;
        if (i10 >= objArr.length) {
            int length = objArr.length + 16;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, length);
            v4.d.l(objArrCopyOf, "copyOf(this, newSize)");
            this.f4585s = objArrCopyOf;
            long[] jArrCopyOf = Arrays.copyOf(this.f4586t, length);
            v4.d.l(jArrCopyOf, "copyOf(this, newSize)");
            this.f4586t = jArrCopyOf;
        }
        Object[] objArr2 = this.f4585s;
        int i11 = this.f4587u;
        objArr2[i11] = obj;
        this.f4586t[i11] = h.a(f9, z);
        f();
        aVar.invoke();
        this.f4587u = i9;
    }

    public final void f() {
        int i9 = this.f4587u + 1;
        int iK = v4.d.K(this);
        if (i9 <= iK) {
            while (true) {
                this.f4585s[i9] = null;
                if (i9 == iK) {
                    break;
                } else {
                    i9++;
                }
            }
        }
        this.f4588v = this.f4587u + 1;
    }

    @Override // java.util.List
    public final Object get(int i9) {
        return this.f4585s[i9];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int iK = v4.d.K(this);
        if (iK < 0) {
            return -1;
        }
        int i9 = 0;
        while (!v4.d.c(this.f4585s[i9], obj)) {
            if (i9 == iK) {
                return -1;
            }
            i9++;
        }
        return i9;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f4588v == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new q(this, 0, 7);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        for (int iK = v4.d.K(this); -1 < iK; iK--) {
            if (v4.d.c(this.f4585s[iK], obj)) {
                return iK;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new q(this, 0, 7);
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
        return this.f4588v;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i9, int i10) {
        return new r(this, i9, i10);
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
        return new q(this, i9, 6);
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

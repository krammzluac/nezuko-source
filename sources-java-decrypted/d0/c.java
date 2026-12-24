package d0;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import o.m;
import z6.k;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Set, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3795s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object[] f3796t = new Object[16];

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        int iB;
        v4.d.m(obj, "value");
        if (this.f3795s > 0) {
            iB = b(obj);
            if (iB >= 0) {
                return false;
            }
        } else {
            iB = -1;
        }
        int i9 = -(iB + 1);
        int i10 = this.f3795s;
        Object[] objArr = this.f3796t;
        if (i10 == objArr.length) {
            Object[] objArr2 = new Object[objArr.length * 2];
            k.D(i9 + 1, i9, i10, objArr, objArr2);
            k.F(this.f3796t, objArr2, 0, i9, 6);
            this.f3796t = objArr2;
        } else {
            k.D(i9 + 1, i9, i10, objArr, objArr);
        }
        this.f3796t[i9] = obj;
        this.f3795s++;
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final int b(Object obj) {
        int i9 = this.f3795s - 1;
        int iIdentityHashCode = System.identityHashCode(obj);
        int i10 = 0;
        while (i10 <= i9) {
            int i11 = (i10 + i9) >>> 1;
            Object obj2 = get(i11);
            int iIdentityHashCode2 = System.identityHashCode(obj2);
            if (iIdentityHashCode2 < iIdentityHashCode) {
                i10 = i11 + 1;
            } else {
                if (iIdentityHashCode2 <= iIdentityHashCode) {
                    if (obj2 == obj) {
                        return i11;
                    }
                    for (int i12 = i11 - 1; -1 < i12; i12--) {
                        Object obj3 = this.f3796t[i12];
                        if (obj3 == obj) {
                            return i12;
                        }
                        if (System.identityHashCode(obj3) != iIdentityHashCode) {
                            break;
                        }
                    }
                    int i13 = i11 + 1;
                    int i14 = this.f3795s;
                    while (i13 < i14) {
                        Object obj4 = this.f3796t[i13];
                        if (obj4 == obj) {
                            return i13;
                        }
                        i13++;
                        if (System.identityHashCode(obj4) != iIdentityHashCode) {
                            return -i13;
                        }
                    }
                    return -(this.f3795s + 1);
                }
                i9 = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        k.H(this.f3796t);
        this.f3795s = 0;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return obj != null && b(obj) >= 0;
    }

    @Override // java.util.Set, java.util.Collection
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

    public final Object get(int i9) {
        if (i9 >= 0 && i9 < this.f3795s) {
            Object obj = this.f3796t[i9];
            v4.d.k(obj, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
            return obj;
        }
        throw new IndexOutOfBoundsException("Index " + i9 + ", size " + this.f3795s);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f3795s == 0;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new m(1, this);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        int iB;
        if (obj == null || (iB = b(obj)) < 0) {
            return false;
        }
        int i9 = this.f3795s;
        if (iB < i9 - 1) {
            Object[] objArr = this.f3796t;
            k.D(iB, iB + 1, i9, objArr, objArr);
        }
        int i10 = this.f3795s - 1;
        this.f3795s = i10;
        this.f3796t[i10] = null;
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f3795s;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return j7.h.v(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        v4.d.m(objArr, "array");
        return j7.h.w(this, objArr);
    }
}

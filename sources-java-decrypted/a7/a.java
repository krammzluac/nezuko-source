package a7;

import androidx.fragment.app.n0;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import l0.a0;
import v4.d;
import w4.c6;
import z6.f;
import z6.k;

/* JADX INFO: loaded from: classes.dex */
public final class a extends f implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Object[] f363s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f364t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f365u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f366v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final a f367w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final a f368x;

    public a(Object[] objArr, int i9, int i10, boolean z, a aVar, a aVar2) {
        this.f363s = objArr;
        this.f364t = i9;
        this.f365u = i10;
        this.f366v = z;
        this.f367w = aVar;
        this.f368x = aVar2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i9, Object obj) {
        h();
        n0.g(i9, this.f365u);
        g(this.f364t + i9, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i9, Collection collection) {
        d.m(collection, "elements");
        h();
        n0.g(i9, this.f365u);
        int size = collection.size();
        f(this.f364t + i9, size, collection);
        return size > 0;
    }

    @Override // z6.f
    public final int b() {
        return this.f365u;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        p(this.f364t, this.f365u);
    }

    @Override // z6.f
    public final Object d(int i9) {
        h();
        n0.f(i9, this.f365u);
        return o(this.f364t + i9);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            Object[] objArr = this.f363s;
            int i9 = this.f365u;
            if (i9 != list.size()) {
                return false;
            }
            for (int i10 = 0; i10 < i9; i10++) {
                if (!d.c(objArr[this.f364t + i10], list.get(i10))) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void f(int i9, int i10, Collection collection) {
        a aVar = this.f367w;
        if (aVar != null) {
            aVar.f(i9, i10, collection);
            this.f363s = aVar.f363s;
            this.f365u += i10;
        } else {
            n(i9, i10);
            Iterator it = collection.iterator();
            for (int i11 = 0; i11 < i10; i11++) {
                this.f363s[i9 + i11] = it.next();
            }
        }
    }

    public final void g(int i9, Object obj) {
        a aVar = this.f367w;
        if (aVar == null) {
            n(i9, 1);
            this.f363s[i9] = obj;
        } else {
            aVar.g(i9, obj);
            this.f363s = aVar.f363s;
            this.f365u++;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i9) {
        n0.f(i9, this.f365u);
        return this.f363s[this.f364t + i9];
    }

    public final void h() {
        a aVar;
        if (this.f366v || ((aVar = this.f368x) != null && aVar.f366v)) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.f363s;
        int i9 = this.f365u;
        int iHashCode = 1;
        for (int i10 = 0; i10 < i9; i10++) {
            Object obj = objArr[this.f364t + i10];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i9 = 0; i9 < this.f365u; i9++) {
            if (d.c(this.f363s[this.f364t + i9], obj)) {
                return i9;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f365u == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new a0(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i9 = this.f365u - 1; i9 >= 0; i9--) {
            if (d.c(this.f363s[this.f364t + i9], obj)) {
                return i9;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return new a0(this, 0);
    }

    public final void n(int i9, int i10) {
        int i11 = this.f365u + i10;
        if (this.f367w != null) {
            throw new IllegalStateException();
        }
        if (i11 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f363s;
        if (i11 > objArr.length) {
            int length = objArr.length;
            int i12 = length + (length >> 1);
            if (i12 - i11 < 0) {
                i12 = i11;
            }
            if (i12 - 2147483639 > 0) {
                i12 = i11 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            d.m(objArr, "<this>");
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i12);
            d.l(objArrCopyOf, "copyOf(this, newSize)");
            this.f363s = objArrCopyOf;
        }
        Object[] objArr2 = this.f363s;
        k.D(i9 + i10, i9, this.f364t + this.f365u, objArr2, objArr2);
        this.f365u += i10;
    }

    public final Object o(int i9) {
        a aVar = this.f367w;
        if (aVar != null) {
            Object objO = aVar.o(i9);
            this.f365u--;
            return objO;
        }
        Object[] objArr = this.f363s;
        Object obj = objArr[i9];
        int i10 = this.f365u;
        int i11 = this.f364t;
        k.D(i9, i9 + 1, i10 + i11, objArr, objArr);
        Object[] objArr2 = this.f363s;
        int i12 = (i11 + this.f365u) - 1;
        d.m(objArr2, "<this>");
        objArr2[i12] = null;
        this.f365u--;
        return obj;
    }

    public final void p(int i9, int i10) {
        a aVar = this.f367w;
        if (aVar != null) {
            aVar.p(i9, i10);
        } else {
            Object[] objArr = this.f363s;
            k.D(i9, i9 + i10, this.f365u, objArr, objArr);
            Object[] objArr2 = this.f363s;
            int i11 = this.f365u;
            d.m(objArr2, "<this>");
            for (int i12 = i11 - i10; i12 < i11; i12++) {
                objArr2[i12] = null;
            }
        }
        this.f365u -= i10;
    }

    public final int q(int i9, int i10, Collection collection, boolean z) {
        a aVar = this.f367w;
        if (aVar != null) {
            int iQ = aVar.q(i9, i10, collection, z);
            this.f365u -= iQ;
            return iQ;
        }
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            int i13 = i9 + i11;
            if (collection.contains(this.f363s[i13]) == z) {
                Object[] objArr = this.f363s;
                i11++;
                objArr[i12 + i9] = objArr[i13];
                i12++;
            } else {
                i11++;
            }
        }
        int i14 = i10 - i12;
        Object[] objArr2 = this.f363s;
        k.D(i9 + i12, i10 + i9, this.f365u, objArr2, objArr2);
        Object[] objArr3 = this.f363s;
        int i15 = this.f365u;
        d.m(objArr3, "<this>");
        for (int i16 = i15 - i14; i16 < i15; i16++) {
            objArr3[i16] = null;
        }
        this.f365u -= i14;
        return i14;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        h();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            d(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        d.m(collection, "elements");
        h();
        return q(this.f364t, this.f365u, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        d.m(collection, "elements");
        h();
        return q(this.f364t, this.f365u, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i9, Object obj) {
        h();
        n0.f(i9, this.f365u);
        Object[] objArr = this.f363s;
        int i10 = this.f364t + i9;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i9, int i10) {
        n0.h(i9, i10, this.f365u);
        Object[] objArr = this.f363s;
        int i11 = this.f364t + i9;
        int i12 = i10 - i9;
        boolean z = this.f366v;
        a aVar = this.f368x;
        return new a(objArr, i11, i12, z, this, aVar == null ? this : aVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        Object[] objArr = this.f363s;
        int i9 = this.f365u;
        int i10 = this.f364t;
        int i11 = i9 + i10;
        d.m(objArr, "<this>");
        c6.f(i11, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i10, i11);
        d.l(objArrCopyOfRange, "copyOfRange(this, fromIndex, toIndex)");
        return objArrCopyOfRange;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        Object[] objArr = this.f363s;
        int i9 = this.f365u;
        StringBuilder sb = new StringBuilder((i9 * 3) + 2);
        sb.append("[");
        for (int i10 = 0; i10 < i9; i10++) {
            if (i10 > 0) {
                sb.append(", ");
            }
            sb.append(objArr[this.f364t + i10]);
        }
        sb.append("]");
        String string = sb.toString();
        d.l(string, "sb.toString()");
        return string;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        h();
        g(this.f364t + this.f365u, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        d.m(collection, "elements");
        h();
        int size = collection.size();
        f(this.f364t + this.f365u, size, collection);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i9) {
        n0.g(i9, this.f365u);
        return new a0(this, i9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        d.m(objArr, "destination");
        int length = objArr.length;
        int i9 = this.f365u;
        int i10 = this.f364t;
        if (length < i9) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f363s, i10, i9 + i10, objArr.getClass());
            d.l(objArrCopyOfRange, "copyOfRange(array, offse…h, destination.javaClass)");
            return objArrCopyOfRange;
        }
        k.D(0, i10, i9 + i10, this.f363s, objArr);
        int length2 = objArr.length;
        int i11 = this.f365u;
        if (length2 > i11) {
            objArr[i11] = null;
        }
        return objArr;
    }
}

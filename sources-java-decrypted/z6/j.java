package z6;

import androidx.fragment.app.n0;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class j extends f {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Object[] f11096v = new Object[0];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f11097s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object[] f11098t = f11096v;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f11099u;

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i9, Object obj) {
        int length;
        n0.g(i9, this.f11099u);
        int i10 = this.f11099u;
        if (i9 == i10) {
            g(obj);
            return;
        }
        if (i9 == 0) {
            f(obj);
            return;
        }
        n(i10 + 1);
        int iQ = q(this.f11097s + i9);
        int i11 = this.f11099u;
        if (i9 < ((i11 + 1) >> 1)) {
            if (iQ == 0) {
                Object[] objArr = this.f11098t;
                v4.d.m(objArr, "<this>");
                iQ = objArr.length;
            }
            int i12 = iQ - 1;
            int i13 = this.f11097s;
            if (i13 == 0) {
                Object[] objArr2 = this.f11098t;
                v4.d.m(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i13 - 1;
            }
            int i14 = this.f11097s;
            Object[] objArr3 = this.f11098t;
            if (i12 >= i14) {
                objArr3[length] = objArr3[i14];
                k.D(i14, i14 + 1, i12 + 1, objArr3, objArr3);
            } else {
                k.D(i14 - 1, i14, objArr3.length, objArr3, objArr3);
                Object[] objArr4 = this.f11098t;
                objArr4[objArr4.length - 1] = objArr4[0];
                k.D(0, 1, i12 + 1, objArr4, objArr4);
            }
            this.f11098t[i12] = obj;
            this.f11097s = length;
        } else {
            int iQ2 = q(i11 + this.f11097s);
            Object[] objArr5 = this.f11098t;
            if (iQ < iQ2) {
                k.D(iQ + 1, iQ, iQ2, objArr5, objArr5);
            } else {
                k.D(1, 0, iQ2, objArr5, objArr5);
                Object[] objArr6 = this.f11098t;
                objArr6[0] = objArr6[objArr6.length - 1];
                k.D(iQ + 1, iQ, objArr6.length - 1, objArr6, objArr6);
            }
            this.f11098t[iQ] = obj;
        }
        this.f11099u++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i9, Collection collection) {
        v4.d.m(collection, "elements");
        n0.g(i9, this.f11099u);
        if (collection.isEmpty()) {
            return false;
        }
        int i10 = this.f11099u;
        if (i9 == i10) {
            return addAll(collection);
        }
        n(collection.size() + i10);
        int iQ = q(this.f11099u + this.f11097s);
        int iQ2 = q(this.f11097s + i9);
        int size = collection.size();
        if (i9 < ((this.f11099u + 1) >> 1)) {
            int i11 = this.f11097s;
            int length = i11 - size;
            if (iQ2 < i11) {
                Object[] objArr = this.f11098t;
                k.D(length, i11, objArr.length, objArr, objArr);
                Object[] objArr2 = this.f11098t;
                if (size >= iQ2) {
                    k.D(objArr2.length - size, 0, iQ2, objArr2, objArr2);
                } else {
                    k.D(objArr2.length - size, 0, size, objArr2, objArr2);
                    Object[] objArr3 = this.f11098t;
                    k.D(0, size, iQ2, objArr3, objArr3);
                }
            } else if (length >= 0) {
                Object[] objArr4 = this.f11098t;
                k.D(length, i11, iQ2, objArr4, objArr4);
            } else {
                Object[] objArr5 = this.f11098t;
                length += objArr5.length;
                int i12 = iQ2 - i11;
                int length2 = objArr5.length - length;
                if (length2 >= i12) {
                    k.D(length, i11, iQ2, objArr5, objArr5);
                } else {
                    k.D(length, i11, i11 + length2, objArr5, objArr5);
                    Object[] objArr6 = this.f11098t;
                    k.D(0, this.f11097s + length2, iQ2, objArr6, objArr6);
                }
            }
            this.f11097s = length;
            iQ2 -= size;
            if (iQ2 < 0) {
                iQ2 += this.f11098t.length;
            }
        } else {
            int length3 = iQ2 + size;
            if (iQ2 < iQ) {
                int i13 = size + iQ;
                Object[] objArr7 = this.f11098t;
                if (i13 <= objArr7.length) {
                    k.D(length3, iQ2, iQ, objArr7, objArr7);
                } else if (length3 >= objArr7.length) {
                    length3 -= objArr7.length;
                    k.D(length3, iQ2, iQ, objArr7, objArr7);
                } else {
                    int length4 = iQ - (i13 - objArr7.length);
                    k.D(0, length4, iQ, objArr7, objArr7);
                    Object[] objArr8 = this.f11098t;
                    k.D(length3, iQ2, length4, objArr8, objArr8);
                }
            } else {
                Object[] objArr9 = this.f11098t;
                k.D(size, 0, iQ, objArr9, objArr9);
                Object[] objArr10 = this.f11098t;
                if (length3 >= objArr10.length) {
                    k.D(length3 - objArr10.length, iQ2, objArr10.length, objArr10, objArr10);
                } else {
                    k.D(0, objArr10.length - size, objArr10.length, objArr10, objArr10);
                    Object[] objArr11 = this.f11098t;
                    k.D(length3, iQ2, objArr11.length - size, objArr11, objArr11);
                }
            }
        }
        h(iQ2, collection);
        return true;
    }

    @Override // z6.f
    public final int b() {
        return this.f11099u;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int iQ = q(this.f11099u + this.f11097s);
        int i9 = this.f11097s;
        if (i9 < iQ) {
            k.G(i9, iQ, this.f11098t);
        } else if (!isEmpty()) {
            Object[] objArr = this.f11098t;
            k.G(this.f11097s, objArr.length, objArr);
            k.G(0, iQ, this.f11098t);
        }
        this.f11097s = 0;
        this.f11099u = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // z6.f
    public final Object d(int i9) {
        n0.f(i9, this.f11099u);
        if (i9 == v4.d.K(this)) {
            return s();
        }
        if (i9 == 0) {
            return r();
        }
        int iQ = q(this.f11097s + i9);
        Object[] objArr = this.f11098t;
        Object obj = objArr[iQ];
        if (i9 < (this.f11099u >> 1)) {
            int i10 = this.f11097s;
            if (iQ >= i10) {
                k.D(i10 + 1, i10, iQ, objArr, objArr);
            } else {
                k.D(1, 0, iQ, objArr, objArr);
                Object[] objArr2 = this.f11098t;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i11 = this.f11097s;
                k.D(i11 + 1, i11, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f11098t;
            int i12 = this.f11097s;
            objArr3[i12] = null;
            this.f11097s = o(i12);
        } else {
            int iQ2 = q(v4.d.K(this) + this.f11097s);
            Object[] objArr4 = this.f11098t;
            int i13 = iQ + 1;
            if (iQ <= iQ2) {
                k.D(iQ, i13, iQ2 + 1, objArr4, objArr4);
            } else {
                k.D(iQ, i13, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.f11098t;
                objArr5[objArr5.length - 1] = objArr5[0];
                k.D(0, 1, iQ2 + 1, objArr5, objArr5);
            }
            this.f11098t[iQ2] = null;
        }
        this.f11099u--;
        return obj;
    }

    public final void f(Object obj) {
        n(this.f11099u + 1);
        int length = this.f11097s;
        if (length == 0) {
            Object[] objArr = this.f11098t;
            v4.d.m(objArr, "<this>");
            length = objArr.length;
        }
        int i9 = length - 1;
        this.f11097s = i9;
        this.f11098t[i9] = obj;
        this.f11099u++;
    }

    public final void g(Object obj) {
        n(b() + 1);
        this.f11098t[q(b() + this.f11097s)] = obj;
        this.f11099u = b() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i9) {
        n0.f(i9, this.f11099u);
        return this.f11098t[q(this.f11097s + i9)];
    }

    public final void h(int i9, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f11098t.length;
        while (i9 < length && it.hasNext()) {
            this.f11098t[i9] = it.next();
            i9++;
        }
        int i10 = this.f11097s;
        for (int i11 = 0; i11 < i10 && it.hasNext(); i11++) {
            this.f11098t[i11] = it.next();
        }
        this.f11099u = collection.size() + b();
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int iQ = q(b() + this.f11097s);
        int length = this.f11097s;
        if (length < iQ) {
            while (length < iQ) {
                if (!v4.d.c(obj, this.f11098t[length])) {
                    length++;
                }
            }
            return -1;
        }
        if (length < iQ) {
            return -1;
        }
        int length2 = this.f11098t.length;
        while (length < length2) {
            if (!v4.d.c(obj, this.f11098t[length])) {
                length++;
            }
        }
        for (int i9 = 0; i9 < iQ; i9++) {
            if (v4.d.c(obj, this.f11098t[i9])) {
                length = i9 + this.f11098t.length;
            }
        }
        return -1;
        return length - this.f11097s;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return b() == 0;
    }

    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f11098t[q(v4.d.K(this) + this.f11097s)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int iQ = q(this.f11099u + this.f11097s);
        int i9 = this.f11097s;
        if (i9 < iQ) {
            length = iQ - 1;
            if (i9 <= length) {
                while (!v4.d.c(obj, this.f11098t[length])) {
                    if (length != i9) {
                        length--;
                    }
                }
                return length - this.f11097s;
            }
            return -1;
        }
        if (i9 > iQ) {
            for (int i10 = iQ - 1; -1 < i10; i10--) {
                if (v4.d.c(obj, this.f11098t[i10])) {
                    length = i10 + this.f11098t.length;
                    return length - this.f11097s;
                }
            }
            Object[] objArr = this.f11098t;
            v4.d.m(objArr, "<this>");
            length = objArr.length - 1;
            int i11 = this.f11097s;
            if (i11 <= length) {
                while (!v4.d.c(obj, this.f11098t[length])) {
                    if (length != i11) {
                        length--;
                    }
                }
                return length - this.f11097s;
            }
        }
        return -1;
    }

    public final void n(int i9) {
        if (i9 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f11098t;
        if (i9 <= objArr.length) {
            return;
        }
        if (objArr == f11096v) {
            if (i9 < 10) {
                i9 = 10;
            }
            this.f11098t = new Object[i9];
            return;
        }
        int length = objArr.length;
        int i10 = length + (length >> 1);
        if (i10 - i9 < 0) {
            i10 = i9;
        }
        if (i10 - 2147483639 > 0) {
            i10 = i9 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i10];
        k.D(0, this.f11097s, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.f11098t;
        int length2 = objArr3.length;
        int i11 = this.f11097s;
        k.D(length2 - i11, 0, i11, objArr3, objArr2);
        this.f11097s = 0;
        this.f11098t = objArr2;
    }

    public final int o(int i9) {
        Object[] objArr = this.f11098t;
        v4.d.m(objArr, "<this>");
        if (i9 == objArr.length - 1) {
            return 0;
        }
        return i9 + 1;
    }

    public final Object p() {
        if (isEmpty()) {
            return null;
        }
        return this.f11098t[q(v4.d.K(this) + this.f11097s)];
    }

    public final int q(int i9) {
        Object[] objArr = this.f11098t;
        return i9 >= objArr.length ? i9 - objArr.length : i9;
    }

    public final Object r() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] objArr = this.f11098t;
        int i9 = this.f11097s;
        Object obj = objArr[i9];
        objArr[i9] = null;
        this.f11097s = o(i9);
        this.f11099u = b() - 1;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        d(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iQ;
        v4.d.m(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.f11098t.length != 0) {
            int iQ2 = q(this.f11099u + this.f11097s);
            int i9 = this.f11097s;
            if (i9 < iQ2) {
                iQ = i9;
                while (i9 < iQ2) {
                    Object obj = this.f11098t[i9];
                    if (!collection.contains(obj)) {
                        this.f11098t[iQ] = obj;
                        iQ++;
                    } else {
                        z = true;
                    }
                    i9++;
                }
                k.G(iQ, iQ2, this.f11098t);
            } else {
                int length = this.f11098t.length;
                int i10 = i9;
                boolean z8 = false;
                while (i9 < length) {
                    Object[] objArr = this.f11098t;
                    Object obj2 = objArr[i9];
                    objArr[i9] = null;
                    if (!collection.contains(obj2)) {
                        this.f11098t[i10] = obj2;
                        i10++;
                    } else {
                        z8 = true;
                    }
                    i9++;
                }
                iQ = q(i10);
                for (int i11 = 0; i11 < iQ2; i11++) {
                    Object[] objArr2 = this.f11098t;
                    Object obj3 = objArr2[i11];
                    objArr2[i11] = null;
                    if (!collection.contains(obj3)) {
                        this.f11098t[iQ] = obj3;
                        iQ = o(iQ);
                    } else {
                        z8 = true;
                    }
                }
                z = z8;
            }
            if (z) {
                int length2 = iQ - this.f11097s;
                if (length2 < 0) {
                    length2 += this.f11098t.length;
                }
                this.f11099u = length2;
            }
        }
        return z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iQ;
        v4.d.m(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.f11098t.length != 0) {
            int iQ2 = q(this.f11099u + this.f11097s);
            int i9 = this.f11097s;
            if (i9 < iQ2) {
                iQ = i9;
                while (i9 < iQ2) {
                    Object obj = this.f11098t[i9];
                    if (collection.contains(obj)) {
                        this.f11098t[iQ] = obj;
                        iQ++;
                    } else {
                        z = true;
                    }
                    i9++;
                }
                k.G(iQ, iQ2, this.f11098t);
            } else {
                int length = this.f11098t.length;
                int i10 = i9;
                boolean z8 = false;
                while (i9 < length) {
                    Object[] objArr = this.f11098t;
                    Object obj2 = objArr[i9];
                    objArr[i9] = null;
                    if (collection.contains(obj2)) {
                        this.f11098t[i10] = obj2;
                        i10++;
                    } else {
                        z8 = true;
                    }
                    i9++;
                }
                iQ = q(i10);
                for (int i11 = 0; i11 < iQ2; i11++) {
                    Object[] objArr2 = this.f11098t;
                    Object obj3 = objArr2[i11];
                    objArr2[i11] = null;
                    if (collection.contains(obj3)) {
                        this.f11098t[iQ] = obj3;
                        iQ = o(iQ);
                    } else {
                        z8 = true;
                    }
                }
                z = z8;
            }
            if (z) {
                int length2 = iQ - this.f11097s;
                if (length2 < 0) {
                    length2 += this.f11098t.length;
                }
                this.f11099u = length2;
            }
        }
        return z;
    }

    public final Object s() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        int iQ = q(v4.d.K(this) + this.f11097s);
        Object[] objArr = this.f11098t;
        Object obj = objArr[iQ];
        objArr[iQ] = null;
        this.f11099u = b() - 1;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i9, Object obj) {
        n0.f(i9, this.f11099u);
        int iQ = q(this.f11097s + i9);
        Object[] objArr = this.f11098t;
        Object obj2 = objArr[iQ];
        objArr[iQ] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[b()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        v4.d.m(objArr, "array");
        int length = objArr.length;
        int i9 = this.f11099u;
        if (length < i9) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i9);
            v4.d.k(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) objNewInstance;
        }
        int iQ = q(this.f11099u + this.f11097s);
        int i10 = this.f11097s;
        if (i10 < iQ) {
            k.F(this.f11098t, objArr, i10, iQ, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f11098t;
            k.D(0, this.f11097s, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.f11098t;
            k.D(objArr3.length - this.f11097s, 0, iQ, objArr3, objArr);
        }
        int length2 = objArr.length;
        int i11 = this.f11099u;
        if (length2 > i11) {
            objArr[i11] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        g(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        v4.d.m(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        n(collection.size() + b());
        h(q(b() + this.f11097s), collection);
        return true;
    }
}

package o;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Collection, Set {
    public static Object[] A;
    public static int B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int[] f6768w = new int[0];

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Object[] f6769x = new Object[0];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static Object[] f6770y;
    public static int z;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int[] f6771s = f6768w;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object[] f6772t = f6769x;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f6773u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public a f6774v;

    public static void d(int[] iArr, Object[] objArr, int i9) {
        if (iArr.length == 8) {
            synchronized (c.class) {
                try {
                    if (B < 10) {
                        objArr[0] = A;
                        objArr[1] = iArr;
                        for (int i10 = i9 - 1; i10 >= 2; i10--) {
                            objArr[i10] = null;
                        }
                        A = objArr;
                        B++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (c.class) {
                try {
                    if (z < 10) {
                        objArr[0] = f6770y;
                        objArr[1] = iArr;
                        for (int i11 = i9 - 1; i11 >= 2; i11--) {
                            objArr[i11] = null;
                        }
                        f6770y = objArr;
                        z++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i9;
        int iF;
        if (obj == null) {
            iF = g();
            i9 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i9 = iHashCode;
            iF = f(iHashCode, obj);
        }
        if (iF >= 0) {
            return false;
        }
        int i10 = ~iF;
        int i11 = this.f6773u;
        int[] iArr = this.f6771s;
        if (i11 >= iArr.length) {
            int i12 = 8;
            if (i11 >= 8) {
                i12 = (i11 >> 1) + i11;
            } else if (i11 < 4) {
                i12 = 4;
            }
            Object[] objArr = this.f6772t;
            b(i12);
            int[] iArr2 = this.f6771s;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f6772t, 0, objArr.length);
            }
            d(iArr, objArr, this.f6773u);
        }
        int i13 = this.f6773u;
        if (i10 < i13) {
            int[] iArr3 = this.f6771s;
            int i14 = i10 + 1;
            System.arraycopy(iArr3, i10, iArr3, i14, i13 - i10);
            Object[] objArr2 = this.f6772t;
            System.arraycopy(objArr2, i10, objArr2, i14, this.f6773u - i10);
        }
        this.f6771s[i10] = i9;
        this.f6772t[i10] = obj;
        this.f6773u++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int size = collection.size() + this.f6773u;
        int[] iArr = this.f6771s;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f6772t;
            b(size);
            int i9 = this.f6773u;
            if (i9 > 0) {
                System.arraycopy(iArr, 0, this.f6771s, 0, i9);
                System.arraycopy(objArr, 0, this.f6772t, 0, this.f6773u);
            }
            d(iArr, objArr, this.f6773u);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public final void b(int i9) {
        if (i9 == 8) {
            synchronized (c.class) {
                try {
                    Object[] objArr = A;
                    if (objArr != null) {
                        this.f6772t = objArr;
                        A = (Object[]) objArr[0];
                        this.f6771s = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        B--;
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (i9 == 4) {
            synchronized (c.class) {
                try {
                    Object[] objArr2 = f6770y;
                    if (objArr2 != null) {
                        this.f6772t = objArr2;
                        f6770y = (Object[]) objArr2[0];
                        this.f6771s = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        z--;
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f6771s = new int[i9];
        this.f6772t = new Object[i9];
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i9 = this.f6773u;
        if (i9 != 0) {
            d(this.f6771s, this.f6772t, i9);
            this.f6771s = f6768w;
            this.f6772t = f6769x;
            this.f6773u = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.f6773u != set.size()) {
                return false;
            }
            for (int i9 = 0; i9 < this.f6773u; i9++) {
                try {
                    if (!set.contains(this.f6772t[i9])) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(int i9, Object obj) {
        int i10 = this.f6773u;
        if (i10 == 0) {
            return -1;
        }
        int iA = d.a(i10, i9, this.f6771s);
        if (iA < 0 || obj.equals(this.f6772t[iA])) {
            return iA;
        }
        int i11 = iA + 1;
        while (i11 < i10 && this.f6771s[i11] == i9) {
            if (obj.equals(this.f6772t[i11])) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iA - 1; i12 >= 0 && this.f6771s[i12] == i9; i12--) {
            if (obj.equals(this.f6772t[i12])) {
                return i12;
            }
        }
        return ~i11;
    }

    public final int g() {
        int i9 = this.f6773u;
        if (i9 == 0) {
            return -1;
        }
        int iA = d.a(i9, 0, this.f6771s);
        if (iA < 0 || this.f6772t[iA] == null) {
            return iA;
        }
        int i10 = iA + 1;
        while (i10 < i9 && this.f6771s[i10] == 0) {
            if (this.f6772t[i10] == null) {
                return i10;
            }
            i10++;
        }
        for (int i11 = iA - 1; i11 >= 0 && this.f6771s[i11] == 0; i11--) {
            if (this.f6772t[i11] == null) {
                return i11;
            }
        }
        return ~i10;
    }

    public final void h(int i9) {
        Object[] objArr = this.f6772t;
        Object obj = objArr[i9];
        int i10 = this.f6773u;
        if (i10 <= 1) {
            d(this.f6771s, objArr, i10);
            this.f6771s = f6768w;
            this.f6772t = f6769x;
            this.f6773u = 0;
            return;
        }
        int[] iArr = this.f6771s;
        if (iArr.length <= 8 || i10 >= iArr.length / 3) {
            int i11 = i10 - 1;
            this.f6773u = i11;
            if (i9 < i11) {
                int i12 = i9 + 1;
                System.arraycopy(iArr, i12, iArr, i9, i11 - i9);
                Object[] objArr2 = this.f6772t;
                System.arraycopy(objArr2, i12, objArr2, i9, this.f6773u - i9);
            }
            this.f6772t[this.f6773u] = null;
            return;
        }
        b(i10 > 8 ? i10 + (i10 >> 1) : 8);
        this.f6773u--;
        if (i9 > 0) {
            System.arraycopy(iArr, 0, this.f6771s, 0, i9);
            System.arraycopy(objArr, 0, this.f6772t, 0, i9);
        }
        int i13 = this.f6773u;
        if (i9 < i13) {
            int i14 = i9 + 1;
            System.arraycopy(iArr, i14, this.f6771s, i9, i13 - i9);
            System.arraycopy(objArr, i14, this.f6772t, i9, this.f6773u - i9);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f6771s;
        int i9 = this.f6773u;
        int i10 = 0;
        for (int i11 = 0; i11 < i9; i11++) {
            i10 += iArr[i11];
        }
        return i10;
    }

    public final int indexOf(Object obj) {
        return obj == null ? g() : f(obj.hashCode(), obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f6773u <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i9 = 1;
        if (this.f6774v == null) {
            this.f6774v = new a(1, this);
        }
        a aVar = this.f6774v;
        if (((h) aVar.f5035b) == null) {
            aVar.f5035b = new h(aVar, i9);
        }
        return ((h) aVar.f5035b).iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        h(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        boolean z8 = false;
        for (int i9 = this.f6773u - 1; i9 >= 0; i9--) {
            if (!collection.contains(this.f6772t[i9])) {
                h(i9);
                z8 = true;
            }
        }
        return z8;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f6773u;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        int i9 = this.f6773u;
        Object[] objArr = new Object[i9];
        System.arraycopy(this.f6772t, 0, objArr, 0, i9);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f6773u * 14);
        sb.append('{');
        for (int i9 = 0; i9 < this.f6773u; i9++) {
            if (i9 > 0) {
                sb.append(", ");
            }
            Object obj = this.f6772t[i9];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        if (objArr.length < this.f6773u) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f6773u);
        }
        System.arraycopy(this.f6772t, 0, objArr, 0, this.f6773u);
        int length = objArr.length;
        int i9 = this.f6773u;
        if (length > i9) {
            objArr[i9] = null;
        }
        return objArr;
    }
}

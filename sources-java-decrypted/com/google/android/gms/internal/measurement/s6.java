package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class s6 extends k5 implements g6, j7, RandomAccess {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final s6 f3142v = new s6(new long[0], 0, false);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long[] f3143t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3144u;

    public s6(long[] jArr, int i9, boolean z) {
        super(z);
        this.f3143t = jArr;
        this.f3144u = i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i9, Object obj) {
        int i10;
        long jLongValue = ((Long) obj).longValue();
        b();
        if (i9 < 0 || i9 > (i10 = this.f3144u)) {
            throw new IndexOutOfBoundsException(a2.a.m("Index:", i9, ", Size:", this.f3144u));
        }
        long[] jArr = this.f3143t;
        if (i10 < jArr.length) {
            System.arraycopy(jArr, i9, jArr, i9 + 1, i10 - i9);
        } else {
            long[] jArr2 = new long[((i10 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i9);
            System.arraycopy(this.f3143t, i9, jArr2, i9 + 1, this.f3144u - i9);
            this.f3143t = jArr2;
        }
        this.f3143t[i9] = jLongValue;
        this.f3144u++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.k5, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        Charset charset = e6.f2811a;
        collection.getClass();
        if (!(collection instanceof s6)) {
            return super.addAll(collection);
        }
        s6 s6Var = (s6) collection;
        int i9 = s6Var.f3144u;
        if (i9 == 0) {
            return false;
        }
        int i10 = this.f3144u;
        if (Integer.MAX_VALUE - i10 < i9) {
            throw new OutOfMemoryError();
        }
        int i11 = i10 + i9;
        long[] jArr = this.f3143t;
        if (i11 > jArr.length) {
            this.f3143t = Arrays.copyOf(jArr, i11);
        }
        System.arraycopy(s6Var.f3143t, 0, this.f3143t, this.f3144u, s6Var.f3144u);
        this.f3144u = i11;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.k6
    public final k6 c(int i9) {
        if (i9 >= this.f3144u) {
            return new s6(Arrays.copyOf(this.f3143t, i9), this.f3144u, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.measurement.k5, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s6)) {
            return super.equals(obj);
        }
        s6 s6Var = (s6) obj;
        if (this.f3144u != s6Var.f3144u) {
            return false;
        }
        long[] jArr = s6Var.f3143t;
        for (int i9 = 0; i9 < this.f3144u; i9++) {
            if (this.f3143t[i9] != jArr[i9]) {
                return false;
            }
        }
        return true;
    }

    public final void f(long j5) {
        b();
        int i9 = this.f3144u;
        long[] jArr = this.f3143t;
        if (i9 == jArr.length) {
            long[] jArr2 = new long[((i9 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i9);
            this.f3143t = jArr2;
        }
        long[] jArr3 = this.f3143t;
        int i10 = this.f3144u;
        this.f3144u = i10 + 1;
        jArr3[i10] = j5;
    }

    public final void g(int i9) {
        if (i9 < 0 || i9 >= this.f3144u) {
            throw new IndexOutOfBoundsException(a2.a.m("Index:", i9, ", Size:", this.f3144u));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i9) {
        g(i9);
        return Long.valueOf(this.f3143t[i9]);
    }

    @Override // com.google.android.gms.internal.measurement.k5, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iA = 1;
        for (int i9 = 0; i9 < this.f3144u; i9++) {
            iA = (iA * 31) + e6.a(this.f3143t[i9]);
        }
        return iA;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i9 = this.f3144u;
        for (int i10 = 0; i10 < i9; i10++) {
            if (this.f3143t[i10] == jLongValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.k5, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i9) {
        b();
        g(i9);
        long[] jArr = this.f3143t;
        long j5 = jArr[i9];
        int i10 = this.f3144u;
        if (i9 < i10 - 1) {
            System.arraycopy(jArr, i9 + 1, jArr, i9, (i10 - i9) - 1);
        }
        this.f3144u--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j5);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i9, int i10) {
        b();
        if (i10 < i9) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f3143t;
        System.arraycopy(jArr, i10, jArr, i9, this.f3144u - i10);
        this.f3144u -= i10 - i9;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i9, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        b();
        g(i9);
        long[] jArr = this.f3143t;
        long j5 = jArr[i9];
        jArr[i9] = jLongValue;
        return Long.valueOf(j5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3144u;
    }

    @Override // com.google.android.gms.internal.measurement.k5, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        f(((Long) obj).longValue());
        return true;
    }
}

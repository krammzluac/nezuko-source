package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class d6 extends k5 implements i6, j7, RandomAccess {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final d6 f2795v = new d6(new int[0], 0, false);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int[] f2796t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f2797u;

    public d6(int[] iArr, int i9, boolean z) {
        super(z);
        this.f2796t = iArr;
        this.f2797u = i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i9, Object obj) {
        int i10;
        int iIntValue = ((Integer) obj).intValue();
        b();
        if (i9 < 0 || i9 > (i10 = this.f2797u)) {
            throw new IndexOutOfBoundsException(a2.a.m("Index:", i9, ", Size:", this.f2797u));
        }
        int[] iArr = this.f2796t;
        if (i10 < iArr.length) {
            System.arraycopy(iArr, i9, iArr, i9 + 1, i10 - i9);
        } else {
            int[] iArr2 = new int[((i10 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i9);
            System.arraycopy(this.f2796t, i9, iArr2, i9 + 1, this.f2797u - i9);
            this.f2796t = iArr2;
        }
        this.f2796t[i9] = iIntValue;
        this.f2797u++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.k5, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        Charset charset = e6.f2811a;
        collection.getClass();
        if (!(collection instanceof d6)) {
            return super.addAll(collection);
        }
        d6 d6Var = (d6) collection;
        int i9 = d6Var.f2797u;
        if (i9 == 0) {
            return false;
        }
        int i10 = this.f2797u;
        if (Integer.MAX_VALUE - i10 < i9) {
            throw new OutOfMemoryError();
        }
        int i11 = i10 + i9;
        int[] iArr = this.f2796t;
        if (i11 > iArr.length) {
            this.f2796t = Arrays.copyOf(iArr, i11);
        }
        System.arraycopy(d6Var.f2796t, 0, this.f2796t, this.f2797u, d6Var.f2797u);
        this.f2797u = i11;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.k6
    public final k6 c(int i9) {
        if (i9 >= this.f2797u) {
            return new d6(Arrays.copyOf(this.f2796t, i9), this.f2797u, true);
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
        if (!(obj instanceof d6)) {
            return super.equals(obj);
        }
        d6 d6Var = (d6) obj;
        if (this.f2797u != d6Var.f2797u) {
            return false;
        }
        int[] iArr = d6Var.f2796t;
        for (int i9 = 0; i9 < this.f2797u; i9++) {
            if (this.f2796t[i9] != iArr[i9]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i9) {
        b();
        int i10 = this.f2797u;
        int[] iArr = this.f2796t;
        if (i10 == iArr.length) {
            int[] iArr2 = new int[((i10 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            this.f2796t = iArr2;
        }
        int[] iArr3 = this.f2796t;
        int i11 = this.f2797u;
        this.f2797u = i11 + 1;
        iArr3[i11] = i9;
    }

    public final void g(int i9) {
        if (i9 < 0 || i9 >= this.f2797u) {
            throw new IndexOutOfBoundsException(a2.a.m("Index:", i9, ", Size:", this.f2797u));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i9) {
        g(i9);
        return Integer.valueOf(this.f2796t[i9]);
    }

    @Override // com.google.android.gms.internal.measurement.k5, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i9 = 1;
        for (int i10 = 0; i10 < this.f2797u; i10++) {
            i9 = (i9 * 31) + this.f2796t[i10];
        }
        return i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i9 = this.f2797u;
        for (int i10 = 0; i10 < i9; i10++) {
            if (this.f2796t[i10] == iIntValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.k5, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i9) {
        b();
        g(i9);
        int[] iArr = this.f2796t;
        int i10 = iArr[i9];
        int i11 = this.f2797u;
        if (i9 < i11 - 1) {
            System.arraycopy(iArr, i9 + 1, iArr, i9, (i11 - i9) - 1);
        }
        this.f2797u--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i9, int i10) {
        b();
        if (i10 < i9) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f2796t;
        System.arraycopy(iArr, i10, iArr, i9, this.f2797u - i10);
        this.f2797u -= i10 - i9;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i9, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        b();
        g(i9);
        int[] iArr = this.f2796t;
        int i10 = iArr[i9];
        iArr[i9] = iIntValue;
        return Integer.valueOf(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2797u;
    }

    @Override // com.google.android.gms.internal.measurement.k5, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        f(((Integer) obj).intValue());
        return true;
    }
}

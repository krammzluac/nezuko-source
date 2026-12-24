package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class k7 extends k5 implements RandomAccess {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final k7 f2986v = new k7(new Object[0], 0, false);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object[] f2987t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f2988u;

    public k7(Object[] objArr, int i9, boolean z) {
        super(z);
        this.f2987t = objArr;
        this.f2988u = i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i9, Object obj) {
        int i10;
        b();
        if (i9 < 0 || i9 > (i10 = this.f2988u)) {
            throw new IndexOutOfBoundsException(a2.a.m("Index:", i9, ", Size:", this.f2988u));
        }
        Object[] objArr = this.f2987t;
        if (i10 < objArr.length) {
            System.arraycopy(objArr, i9, objArr, i9 + 1, i10 - i9);
        } else {
            Object[] objArr2 = new Object[((i10 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i9);
            System.arraycopy(this.f2987t, i9, objArr2, i9 + 1, this.f2988u - i9);
            this.f2987t = objArr2;
        }
        this.f2987t[i9] = obj;
        this.f2988u++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.k6
    public final /* synthetic */ k6 c(int i9) {
        if (i9 >= this.f2988u) {
            return new k7(Arrays.copyOf(this.f2987t, i9), this.f2988u, true);
        }
        throw new IllegalArgumentException();
    }

    public final void f(int i9) {
        if (i9 < 0 || i9 >= this.f2988u) {
            throw new IndexOutOfBoundsException(a2.a.m("Index:", i9, ", Size:", this.f2988u));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i9) {
        f(i9);
        return this.f2987t[i9];
    }

    @Override // com.google.android.gms.internal.measurement.k5, java.util.AbstractList, java.util.List
    public final Object remove(int i9) {
        b();
        f(i9);
        Object[] objArr = this.f2987t;
        Object obj = objArr[i9];
        int i10 = this.f2988u;
        if (i9 < i10 - 1) {
            System.arraycopy(objArr, i9 + 1, objArr, i9, (i10 - i9) - 1);
        }
        this.f2988u--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i9, Object obj) {
        b();
        f(i9);
        Object[] objArr = this.f2987t;
        Object obj2 = objArr[i9];
        objArr[i9] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2988u;
    }

    @Override // com.google.android.gms.internal.measurement.k5, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b();
        int i9 = this.f2988u;
        Object[] objArr = this.f2987t;
        if (i9 == objArr.length) {
            this.f2987t = Arrays.copyOf(objArr, ((i9 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f2987t;
        int i10 = this.f2988u;
        this.f2988u = i10 + 1;
        objArr2[i10] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}

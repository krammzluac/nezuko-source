package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class v7 extends AbstractList implements p6, RandomAccess {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final p6 f3186s;

    public v7(p6 p6Var) {
        this.f3186s = p6Var;
    }

    @Override // com.google.android.gms.internal.measurement.p6
    public final p6 a() {
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.p6
    public final void e(p5 p5Var) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i9) {
        return (String) this.f3186s.get(i9);
    }

    @Override // com.google.android.gms.internal.measurement.p6
    public final List i() {
        return this.f3186s.i();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new a8(this);
    }

    @Override // com.google.android.gms.internal.measurement.p6
    public final Object j(int i9) {
        return this.f3186s.j(i9);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i9) {
        return new u7(this, i9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3186s.size();
    }
}

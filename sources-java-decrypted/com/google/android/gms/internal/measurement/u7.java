package com.google.android.gms.internal.measurement;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class u7 implements ListIterator {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ListIterator f3167s;

    public u7(v7 v7Var, int i9) {
        this.f3167s = v7Var.f3186s.listIterator(i9);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f3167s.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f3167s.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* synthetic */ Object next() {
        return (String) this.f3167s.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f3167s.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ Object previous() {
        return (String) this.f3167s.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f3167s.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}

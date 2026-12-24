package g1;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class q implements ListIterator, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4575s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f4576t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f4577u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ s f4578v;

    public q(s sVar, int i9, int i10) {
        this(sVar, (i10 & 1) != 0 ? 0 : i9, 0, (i10 & 4) != 0 ? sVar.f4588v : 0);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f4575s < this.f4577u;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f4575s > this.f4576t;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        Object[] objArr = this.f4578v.f4585s;
        int i9 = this.f4575s;
        this.f4575s = i9 + 1;
        return objArr[i9];
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f4575s - this.f4576t;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        Object[] objArr = this.f4578v.f4585s;
        int i9 = this.f4575s - 1;
        this.f4575s = i9;
        return objArr[i9];
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return (this.f4575s - this.f4576t) - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public q(s sVar, int i9, int i10, int i11) {
        this.f4578v = sVar;
        this.f4575s = i9;
        this.f4576t = i10;
        this.f4577u = i11;
    }
}

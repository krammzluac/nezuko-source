package f0;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements ListIterator, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4296s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4297t;

    public a(int i9, int i10) {
        this.f4296s = i9;
        this.f4297t = i10;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f4296s < this.f4297t;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f4296s > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f4296s;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f4296s - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

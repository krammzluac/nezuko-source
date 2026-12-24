package d0;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class g implements ListIterator, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final List f3805s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3806t;

    public g(int i9, List list) {
        v4.d.m(list, "list");
        this.f3805s = list;
        this.f3806t = i9;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        this.f3805s.add(this.f3806t, obj);
        this.f3806t++;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f3806t < this.f3805s.size();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f3806t > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i9 = this.f3806t;
        this.f3806t = i9 + 1;
        return this.f3805s.get(i9);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f3806t;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i9 = this.f3806t - 1;
        this.f3806t = i9;
        return this.f3805s.get(i9);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f3806t - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i9 = this.f3806t - 1;
        this.f3806t = i9;
        this.f3805s.remove(i9);
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        this.f3805s.set(this.f3806t, obj);
    }
}

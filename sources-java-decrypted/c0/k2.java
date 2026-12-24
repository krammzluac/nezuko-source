package c0;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class k2 implements Iterator, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2530s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f2531t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ l2 f2532u;

    public k2(int i9, int i10, l2 l2Var) {
        this.f2531t = i10;
        this.f2532u = l2Var;
        this.f2530s = i9;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2530s < this.f2531t;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            return null;
        }
        l2 l2Var = this.f2532u;
        Object[] objArr = l2Var.f2539c;
        int i9 = this.f2530s;
        this.f2530s = i9 + 1;
        return objArr[l2Var.h(i9)];
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

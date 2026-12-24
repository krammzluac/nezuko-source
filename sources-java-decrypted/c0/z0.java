package c0;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class z0 implements Iterator, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final i2 f2671s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f2672t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f2673u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f2674v;

    public z0(int i9, int i10, i2 i2Var) {
        v4.d.m(i2Var, "table");
        this.f2671s = i2Var;
        this.f2672t = i10;
        this.f2673u = i9;
        this.f2674v = i2Var.f2516y;
        if (i2Var.f2515x) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2673u < this.f2672t;
    }

    @Override // java.util.Iterator
    public final Object next() {
        i2 i2Var = this.f2671s;
        int i9 = i2Var.f2516y;
        int i10 = this.f2674v;
        if (i9 != i10) {
            throw new ConcurrentModificationException();
        }
        int i11 = this.f2673u;
        this.f2673u = e0.f(i2Var.f2510s, i11) + i11;
        return new j2(i11, i10, i2Var);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

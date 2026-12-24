package c0;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class j2 implements Iterable, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final i2 f2524s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f2525t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f2526u;

    public j2(int i9, int i10, i2 i2Var) {
        v4.d.m(i2Var, "table");
        this.f2524s = i2Var;
        this.f2525t = i9;
        this.f2526u = i10;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        i2 i2Var = this.f2524s;
        if (i2Var.f2516y != this.f2526u) {
            throw new ConcurrentModificationException();
        }
        int i9 = this.f2525t;
        return new z0(i9 + 1, e0.f(i2Var.f2510s, i9) + i9, i2Var);
    }
}

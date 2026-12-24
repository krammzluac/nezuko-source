package q7;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b implements g, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f7463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7464b;

    public b(g gVar, int i9) {
        v4.d.m(gVar, "sequence");
        this.f7463a = gVar;
        this.f7464b = i9;
        if (i9 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i9 + '.').toString());
    }

    @Override // q7.c
    public final g a(int i9) {
        int i10 = this.f7464b + i9;
        return i10 < 0 ? new b(this, i9) : new b(this.f7463a, i10);
    }

    @Override // q7.g
    public final Iterator iterator() {
        return new o.m(this);
    }
}

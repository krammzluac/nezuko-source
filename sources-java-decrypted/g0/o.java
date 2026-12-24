package g0;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class o implements Iterator, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Object[] f4461s = n.f4456e.f4460d;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4462t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4463u;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4463u < this.f4462t;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

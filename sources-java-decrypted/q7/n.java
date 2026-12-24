package q7;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Iterator, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Iterator f7482s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ m f7483t;

    public n(m mVar) {
        this.f7483t = mVar;
        this.f7482s = ((g) mVar.f7480b).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7482s.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f7483t.f7481c.invoke(this.f7482s.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

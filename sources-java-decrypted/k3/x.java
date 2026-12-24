package k3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class x implements Iterator, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f6068s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f6069t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ y f6070u;

    public x(y yVar) {
        this.f6070u = yVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6068s + 1 < this.f6070u.C.h();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f6069t = true;
        o.l lVar = this.f6070u.C;
        int i9 = this.f6068s + 1;
        this.f6068s = i9;
        Object objI = lVar.i(i9);
        v4.d.l(objI, "nodes.valueAt(++index)");
        return (w) objI;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f6069t) {
            throw new IllegalStateException("You must call next() before you can remove an element".toString());
        }
        o.l lVar = this.f6070u.C;
        ((w) lVar.i(this.f6068s)).f6062t = null;
        int i9 = this.f6068s;
        Object[] objArr = lVar.f6809u;
        Object obj = objArr[i9];
        Object obj2 = o.l.f6806w;
        if (obj != obj2) {
            objArr[i9] = obj2;
            lVar.f6807s = true;
        }
        this.f6068s = i9 - 1;
        this.f6069t = false;
    }
}

package g0;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class j extends AbstractCollection implements Collection, k7.b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final e f4452s;

    public j(e eVar) {
        v4.d.m(eVar, "builder");
        this.f4452s = eVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f4452s.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f4452s.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new i(1, this.f4452s);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f4452s.f4443x;
    }
}

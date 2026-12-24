package f0;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends z6.d implements e0.d {
    @Override // java.util.Collection, java.util.List, e0.d
    public e0.d addAll(Collection collection) {
        v4.d.m(collection, "elements");
        f fVarM = m();
        fVarM.addAll(collection);
        return fVarM.f();
    }

    @Override // z6.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // z6.a, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        v4.d.m(collection, "elements");
        Collection collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // z6.d, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // z6.d, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // z6.d, java.util.List
    public final List subList(int i9, int i10) {
        return new e0.a(this, i9, i10);
    }
}

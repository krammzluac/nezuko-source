package e1;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final class q0 implements Collection, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Set f4143s = new LinkedHashSet();

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        return this.f4143s.add(obj);
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f4143s.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f4143s.contains(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        v4.d.m(collection, "elements");
        return this.f4143s.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f4143s.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f4143s.iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        return this.f4143s.remove(obj);
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        v4.d.m(collection, "slotIds");
        return this.f4143s.remove(collection);
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        v4.d.m(collection, "slotIds");
        return this.f4143s.retainAll(collection);
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f4143s.size();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return j7.h.v(this);
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        v4.d.m(objArr, "array");
        return j7.h.w(this, objArr);
    }
}

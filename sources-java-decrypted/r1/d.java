package r1;

import j7.h;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Collection, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final List f7810s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f7811t;

    public d(List list) {
        this.f7810s = list;
        this.f7811t = list.size();
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final c b() {
        return (c) this.f7810s.get(0);
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        v4.d.m(cVar, "element");
        return this.f7810s.contains(cVar);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        v4.d.m(collection, "elements");
        return this.f7810s.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            return v4.d.c(this.f7810s, ((d) obj).f7810s);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return this.f7810s.hashCode();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f7810s.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f7810s.iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f7811t;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return h.v(this);
    }

    public final String toString() {
        return "LocaleList(localeList=" + this.f7810s + ')';
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        v4.d.m(objArr, "array");
        return h.w(this, objArr);
    }
}

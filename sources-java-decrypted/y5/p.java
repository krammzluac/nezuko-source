package y5;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class p extends l {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final transient Object f10882u;

    public p(Object obj) {
        this.f10882u = obj;
    }

    @Override // y5.h
    public final int b(Object[] objArr) {
        objArr[0] = this.f10882u;
        return 1;
    }

    @Override // y5.h, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f10882u.equals(obj);
    }

    @Override // y5.l, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f10882u.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new m(this.f10882u);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        String string = this.f10882u.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 2);
        sb.append('[');
        sb.append(string);
        sb.append(']');
        return sb.toString();
    }
}

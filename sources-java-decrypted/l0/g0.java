package l0;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class g0 implements ListIterator, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ j7.q f6176s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ h0 f6177t;

    public g0(j7.q qVar, h0 h0Var) {
        this.f6176s = qVar;
        this.f6177t = h0Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        Object obj2 = t.f6224a;
        throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f6176s.f5713s < this.f6177t.f6183v - 1;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f6176s.f5713s >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        j7.q qVar = this.f6176s;
        int i9 = qVar.f5713s + 1;
        h0 h0Var = this.f6177t;
        t.a(i9, h0Var.f6183v);
        qVar.f5713s = i9;
        return h0Var.get(i9);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f6176s.f5713s + 1;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        j7.q qVar = this.f6176s;
        int i9 = qVar.f5713s;
        h0 h0Var = this.f6177t;
        t.a(i9, h0Var.f6183v);
        qVar.f5713s = i9 - 1;
        return h0Var.get(i9);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f6176s.f5713s;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        Object obj = t.f6224a;
        throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        Object obj2 = t.f6224a;
        throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
    }
}

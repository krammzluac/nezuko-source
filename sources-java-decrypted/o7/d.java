package o7;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Iterator, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f6872s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f6873t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f6874u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f6875v;

    public d(int i9, int i10, int i11) {
        this.f6872s = i11;
        this.f6873t = i10;
        boolean z = true;
        if (i11 <= 0 ? i9 < i10 : i9 > i10) {
            z = false;
        }
        this.f6874u = z;
        this.f6875v = z ? i9 : i10;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(b());
    }

    public final int b() {
        int i9 = this.f6875v;
        if (i9 != this.f6873t) {
            this.f6875v = this.f6872s + i9;
        } else {
            if (!this.f6874u) {
                throw new NoSuchElementException();
            }
            this.f6874u = false;
        }
        return i9;
    }

    public final void c() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6874u;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void remove() {
        c();
        throw null;
    }
}

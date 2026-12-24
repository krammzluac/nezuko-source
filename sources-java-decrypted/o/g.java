package o;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Iterator {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f6787s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f6788t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f6789u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f6790v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ i.d f6791w;

    public g(i.d dVar, int i9) {
        this.f6791w = dVar;
        this.f6787s = i9;
        this.f6788t = dVar.g();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6789u < this.f6788t;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objE = this.f6791w.e(this.f6789u, this.f6787s);
        this.f6789u++;
        this.f6790v = true;
        return objE;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f6790v) {
            throw new IllegalStateException();
        }
        int i9 = this.f6789u - 1;
        this.f6789u = i9;
        this.f6788t--;
        this.f6790v = false;
        this.f6791w.k(i9);
    }
}

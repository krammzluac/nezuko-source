package q7;

import java.util.Iterator;
import java.util.NoSuchElementException;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Iterator, c7.e, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7474s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object f7475t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public c7.e f7476u;

    public final RuntimeException a() {
        int i9 = this.f7474s;
        if (i9 == 4) {
            return new NoSuchElementException();
        }
        if (i9 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f7474s);
    }

    public final void b(Object obj, c7.e eVar) {
        this.f7475t = obj;
        this.f7474s = 3;
        this.f7476u = eVar;
        v4.d.m(eVar, "frame");
    }

    @Override // c7.e
    public final c7.j getContext() {
        return c7.k.f2744s;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i9;
        while (true) {
            i9 = this.f7474s;
            if (i9 != 0) {
                break;
            }
            this.f7474s = 5;
            c7.e eVar = this.f7476u;
            v4.d.j(eVar);
            this.f7476u = null;
            eVar.resumeWith(y6.l.f10897a);
        }
        if (i9 == 1) {
            v4.d.j(null);
            throw null;
        }
        if (i9 == 2 || i9 == 3) {
            return true;
        }
        if (i9 == 4) {
            return false;
        }
        throw a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i9 = this.f7474s;
        if (i9 == 0 || i9 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i9 == 2) {
            this.f7474s = 1;
            v4.d.j(null);
            throw null;
        }
        if (i9 != 3) {
            throw a();
        }
        this.f7474s = 0;
        Object obj = this.f7475t;
        this.f7475t = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // c7.e
    public final void resumeWith(Object obj) {
        c6.w(obj);
        this.f7474s = 4;
    }
}

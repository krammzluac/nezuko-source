package h0;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import q7.m;
import v4.d;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Iterator, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f4789s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object f4790t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4791u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Object f4792v;

    public c(Object obj, g0.c cVar) {
        this.f4789s = 0;
        d.m(cVar, "map");
        this.f4790t = obj;
        this.f4792v = cVar;
    }

    public final void a() {
        Object objInvoke;
        int i9 = this.f4791u;
        Object obj = this.f4792v;
        if (i9 == -2) {
            objInvoke = ((i7.a) ((m) obj).f7480b).invoke();
        } else {
            i7.c cVar = ((m) obj).f7481c;
            Object obj2 = this.f4790t;
            d.j(obj2);
            objInvoke = cVar.invoke(obj2);
        }
        this.f4790t = objInvoke;
        this.f4791u = objInvoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f4789s) {
            case 0:
                return this.f4791u < ((Map) this.f4792v).size();
            default:
                if (this.f4791u < 0) {
                    a();
                }
                return this.f4791u == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f4789s) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f4790t;
                this.f4791u++;
                Object obj2 = ((Map) this.f4792v).get(obj);
                if (obj2 != null) {
                    this.f4790t = ((a) obj2).f4784b;
                    return obj;
                }
                throw new ConcurrentModificationException("Hash code of an element (" + obj + ") has changed after it was added to the persistent set.");
            default:
                if (this.f4791u < 0) {
                    a();
                }
                if (this.f4791u == 0) {
                    throw new NoSuchElementException();
                }
                Object obj3 = this.f4790t;
                d.k(obj3, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
                this.f4791u = -1;
                return obj3;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f4789s) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public c(m mVar) {
        this.f4789s = 1;
        this.f4792v = mVar;
        this.f4791u = -2;
    }
}

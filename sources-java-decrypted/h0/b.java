package h0;

import e0.f;
import j6.d;
import java.util.Iterator;
import z6.h;

/* JADX INFO: loaded from: classes.dex */
public final class b extends h implements f {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final b f4785v;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Object f4786s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f4787t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final g0.c f4788u;

    static {
        i0.b bVar = i0.b.f5142a;
        g0.c cVar = g0.c.f4432u;
        f4785v = new b(bVar, bVar, d.f());
    }

    public b(Object obj, Object obj2, g0.c cVar) {
        this.f4786s = obj;
        this.f4787t = obj2;
        this.f4788u = cVar;
    }

    @Override // z6.a
    public final int b() {
        g0.c cVar = this.f4788u;
        cVar.getClass();
        return cVar.f4434t;
    }

    @Override // z6.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f4788u.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new c(this.f4786s, this.f4788u);
    }
}

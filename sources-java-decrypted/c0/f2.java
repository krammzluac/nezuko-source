package c0;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class f2 implements h1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final f2 f2478s = new f2();

    @Override // c0.h1
    public final Object G(i7.c cVar, c7.e eVar) {
        y7.d dVar = s7.h0.f8626a;
        return j7.v.w(x7.q.f10673a, new e2(cVar, null), eVar);
    }

    @Override // c7.j
    public final c7.j H(c7.j jVar) {
        v4.d.m(jVar, "context");
        return c6.u(this, jVar);
    }

    @Override // c7.j
    public final c7.h f(c7.i iVar) {
        v4.d.m(iVar, "key");
        return i8.d.y(this, iVar);
    }

    @Override // c7.h
    public final c7.i getKey() {
        return l.f2534t;
    }

    @Override // c7.j
    public final c7.j q(c7.i iVar) {
        v4.d.m(iVar, "key");
        return i8.d.N(this, iVar);
    }

    @Override // c7.j
    public final Object y(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }
}

package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class e1 implements n0.p {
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
        return n0.a.A;
    }

    @Override // c7.j
    public final c7.j q(c7.i iVar) {
        v4.d.m(iVar, "key");
        return i8.d.N(this, iVar);
    }

    @Override // n0.p
    public final float t() {
        return 1.0f;
    }

    @Override // c7.j
    public final Object y(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }
}

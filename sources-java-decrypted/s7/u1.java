package s7;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class u1 implements c7.h, c7.i {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final u1 f8668s = new u1();

    @Override // c7.j
    public final c7.j H(c7.j jVar) {
        v4.d.m(jVar, "context");
        return c6.u(this, jVar);
    }

    @Override // c7.j
    public final c7.h f(c7.i iVar) {
        return i8.d.y(this, iVar);
    }

    @Override // c7.h
    public final c7.i getKey() {
        return this;
    }

    @Override // c7.j
    public final c7.j q(c7.i iVar) {
        return i8.d.N(this, iVar);
    }

    @Override // c7.j
    public final Object y(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }
}

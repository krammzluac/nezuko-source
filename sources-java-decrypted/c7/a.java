package c7;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements h {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final i f2734s;

    public a(i iVar) {
        this.f2734s = iVar;
    }

    @Override // c7.j
    public final j H(j jVar) {
        v4.d.m(jVar, "context");
        return c6.u(this, jVar);
    }

    @Override // c7.j
    public h f(i iVar) {
        return i8.d.y(this, iVar);
    }

    @Override // c7.h
    public final i getKey() {
        return this.f2734s;
    }

    @Override // c7.j
    public j q(i iVar) {
        return i8.d.N(this, iVar);
    }

    @Override // c7.j
    public final Object y(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }
}

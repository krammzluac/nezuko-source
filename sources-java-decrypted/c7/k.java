package c7;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class k implements j, Serializable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final k f2744s = new k();

    @Override // c7.j
    public final j H(j jVar) {
        v4.d.m(jVar, "context");
        return jVar;
    }

    @Override // c7.j
    public final h f(i iVar) {
        v4.d.m(iVar, "key");
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // c7.j
    public final j q(i iVar) {
        v4.d.m(iVar, "key");
        return this;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // c7.j
    public final Object y(Object obj, i7.e eVar) {
        return obj;
    }
}

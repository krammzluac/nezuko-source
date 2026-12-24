package s7;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class h1 extends n1 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final c7.e f8628v;

    public h1(c7.j jVar, i7.e eVar) {
        super(jVar, false);
        this.f8628v = v4.d.z(this, this, eVar);
    }

    @Override // s7.g1
    public final void Y() {
        try {
            x7.a.c(v4.d.N(this.f8628v), y6.l.f10897a, null);
        } catch (Throwable th) {
            resumeWith(c6.i(th));
            throw th;
        }
    }
}

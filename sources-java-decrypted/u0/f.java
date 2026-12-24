package u0;

import s0.n;
import s0.x;
import s7.z;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f8948a = 0;

    static {
        g gVar = h.f8952p;
    }

    public static long a(long j5, long j9) {
        return z.i(r0.f.d(j5) - r0.c.c(j9), r0.f.b(j5) - r0.c.d(j9));
    }

    public static void b(h hVar, long j5, float f9, long j9, int i9) {
        int i10;
        float fC = (i9 & 2) != 0 ? r0.f.c(hVar.d()) / 2.0f : f9;
        long jL = (i9 & 4) != 0 ? hVar.l() : j9;
        float f10 = (i9 & 8) != 0 ? 1.0f : 0.0f;
        j jVar = (i9 & 16) != 0 ? j.f8953b : null;
        if ((i9 & 64) != 0) {
            h.f8952p.getClass();
            i10 = g.f8950b;
        } else {
            i10 = 0;
        }
        hVar.e(j5, fC, jL, f10, jVar, null, i10);
    }

    public static void c(h hVar, x xVar, n nVar, float f9, k kVar, int i9) {
        int i10;
        float f10 = (i9 & 4) != 0 ? 1.0f : f9;
        e eVar = kVar;
        if ((i9 & 8) != 0) {
            eVar = j.f8953b;
        }
        e eVar2 = eVar;
        if ((i9 & 32) != 0) {
            h.f8952p.getClass();
            i10 = g.f8950b;
        } else {
            i10 = 0;
        }
        hVar.t(xVar, nVar, f10, eVar2, null, i10);
    }

    public static void d(h hVar, n nVar, long j5, long j9, float f9, e eVar, int i9) {
        int i10;
        long j10 = (i9 & 2) != 0 ? r0.c.f7783b : j5;
        long jA = (i9 & 4) != 0 ? a(hVar.d(), j10) : j9;
        float f10 = (i9 & 8) != 0 ? 1.0f : f9;
        e eVar2 = (i9 & 16) != 0 ? j.f8953b : eVar;
        if ((i9 & 64) != 0) {
            h.f8952p.getClass();
            i10 = g.f8950b;
        } else {
            i10 = 0;
        }
        hVar.y(nVar, j10, jA, f10, eVar2, null, i10);
    }

    public static void e(h hVar, long j5, long j9, int i9) {
        int i10;
        long j10 = (i9 & 2) != 0 ? r0.c.f7783b : 0L;
        long jA = (i9 & 4) != 0 ? a(hVar.d(), j10) : j9;
        float f9 = (i9 & 8) != 0 ? 1.0f : 0.0f;
        j jVar = (i9 & 16) != 0 ? j.f8953b : null;
        if ((i9 & 64) != 0) {
            h.f8952p.getClass();
            i10 = g.f8950b;
        } else {
            i10 = 0;
        }
        hVar.u(j5, j10, jA, f9, jVar, null, i10);
    }

    public static void f(h hVar, n nVar, long j5, long j9, long j10, k kVar, int i9) {
        int i10;
        long j11 = (i9 & 2) != 0 ? r0.c.f7783b : j5;
        long jA = (i9 & 4) != 0 ? a(hVar.d(), j11) : j9;
        long j12 = (i9 & 8) != 0 ? r0.a.f7777a : j10;
        float f9 = (i9 & 16) != 0 ? 1.0f : 0.0f;
        e eVar = (i9 & 32) != 0 ? j.f8953b : kVar;
        if ((i9 & 128) != 0) {
            h.f8952p.getClass();
            i10 = g.f8950b;
        } else {
            i10 = 0;
        }
        hVar.o(nVar, j11, jA, j12, f9, eVar, null, i10);
    }
}

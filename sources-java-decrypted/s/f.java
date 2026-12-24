package s;

/* JADX INFO: loaded from: classes.dex */
public final class f implements v.j, e1.c0, e1.b0 {
    public boolean A;
    public long B;
    public boolean C;
    public final y2 D;
    public final n0.o E;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final s7.y f8056s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final r0 f8057t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final r1 f8058u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f8059v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final b f8060w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public e1.l f8061x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public e1.l f8062y;
    public r0.d z;

    public f(s7.y yVar, r0 r0Var, r1 r1Var, boolean z) {
        v4.d.m(yVar, "scope");
        v4.d.m(r0Var, "orientation");
        v4.d.m(r1Var, "scrollState");
        this.f8056s = yVar;
        this.f8057t = r0Var;
        this.f8058u = r1Var;
        this.f8059v = z;
        this.f8060w = new b();
        this.B = 0L;
        y2 y2Var = new y2();
        y2Var.f8338a = Long.MIN_VALUE;
        y2Var.f8339b = y2.f8336e;
        this.D = y2Var;
        p.d0 d0Var = new p.d0(4, this);
        f1.i iVar = r.c1.f7522a;
        androidx.compose.ui.platform.t tVar = androidx.compose.ui.platform.t.M;
        n0.o oVarM = j7.h.m(this, tVar, new r.b1(d0Var, 0));
        v4.d.m(oVarM, "<this>");
        this.E = j7.h.m(oVarM, tVar, new p.r(2, this));
    }

    public static final float d(f fVar) {
        r0.d dVar;
        float fB;
        float f9;
        float f10;
        int iCompare;
        if (w1.h.a(fVar.B, 0L)) {
            return 0.0f;
        }
        d0.h hVar = fVar.f8060w.f8016a;
        int i9 = hVar.f3809u;
        r0 r0Var = fVar.f8057t;
        if (i9 > 0) {
            int i10 = i9 - 1;
            Object[] objArr = hVar.f3807s;
            dVar = null;
            do {
                r0.d dVar2 = (r0.d) ((c) objArr[i10]).f8029a.invoke();
                if (dVar2 != null) {
                    long jI = s7.z.i(dVar2.c(), dVar2.b());
                    long jG0 = q4.a.G0(fVar.B);
                    int iOrdinal = r0Var.ordinal();
                    if (iOrdinal == 0) {
                        iCompare = Float.compare(r0.f.b(jI), r0.f.b(jG0));
                    } else {
                        if (iOrdinal != 1) {
                            throw new androidx.fragment.app.q();
                        }
                        iCompare = Float.compare(r0.f.d(jI), r0.f.d(jG0));
                    }
                    if (iCompare > 0) {
                        break;
                    }
                    dVar = dVar2;
                    i10--;
                } else {
                    i10--;
                }
            } while (i10 >= 0);
        } else {
            dVar = null;
        }
        if (dVar == null) {
            r0.d dVarE = fVar.A ? fVar.e() : null;
            if (dVarE == null) {
                return 0.0f;
            }
            dVar = dVarE;
        }
        long jG1 = q4.a.G0(fVar.B);
        int iOrdinal2 = r0Var.ordinal();
        if (iOrdinal2 == 0) {
            fB = r0.f.b(jG1);
            f9 = dVar.f7790b;
            f10 = dVar.f7792d;
        } else {
            if (iOrdinal2 != 1) {
                throw new androidx.fragment.app.q();
            }
            fB = r0.f.d(jG1);
            f9 = dVar.f7789a;
            f10 = dVar.f7791c;
        }
        return g(f9, f10, fB);
    }

    public static float g(float f9, float f10, float f11) {
        if ((f9 >= 0.0f && f10 <= f11) || (f9 < 0.0f && f10 > f11)) {
            return 0.0f;
        }
        float f12 = f10 - f11;
        return Math.abs(f9) < Math.abs(f12) ? f9 : f12;
    }

    @Override // n0.o
    public final /* synthetic */ n0.o c(n0.o oVar) {
        return a2.a.b(this, oVar);
    }

    public final r0.d e() {
        e1.l lVar;
        e1.l lVar2 = this.f8061x;
        if (lVar2 != null) {
            if (!lVar2.m()) {
                lVar2 = null;
            }
            if (lVar2 != null && (lVar = this.f8062y) != null) {
                if (!lVar.m()) {
                    lVar = null;
                }
                if (lVar != null) {
                    return lVar2.w(lVar, false);
                }
            }
        }
        return null;
    }

    public final void f() {
        if (!(!this.C)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        j7.v.o(this.f8056s, null, 4, new e(this, null), 1);
    }

    @Override // n0.o
    public final Object h(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }

    public final long i(r0.d dVar, long j5) {
        long jG0 = q4.a.G0(j5);
        int iOrdinal = this.f8057t.ordinal();
        if (iOrdinal == 0) {
            float fB = r0.f.b(jG0);
            return s7.z.f(0.0f, g(dVar.f7790b, dVar.f7792d, fB));
        }
        if (iOrdinal != 1) {
            throw new androidx.fragment.app.q();
        }
        float fD = r0.f.d(jG0);
        return s7.z.f(g(dVar.f7789a, dVar.f7791c, fD), 0.0f);
    }

    @Override // e1.c0
    public final void m(long j5) {
        int iV;
        r0.d dVarE;
        long j9 = this.B;
        this.B = j5;
        int iOrdinal = this.f8057t.ordinal();
        if (iOrdinal == 0) {
            iV = v4.d.v((int) (j5 & 4294967295L), (int) (4294967295L & j9));
        } else {
            if (iOrdinal != 1) {
                throw new androidx.fragment.app.q();
            }
            iV = v4.d.v((int) (j5 >> 32), (int) (j9 >> 32));
        }
        if (iV < 0 && (dVarE = e()) != null) {
            r0.d dVar = this.z;
            if (dVar == null) {
                dVar = dVarE;
            }
            if (!this.C && !this.A) {
                long jI = i(dVar, j9);
                long j10 = r0.c.f7783b;
                if (r0.c.a(jI, j10) && !r0.c.a(i(dVarE, j5), j10)) {
                    this.A = true;
                    f();
                }
            }
            this.z = dVarE;
        }
    }

    @Override // n0.o
    public final /* synthetic */ boolean n(i7.c cVar) {
        return a2.a.a(this, cVar);
    }

    @Override // e1.b0
    public final void v(g1.c1 c1Var) {
        v4.d.m(c1Var, "coordinates");
        this.f8061x = c1Var;
    }
}

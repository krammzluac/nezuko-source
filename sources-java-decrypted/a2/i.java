package a2;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class i extends e {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public float f245p0 = -1.0f;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f246q0 = -1;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f247r0 = -1;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public d f248s0 = this.I;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f249t0 = 0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f250u0;

    public i() {
        this.Q.clear();
        this.Q.add(this.f248s0);
        int length = this.P.length;
        for (int i9 = 0; i9 < length; i9++) {
            this.P[i9] = this.f248s0;
        }
    }

    @Override // a2.e
    public final void M(y1.d dVar, boolean z) {
        if (this.S == null) {
            return;
        }
        d dVar2 = this.f248s0;
        dVar.getClass();
        int iN = y1.d.n(dVar2);
        if (this.f249t0 == 1) {
            this.X = iN;
            this.Y = 0;
            H(this.S.l());
            K(0);
            return;
        }
        this.X = 0;
        this.Y = iN;
        K(this.S.o());
        H(0);
    }

    public final void N(int i9) {
        this.f248s0.l(i9);
        this.f250u0 = true;
    }

    public final void O(int i9) {
        if (this.f249t0 == i9) {
            return;
        }
        this.f249t0 = i9;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        this.f248s0 = this.f249t0 == 1 ? this.H : this.I;
        arrayList.add(this.f248s0);
        d[] dVarArr = this.P;
        int length = dVarArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            dVarArr[i10] = this.f248s0;
        }
    }

    @Override // a2.e
    public final void c(y1.d dVar, boolean z) {
        y1.g gVarK;
        y1.g gVarK2;
        y1.g gVarK3;
        f fVar = (f) this.S;
        if (fVar == null) {
            return;
        }
        Object objJ = fVar.j(2);
        Object objJ2 = fVar.j(4);
        e eVar = this.S;
        boolean z8 = eVar != null && eVar.f196o0[0] == 2;
        if (this.f249t0 == 0) {
            objJ = fVar.j(3);
            objJ2 = fVar.j(5);
            e eVar2 = this.S;
            z8 = eVar2 != null && eVar2.f196o0[1] == 2;
        }
        if (this.f250u0) {
            d dVar2 = this.f248s0;
            if (dVar2.f160c) {
                y1.g gVarK4 = dVar.k(dVar2);
                dVar.d(gVarK4, this.f248s0.d());
                if (this.f246q0 != -1) {
                    if (z8) {
                        gVarK3 = dVar.k(objJ2);
                        dVar.f(gVarK3, gVarK4, 0, 5);
                    }
                } else if (this.f247r0 != -1 && z8) {
                    gVarK3 = dVar.k(objJ2);
                    dVar.f(gVarK4, dVar.k(objJ), 0, 5);
                    dVar.f(gVarK3, gVarK4, 0, 5);
                }
                this.f250u0 = false;
                return;
            }
        }
        if (this.f246q0 != -1) {
            gVarK = dVar.k(this.f248s0);
            dVar.e(gVarK, dVar.k(objJ), this.f246q0, 8);
            if (!z8) {
                return;
            } else {
                gVarK2 = dVar.k(objJ2);
            }
        } else {
            if (this.f247r0 == -1) {
                if (this.f245p0 != -1.0f) {
                    y1.g gVarK5 = dVar.k(this.f248s0);
                    y1.g gVarK6 = dVar.k(objJ2);
                    float f9 = this.f245p0;
                    y1.c cVarL = dVar.l();
                    cVarL.f10709d.g(gVarK5, -1.0f);
                    cVarL.f10709d.g(gVarK6, f9);
                    dVar.c(cVarL);
                    return;
                }
                return;
            }
            gVarK = dVar.k(this.f248s0);
            gVarK2 = dVar.k(objJ2);
            dVar.e(gVarK, gVarK2, -this.f247r0, 8);
            if (!z8) {
                return;
            } else {
                dVar.f(gVarK, dVar.k(objJ), 0, 5);
            }
        }
        dVar.f(gVarK2, gVarK, 0, 5);
    }

    @Override // a2.e
    public final boolean d() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0011  */
    /* JADX WARN: Code duplicated, block: B:15:0x0015  */
    /* JADX WARN: Code duplicated, block: B:17:0x0018  */
    /* JADX WARN: Code duplicated, block: B:19:0x001c  */
    @Override // a2.e
    public final d j(int i9) {
        if (i9 == 0) {
            throw null;
        }
        int i10 = i9 - 1;
        if (i10 == 1) {
            if (this.f249t0 == 1) {
                return this.f248s0;
            }
        } else if (i10 == 2) {
            if (this.f249t0 == 0) {
                return this.f248s0;
            }
        } else if (i10 != 3) {
            if (i10 == 4) {
                if (this.f249t0 == 0) {
                    return this.f248s0;
                }
            }
        } else if (this.f249t0 == 1) {
            return this.f248s0;
        }
        return null;
    }

    @Override // a2.e
    public final boolean y() {
        return this.f250u0;
    }

    @Override // a2.e
    public final boolean z() {
        return this.f250u0;
    }
}

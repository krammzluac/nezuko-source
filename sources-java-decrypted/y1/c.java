package y1;

import h.h;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f10709d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f10706a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f10707b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f10708c = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10710e = false;

    public c(h hVar) {
        this.f10709d = new a(this, hVar);
    }

    public final void a(d dVar, int i9) {
        this.f10709d.g(dVar.j(i9), 1.0f);
        this.f10709d.g(dVar.j(i9), -1.0f);
    }

    public final void b(g gVar, g gVar2, g gVar3, int i9) {
        boolean z;
        if (i9 != 0) {
            if (i9 < 0) {
                i9 *= -1;
                z = true;
            } else {
                z = false;
            }
            this.f10707b = i9;
            if (z) {
                this.f10709d.g(gVar, 1.0f);
                this.f10709d.g(gVar2, -1.0f);
                this.f10709d.g(gVar3, -1.0f);
                return;
            }
        }
        this.f10709d.g(gVar, -1.0f);
        this.f10709d.g(gVar2, 1.0f);
        this.f10709d.g(gVar3, 1.0f);
    }

    public final void c(g gVar, g gVar2, g gVar3, int i9) {
        boolean z;
        if (i9 != 0) {
            if (i9 < 0) {
                i9 *= -1;
                z = true;
            } else {
                z = false;
            }
            this.f10707b = i9;
            if (z) {
                this.f10709d.g(gVar, 1.0f);
                this.f10709d.g(gVar2, -1.0f);
                this.f10709d.g(gVar3, 1.0f);
                return;
            }
        }
        this.f10709d.g(gVar, -1.0f);
        this.f10709d.g(gVar2, 1.0f);
        this.f10709d.g(gVar3, -1.0f);
    }

    public g d(boolean[] zArr) {
        return f(zArr, null);
    }

    public boolean e() {
        return this.f10706a == null && this.f10707b == 0.0f && this.f10709d.k() == 0;
    }

    public final g f(boolean[] zArr, g gVar) {
        int i9;
        int iK = this.f10709d.k();
        g gVar2 = null;
        float f9 = 0.0f;
        for (int i10 = 0; i10 < iK; i10++) {
            float fA = this.f10709d.a(i10);
            if (fA < 0.0f) {
                g gVarE = this.f10709d.e(i10);
                if ((zArr == null || !zArr[gVarE.f10736t]) && gVarE != gVar && (((i9 = gVarE.D) == 3 || i9 == 4) && fA < f9)) {
                    f9 = fA;
                    gVar2 = gVarE;
                }
            }
        }
        return gVar2;
    }

    public final void g(g gVar) {
        g gVar2 = this.f10706a;
        if (gVar2 != null) {
            this.f10709d.g(gVar2, -1.0f);
            this.f10706a.f10737u = -1;
            this.f10706a = null;
        }
        float fI = this.f10709d.i(gVar, true) * (-1.0f);
        this.f10706a = gVar;
        if (fI == 1.0f) {
            return;
        }
        this.f10707b /= fI;
        this.f10709d.h(fI);
    }

    public final void h(d dVar, g gVar, boolean z) {
        if (gVar == null || !gVar.f10740x) {
            return;
        }
        float fB = this.f10709d.b(gVar);
        this.f10707b = (gVar.f10739w * fB) + this.f10707b;
        this.f10709d.i(gVar, z);
        if (z) {
            gVar.b(this);
        }
        if (this.f10709d.k() == 0) {
            this.f10710e = true;
            dVar.f10713a = true;
        }
    }

    public void i(d dVar, c cVar, boolean z) {
        float fD = this.f10709d.d(cVar, z);
        this.f10707b = (cVar.f10707b * fD) + this.f10707b;
        if (z) {
            cVar.f10706a.b(this);
        }
        if (this.f10706a == null || this.f10709d.k() != 0) {
            return;
        }
        this.f10710e = true;
        dVar.f10713a = true;
    }

    public String toString() {
        boolean z;
        String str;
        String strN = a2.a.n(this.f10706a == null ? "0" : "" + this.f10706a, " = ");
        if (this.f10707b != 0.0f) {
            StringBuilder sbR = a2.a.r(strN);
            sbR.append(this.f10707b);
            strN = sbR.toString();
            z = true;
        } else {
            z = false;
        }
        int iK = this.f10709d.k();
        for (int i9 = 0; i9 < iK; i9++) {
            g gVarE = this.f10709d.e(i9);
            if (gVarE != null) {
                float fA = this.f10709d.a(i9);
                if (fA != 0.0f) {
                    String string = gVarE.toString();
                    if (z) {
                        if (fA > 0.0f) {
                            strN = a2.a.n(strN, " + ");
                        } else {
                            str = " - ";
                            strN = a2.a.n(strN, str);
                            fA *= -1.0f;
                        }
                    } else if (fA < 0.0f) {
                        str = "- ";
                        strN = a2.a.n(strN, str);
                        fA *= -1.0f;
                    }
                    strN = fA == 1.0f ? a2.a.n(strN, string) : strN + fA + " " + string;
                    z = true;
                }
            }
        }
        return !z ? a2.a.n(strN, "0.0") : strN;
    }
}

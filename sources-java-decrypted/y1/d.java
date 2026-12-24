package y1;

import h.h;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f10711p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f10712q = 1000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f10715c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c[] f10718f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h f10724l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public c f10727o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f10713a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10714b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10716d = 32;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10717e = 32;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10719g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean[] f10720h = new boolean[32];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10721i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10722j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10723k = 32;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g[] f10725m = new g[f10712q];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f10726n = 0;

    public d() {
        this.f10718f = null;
        this.f10718f = new c[32];
        s();
        h hVar = new h(1);
        this.f10724l = hVar;
        f fVar = new f(hVar);
        fVar.f10731f = new g[128];
        fVar.f10732g = new g[128];
        fVar.f10733h = 0;
        fVar.f10734i = new d.e(fVar, fVar);
        this.f10715c = fVar;
        this.f10727o = new c(hVar);
    }

    public static int n(a2.d dVar) {
        g gVar = dVar.f166i;
        if (gVar != null) {
            return (int) (gVar.f10739w + 0.5f);
        }
        return 0;
    }

    public final g a(int i9) {
        g gVar = (g) ((e) this.f10724l.f4735c).a();
        if (gVar == null) {
            gVar = new g(i9);
        } else {
            gVar.c();
        }
        gVar.D = i9;
        int i10 = this.f10726n;
        int i11 = f10712q;
        if (i10 >= i11) {
            int i12 = i11 * 2;
            f10712q = i12;
            this.f10725m = (g[]) Arrays.copyOf(this.f10725m, i12);
        }
        g[] gVarArr = this.f10725m;
        int i13 = this.f10726n;
        this.f10726n = i13 + 1;
        gVarArr[i13] = gVar;
        return gVar;
    }

    public final void b(g gVar, g gVar2, int i9, float f9, g gVar3, g gVar4, int i10, int i11) {
        int i12;
        float f10;
        c cVarL = l();
        if (gVar2 == gVar3) {
            cVarL.f10709d.g(gVar, 1.0f);
            cVarL.f10709d.g(gVar4, 1.0f);
            cVarL.f10709d.g(gVar2, -2.0f);
        } else if (f9 == 0.5f) {
            cVarL.f10709d.g(gVar, 1.0f);
            cVarL.f10709d.g(gVar2, -1.0f);
            cVarL.f10709d.g(gVar3, -1.0f);
            cVarL.f10709d.g(gVar4, 1.0f);
            if (i9 > 0 || i10 > 0) {
                i12 = (-i9) + i10;
                f10 = i12;
                cVarL.f10707b = f10;
            }
        } else if (f9 <= 0.0f) {
            cVarL.f10709d.g(gVar, -1.0f);
            cVarL.f10709d.g(gVar2, 1.0f);
            f10 = i9;
            cVarL.f10707b = f10;
        } else if (f9 >= 1.0f) {
            cVarL.f10709d.g(gVar4, -1.0f);
            cVarL.f10709d.g(gVar3, 1.0f);
            i12 = -i10;
            f10 = i12;
            cVarL.f10707b = f10;
        } else {
            float f11 = 1.0f - f9;
            cVarL.f10709d.g(gVar, f11 * 1.0f);
            cVarL.f10709d.g(gVar2, f11 * (-1.0f));
            cVarL.f10709d.g(gVar3, (-1.0f) * f9);
            cVarL.f10709d.g(gVar4, 1.0f * f9);
            if (i9 > 0 || i10 > 0) {
                cVarL.f10707b = (i10 * f9) + ((-i9) * f11);
            }
        }
        if (i11 != 8) {
            cVarL.a(this, i11);
        }
        c(cVarL);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x019b  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e3  */
    public final void c(c cVar) {
        boolean z;
        boolean z8;
        g gVarF;
        ArrayList arrayList;
        if (this.f10722j + 1 >= this.f10723k || this.f10721i + 1 >= this.f10717e) {
            o();
        }
        if (!cVar.f10710e) {
            if (this.f10718f.length != 0) {
                boolean z9 = false;
                while (!z9) {
                    int iK = cVar.f10709d.k();
                    int i9 = 0;
                    while (true) {
                        arrayList = cVar.f10708c;
                        if (i9 >= iK) {
                            break;
                        }
                        g gVarE = cVar.f10709d.e(i9);
                        if (gVarE.f10737u != -1 || gVarE.f10740x) {
                            arrayList.add(gVarE);
                        }
                        i9++;
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i10 = 0; i10 < size; i10++) {
                            g gVar = (g) arrayList.get(i10);
                            if (gVar.f10740x) {
                                cVar.h(this, gVar, true);
                            } else {
                                cVar.i(this, this.f10718f[gVar.f10737u], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z9 = true;
                    }
                }
                if (cVar.f10706a != null && cVar.f10709d.k() == 0) {
                    cVar.f10710e = true;
                    this.f10713a = true;
                }
            }
            if (cVar.e()) {
                return;
            }
            float f9 = cVar.f10707b;
            if (f9 < 0.0f) {
                cVar.f10707b = f9 * (-1.0f);
                cVar.f10709d.j();
            }
            int iK2 = cVar.f10709d.k();
            g gVar2 = null;
            g gVar3 = null;
            float f10 = 0.0f;
            boolean z10 = false;
            float f11 = 0.0f;
            boolean z11 = false;
            for (int i11 = 0; i11 < iK2; i11++) {
                float fA = cVar.f10709d.a(i11);
                g gVarE2 = cVar.f10709d.e(i11);
                if (gVarE2.D == 1) {
                    if (gVar2 == null) {
                        if (gVarE2.C <= 1) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        gVar2 = gVarE2;
                        f10 = fA;
                    } else if (f10 > fA) {
                        if (gVarE2.C <= 1) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        gVar2 = gVarE2;
                        f10 = fA;
                    } else if (!z10 && gVarE2.C <= 1) {
                        gVar2 = gVarE2;
                        f10 = fA;
                        z10 = true;
                    }
                } else if (gVar2 == null && fA < 0.0f) {
                    if (gVar3 == null) {
                        if (gVarE2.C <= 1) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        gVar3 = gVarE2;
                        f11 = fA;
                    } else if (f11 > fA) {
                        if (gVarE2.C <= 1) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        gVar3 = gVarE2;
                        f11 = fA;
                    } else if (!z11 && gVarE2.C <= 1) {
                        gVar3 = gVarE2;
                        f11 = fA;
                        z11 = true;
                    }
                }
            }
            if (gVar2 == null) {
                gVar2 = gVar3;
            }
            if (gVar2 == null) {
                z = true;
            } else {
                cVar.g(gVar2);
                z = false;
            }
            if (cVar.f10709d.k() == 0) {
                cVar.f10710e = true;
            }
            if (z) {
                if (this.f10721i + 1 >= this.f10717e) {
                    o();
                }
                g gVarA = a(3);
                int i12 = this.f10714b + 1;
                this.f10714b = i12;
                this.f10721i++;
                gVarA.f10736t = i12;
                h hVar = this.f10724l;
                ((g[]) hVar.f4736d)[i12] = gVarA;
                cVar.f10706a = gVarA;
                int i13 = this.f10722j;
                h(cVar);
                if (this.f10722j == i13 + 1) {
                    c cVar2 = this.f10727o;
                    cVar2.getClass();
                    cVar2.f10706a = null;
                    cVar2.f10709d.clear();
                    for (int i14 = 0; i14 < cVar.f10709d.k(); i14++) {
                        cVar2.f10709d.f(cVar.f10709d.e(i14), cVar.f10709d.a(i14), true);
                    }
                    r(this.f10727o);
                    if (gVarA.f10737u == -1) {
                        if (cVar.f10706a == gVarA && (gVarF = cVar.f(null, gVarA)) != null) {
                            cVar.g(gVarF);
                        }
                        if (!cVar.f10710e) {
                            cVar.f10706a.e(this, cVar);
                        }
                        ((e) hVar.f4734b).b(cVar);
                        this.f10722j--;
                    }
                    z8 = true;
                } else {
                    z8 = false;
                }
            } else {
                z8 = false;
            }
            g gVar4 = cVar.f10706a;
            if (gVar4 == null) {
                return;
            }
            if ((gVar4.D != 1 && cVar.f10707b < 0.0f) || z8) {
                return;
            }
        }
        h(cVar);
    }

    public final void d(g gVar, int i9) {
        c cVarL;
        b bVar;
        float f9;
        int i10 = gVar.f10737u;
        if (i10 == -1) {
            gVar.d(this, i9);
            for (int i11 = 0; i11 < this.f10714b + 1; i11++) {
                g gVar2 = ((g[]) this.f10724l.f4736d)[i11];
            }
            return;
        }
        if (i10 != -1) {
            c cVar = this.f10718f[i10];
            if (!cVar.f10710e) {
                if (cVar.f10709d.k() == 0) {
                    cVar.f10710e = true;
                } else {
                    cVarL = l();
                    if (i9 < 0) {
                        cVarL.f10707b = i9 * (-1);
                        bVar = cVarL.f10709d;
                        f9 = 1.0f;
                    } else {
                        cVarL.f10707b = i9;
                        bVar = cVarL.f10709d;
                        f9 = -1.0f;
                    }
                    bVar.g(gVar, f9);
                }
            }
            cVar.f10707b = i9;
            return;
        }
        cVarL = l();
        cVarL.f10706a = gVar;
        float f10 = i9;
        gVar.f10739w = f10;
        cVarL.f10707b = f10;
        cVarL.f10710e = true;
        c(cVarL);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    public final void e(g gVar, g gVar2, int i9, int i10) {
        boolean z;
        if (i10 == 8 && gVar2.f10740x && gVar.f10737u == -1) {
            gVar.d(this, gVar2.f10739w + i9);
            return;
        }
        c cVarL = l();
        if (i9 == 0) {
            cVarL.f10709d.g(gVar, -1.0f);
            cVarL.f10709d.g(gVar2, 1.0f);
        } else {
            if (i9 < 0) {
                i9 *= -1;
                z = true;
            } else {
                z = false;
            }
            cVarL.f10707b = i9;
            if (z) {
                cVarL.f10709d.g(gVar, 1.0f);
                cVarL.f10709d.g(gVar2, -1.0f);
            } else {
                cVarL.f10709d.g(gVar, -1.0f);
                cVarL.f10709d.g(gVar2, 1.0f);
            }
        }
        if (i10 != 8) {
            cVarL.a(this, i10);
        }
        c(cVarL);
    }

    public final void f(g gVar, g gVar2, int i9, int i10) {
        c cVarL = l();
        g gVarM = m();
        gVarM.f10738v = 0;
        cVarL.b(gVar, gVar2, gVarM, i9);
        if (i10 != 8) {
            cVarL.f10709d.g(j(i10), (int) (cVarL.f10709d.b(gVarM) * (-1.0f)));
        }
        c(cVarL);
    }

    public final void g(g gVar, g gVar2, int i9, int i10) {
        c cVarL = l();
        g gVarM = m();
        gVarM.f10738v = 0;
        cVarL.c(gVar, gVar2, gVarM, i9);
        if (i10 != 8) {
            cVarL.f10709d.g(j(i10), (int) (cVarL.f10709d.b(gVarM) * (-1.0f)));
        }
        c(cVarL);
    }

    public final void h(c cVar) {
        int i9;
        if (cVar.f10710e) {
            cVar.f10706a.d(this, cVar.f10707b);
        } else {
            c[] cVarArr = this.f10718f;
            int i10 = this.f10722j;
            cVarArr[i10] = cVar;
            g gVar = cVar.f10706a;
            gVar.f10737u = i10;
            this.f10722j = i10 + 1;
            gVar.e(this, cVar);
        }
        if (this.f10713a) {
            int i11 = 0;
            while (i11 < this.f10722j) {
                if (this.f10718f[i11] == null) {
                    System.out.println("WTF");
                }
                c cVar2 = this.f10718f[i11];
                if (cVar2 != null && cVar2.f10710e) {
                    cVar2.f10706a.d(this, cVar2.f10707b);
                    ((e) this.f10724l.f4734b).b(cVar2);
                    this.f10718f[i11] = null;
                    int i12 = i11 + 1;
                    int i13 = i12;
                    while (true) {
                        i9 = this.f10722j;
                        if (i12 >= i9) {
                            break;
                        }
                        c[] cVarArr2 = this.f10718f;
                        int i14 = i12 - 1;
                        c cVar3 = cVarArr2[i12];
                        cVarArr2[i14] = cVar3;
                        g gVar2 = cVar3.f10706a;
                        if (gVar2.f10737u == i12) {
                            gVar2.f10737u = i14;
                        }
                        i13 = i12;
                        i12++;
                    }
                    if (i13 < i9) {
                        this.f10718f[i13] = null;
                    }
                    this.f10722j = i9 - 1;
                    i11--;
                }
                i11++;
            }
            this.f10713a = false;
        }
    }

    public final void i() {
        for (int i9 = 0; i9 < this.f10722j; i9++) {
            c cVar = this.f10718f[i9];
            cVar.f10706a.f10739w = cVar.f10707b;
        }
    }

    public final g j(int i9) {
        if (this.f10721i + 1 >= this.f10717e) {
            o();
        }
        g gVarA = a(4);
        int i10 = this.f10714b + 1;
        this.f10714b = i10;
        this.f10721i++;
        gVarA.f10736t = i10;
        gVarA.f10738v = i9;
        ((g[]) this.f10724l.f4736d)[i10] = gVarA;
        f fVar = this.f10715c;
        fVar.f10734i.f3639t = gVarA;
        float[] fArr = gVarA.z;
        Arrays.fill(fArr, 0.0f);
        fArr[gVarA.f10738v] = 1.0f;
        fVar.j(gVarA);
        return gVarA;
    }

    public final g k(Object obj) {
        g gVar = null;
        if (obj == null) {
            return null;
        }
        if (this.f10721i + 1 >= this.f10717e) {
            o();
        }
        if (obj instanceof a2.d) {
            a2.d dVar = (a2.d) obj;
            gVar = dVar.f166i;
            if (gVar == null) {
                dVar.k();
                gVar = dVar.f166i;
            }
            int i9 = gVar.f10736t;
            h hVar = this.f10724l;
            if (i9 == -1 || i9 > this.f10714b || ((g[]) hVar.f4736d)[i9] == null) {
                if (i9 != -1) {
                    gVar.c();
                }
                int i10 = this.f10714b + 1;
                this.f10714b = i10;
                this.f10721i++;
                gVar.f10736t = i10;
                gVar.D = 1;
                ((g[]) hVar.f4736d)[i10] = gVar;
            }
        }
        return gVar;
    }

    public final c l() {
        h hVar = this.f10724l;
        c cVar = (c) ((e) hVar.f4734b).a();
        if (cVar == null) {
            return new c(hVar);
        }
        cVar.f10706a = null;
        cVar.f10709d.clear();
        cVar.f10707b = 0.0f;
        cVar.f10710e = false;
        return cVar;
    }

    public final g m() {
        if (this.f10721i + 1 >= this.f10717e) {
            o();
        }
        g gVarA = a(3);
        int i9 = this.f10714b + 1;
        this.f10714b = i9;
        this.f10721i++;
        gVarA.f10736t = i9;
        ((g[]) this.f10724l.f4736d)[i9] = gVarA;
        return gVarA;
    }

    public final void o() {
        int i9 = this.f10716d * 2;
        this.f10716d = i9;
        this.f10718f = (c[]) Arrays.copyOf(this.f10718f, i9);
        h hVar = this.f10724l;
        hVar.f4736d = (g[]) Arrays.copyOf((g[]) hVar.f4736d, this.f10716d);
        int i10 = this.f10716d;
        this.f10720h = new boolean[i10];
        this.f10717e = i10;
        this.f10723k = i10;
    }

    public final void p() {
        f fVar = this.f10715c;
        if (fVar.e()) {
            i();
            return;
        }
        if (this.f10719g) {
            for (int i9 = 0; i9 < this.f10722j; i9++) {
                if (this.f10718f[i9].f10710e) {
                }
            }
            i();
            return;
        }
        q(fVar);
    }

    public final void q(f fVar) {
        for (int i9 = 0; i9 < this.f10722j; i9++) {
            c cVar = this.f10718f[i9];
            int i10 = 1;
            if (cVar.f10706a.D != 1) {
                float f9 = 0.0f;
                if (cVar.f10707b < 0.0f) {
                    boolean z = false;
                    int i11 = 0;
                    while (!z) {
                        i11 += i10;
                        float f10 = Float.MAX_VALUE;
                        int i12 = 0;
                        int i13 = -1;
                        int i14 = -1;
                        int i15 = 0;
                        while (i12 < this.f10722j) {
                            c cVar2 = this.f10718f[i12];
                            if (cVar2.f10706a.D != i10 && !cVar2.f10710e && cVar2.f10707b < f9) {
                                int iK = cVar2.f10709d.k();
                                int i16 = 0;
                                while (i16 < iK) {
                                    g gVarE = cVar2.f10709d.e(i16);
                                    float fB = cVar2.f10709d.b(gVarE);
                                    if (fB > f9) {
                                        for (int i17 = 0; i17 < 9; i17++) {
                                            float f11 = gVarE.f10741y[i17] / fB;
                                            if ((f11 < f10 && i17 == i15) || i17 > i15) {
                                                i15 = i17;
                                                i14 = gVarE.f10736t;
                                                i13 = i12;
                                                f10 = f11;
                                            }
                                        }
                                    }
                                    i16++;
                                    f9 = 0.0f;
                                }
                            }
                            i12++;
                            f9 = 0.0f;
                            i10 = 1;
                        }
                        if (i13 != -1) {
                            c cVar3 = this.f10718f[i13];
                            cVar3.f10706a.f10737u = -1;
                            cVar3.g(((g[]) this.f10724l.f4736d)[i14]);
                            g gVar = cVar3.f10706a;
                            gVar.f10737u = i13;
                            gVar.e(this, cVar3);
                        } else {
                            z = true;
                        }
                        if (i11 > this.f10721i / 2) {
                            z = true;
                        }
                        f9 = 0.0f;
                        i10 = 1;
                    }
                    break;
                }
            }
        }
        r(fVar);
        i();
    }

    public final void r(c cVar) {
        for (int i9 = 0; i9 < this.f10721i; i9++) {
            this.f10720h[i9] = false;
        }
        boolean z = false;
        int i10 = 0;
        while (!z) {
            i10++;
            if (i10 >= this.f10721i * 2) {
                return;
            }
            g gVar = cVar.f10706a;
            if (gVar != null) {
                this.f10720h[gVar.f10736t] = true;
            }
            g gVarD = cVar.d(this.f10720h);
            if (gVarD != null) {
                boolean[] zArr = this.f10720h;
                int i11 = gVarD.f10736t;
                if (zArr[i11]) {
                    return;
                } else {
                    zArr[i11] = true;
                }
            }
            if (gVarD != null) {
                float f9 = Float.MAX_VALUE;
                int i12 = -1;
                for (int i13 = 0; i13 < this.f10722j; i13++) {
                    c cVar2 = this.f10718f[i13];
                    if (cVar2.f10706a.D != 1 && !cVar2.f10710e && cVar2.f10709d.c(gVarD)) {
                        float fB = cVar2.f10709d.b(gVarD);
                        if (fB < 0.0f) {
                            float f10 = (-cVar2.f10707b) / fB;
                            if (f10 < f9) {
                                i12 = i13;
                                f9 = f10;
                            }
                        }
                    }
                }
                if (i12 > -1) {
                    c cVar3 = this.f10718f[i12];
                    cVar3.f10706a.f10737u = -1;
                    cVar3.g(gVarD);
                    g gVar2 = cVar3.f10706a;
                    gVar2.f10737u = i12;
                    gVar2.e(this, cVar3);
                }
            } else {
                z = true;
            }
        }
    }

    public final void s() {
        for (int i9 = 0; i9 < this.f10722j; i9++) {
            c cVar = this.f10718f[i9];
            if (cVar != null) {
                ((e) this.f10724l.f4734b).b(cVar);
            }
            this.f10718f[i9] = null;
        }
    }

    public final void t() {
        h hVar;
        int i9 = 0;
        while (true) {
            hVar = this.f10724l;
            g[] gVarArr = (g[]) hVar.f4736d;
            if (i9 >= gVarArr.length) {
                break;
            }
            g gVar = gVarArr[i9];
            if (gVar != null) {
                gVar.c();
            }
            i9++;
        }
        e eVar = (e) hVar.f4735c;
        g[] gVarArr2 = this.f10725m;
        int length = this.f10726n;
        eVar.getClass();
        if (length > gVarArr2.length) {
            length = gVarArr2.length;
        }
        for (int i10 = 0; i10 < length; i10++) {
            g gVar2 = gVarArr2[i10];
            int i11 = eVar.f10730c;
            Object[] objArr = eVar.f10729b;
            if (i11 < objArr.length) {
                objArr[i11] = gVar2;
                eVar.f10730c = i11 + 1;
            }
        }
        this.f10726n = 0;
        Arrays.fill((g[]) hVar.f4736d, (Object) null);
        this.f10714b = 0;
        f fVar = this.f10715c;
        fVar.f10733h = 0;
        fVar.f10707b = 0.0f;
        this.f10721i = 1;
        for (int i12 = 0; i12 < this.f10722j; i12++) {
            c cVar = this.f10718f[i12];
        }
        s();
        this.f10722j = 0;
        this.f10727o = new c(hVar);
    }
}

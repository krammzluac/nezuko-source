package y1;

import h.h;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f10697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f10698c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10696a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10699d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f10700e = new int[8];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f10701f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f10702g = new float[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10703h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10704i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f10705j = false;

    public a(c cVar, h hVar) {
        this.f10697b = cVar;
        this.f10698c = hVar;
    }

    @Override // y1.b
    public final float a(int i9) {
        int i10 = this.f10703h;
        for (int i11 = 0; i10 != -1 && i11 < this.f10696a; i11++) {
            if (i11 == i9) {
                return this.f10702g[i10];
            }
            i10 = this.f10701f[i10];
        }
        return 0.0f;
    }

    @Override // y1.b
    public final float b(g gVar) {
        int i9 = this.f10703h;
        for (int i10 = 0; i9 != -1 && i10 < this.f10696a; i10++) {
            if (this.f10700e[i9] == gVar.f10736t) {
                return this.f10702g[i9];
            }
            i9 = this.f10701f[i9];
        }
        return 0.0f;
    }

    @Override // y1.b
    public final boolean c(g gVar) {
        int i9 = this.f10703h;
        if (i9 == -1) {
            return false;
        }
        for (int i10 = 0; i9 != -1 && i10 < this.f10696a; i10++) {
            if (this.f10700e[i9] == gVar.f10736t) {
                return true;
            }
            i9 = this.f10701f[i9];
        }
        return false;
    }

    @Override // y1.b
    public final void clear() {
        int i9 = this.f10703h;
        for (int i10 = 0; i9 != -1 && i10 < this.f10696a; i10++) {
            g gVar = ((g[]) this.f10698c.f4736d)[this.f10700e[i9]];
            if (gVar != null) {
                gVar.b(this.f10697b);
            }
            i9 = this.f10701f[i9];
        }
        this.f10703h = -1;
        this.f10704i = -1;
        this.f10705j = false;
        this.f10696a = 0;
    }

    @Override // y1.b
    public final float d(c cVar, boolean z) {
        float fB = b(cVar.f10706a);
        i(cVar.f10706a, z);
        b bVar = cVar.f10709d;
        int iK = bVar.k();
        for (int i9 = 0; i9 < iK; i9++) {
            g gVarE = bVar.e(i9);
            f(gVarE, bVar.b(gVarE) * fB, z);
        }
        return fB;
    }

    @Override // y1.b
    public final g e(int i9) {
        int i10 = this.f10703h;
        for (int i11 = 0; i10 != -1 && i11 < this.f10696a; i11++) {
            if (i11 == i9) {
                return ((g[]) this.f10698c.f4736d)[this.f10700e[i10]];
            }
            i10 = this.f10701f[i10];
        }
        return null;
    }

    @Override // y1.b
    public final void f(g gVar, float f9, boolean z) {
        if (f9 <= -0.001f || f9 >= 0.001f) {
            int i9 = this.f10703h;
            c cVar = this.f10697b;
            if (i9 == -1) {
                this.f10703h = 0;
                this.f10702g[0] = f9;
                this.f10700e[0] = gVar.f10736t;
                this.f10701f[0] = -1;
                gVar.C++;
                gVar.a(cVar);
                this.f10696a++;
                if (this.f10705j) {
                    return;
                }
                int i10 = this.f10704i + 1;
                this.f10704i = i10;
                int[] iArr = this.f10700e;
                if (i10 >= iArr.length) {
                    this.f10705j = true;
                    this.f10704i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i11 = -1;
            for (int i12 = 0; i9 != -1 && i12 < this.f10696a; i12++) {
                int i13 = this.f10700e[i9];
                int i14 = gVar.f10736t;
                if (i13 == i14) {
                    float[] fArr = this.f10702g;
                    float f10 = fArr[i9] + f9;
                    if (f10 > -0.001f && f10 < 0.001f) {
                        f10 = 0.0f;
                    }
                    fArr[i9] = f10;
                    if (f10 == 0.0f) {
                        if (i9 == this.f10703h) {
                            this.f10703h = this.f10701f[i9];
                        } else {
                            int[] iArr2 = this.f10701f;
                            iArr2[i11] = iArr2[i9];
                        }
                        if (z) {
                            gVar.b(cVar);
                        }
                        if (this.f10705j) {
                            this.f10704i = i9;
                        }
                        gVar.C--;
                        this.f10696a--;
                        return;
                    }
                    return;
                }
                if (i13 < i14) {
                    i11 = i9;
                }
                i9 = this.f10701f[i9];
            }
            int length = this.f10704i;
            int i15 = length + 1;
            if (this.f10705j) {
                int[] iArr3 = this.f10700e;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i15;
            }
            int[] iArr4 = this.f10700e;
            if (length >= iArr4.length && this.f10696a < iArr4.length) {
                int i16 = 0;
                while (true) {
                    int[] iArr5 = this.f10700e;
                    if (i16 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i16] == -1) {
                        length = i16;
                        break;
                    }
                    i16++;
                }
            }
            int[] iArr6 = this.f10700e;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i17 = this.f10699d * 2;
                this.f10699d = i17;
                this.f10705j = false;
                this.f10704i = length - 1;
                this.f10702g = Arrays.copyOf(this.f10702g, i17);
                this.f10700e = Arrays.copyOf(this.f10700e, this.f10699d);
                this.f10701f = Arrays.copyOf(this.f10701f, this.f10699d);
            }
            this.f10700e[length] = gVar.f10736t;
            this.f10702g[length] = f9;
            int[] iArr7 = this.f10701f;
            if (i11 != -1) {
                iArr7[length] = iArr7[i11];
                iArr7[i11] = length;
            } else {
                iArr7[length] = this.f10703h;
                this.f10703h = length;
            }
            gVar.C++;
            gVar.a(cVar);
            this.f10696a++;
            if (!this.f10705j) {
                this.f10704i++;
            }
            int i18 = this.f10704i;
            int[] iArr8 = this.f10700e;
            if (i18 >= iArr8.length) {
                this.f10705j = true;
                this.f10704i = iArr8.length - 1;
            }
        }
    }

    @Override // y1.b
    public final void g(g gVar, float f9) {
        if (f9 == 0.0f) {
            i(gVar, true);
            return;
        }
        int i9 = this.f10703h;
        c cVar = this.f10697b;
        if (i9 == -1) {
            this.f10703h = 0;
            this.f10702g[0] = f9;
            this.f10700e[0] = gVar.f10736t;
            this.f10701f[0] = -1;
            gVar.C++;
            gVar.a(cVar);
            this.f10696a++;
            if (this.f10705j) {
                return;
            }
            int i10 = this.f10704i + 1;
            this.f10704i = i10;
            int[] iArr = this.f10700e;
            if (i10 >= iArr.length) {
                this.f10705j = true;
                this.f10704i = iArr.length - 1;
                return;
            }
            return;
        }
        int i11 = -1;
        for (int i12 = 0; i9 != -1 && i12 < this.f10696a; i12++) {
            int i13 = this.f10700e[i9];
            int i14 = gVar.f10736t;
            if (i13 == i14) {
                this.f10702g[i9] = f9;
                return;
            }
            if (i13 < i14) {
                i11 = i9;
            }
            i9 = this.f10701f[i9];
        }
        int length = this.f10704i;
        int i15 = length + 1;
        if (this.f10705j) {
            int[] iArr2 = this.f10700e;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i15;
        }
        int[] iArr3 = this.f10700e;
        if (length >= iArr3.length && this.f10696a < iArr3.length) {
            int i16 = 0;
            while (true) {
                int[] iArr4 = this.f10700e;
                if (i16 >= iArr4.length) {
                    break;
                }
                if (iArr4[i16] == -1) {
                    length = i16;
                    break;
                }
                i16++;
            }
        }
        int[] iArr5 = this.f10700e;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i17 = this.f10699d * 2;
            this.f10699d = i17;
            this.f10705j = false;
            this.f10704i = length - 1;
            this.f10702g = Arrays.copyOf(this.f10702g, i17);
            this.f10700e = Arrays.copyOf(this.f10700e, this.f10699d);
            this.f10701f = Arrays.copyOf(this.f10701f, this.f10699d);
        }
        this.f10700e[length] = gVar.f10736t;
        this.f10702g[length] = f9;
        int[] iArr6 = this.f10701f;
        if (i11 != -1) {
            iArr6[length] = iArr6[i11];
            iArr6[i11] = length;
        } else {
            iArr6[length] = this.f10703h;
            this.f10703h = length;
        }
        gVar.C++;
        gVar.a(cVar);
        int i18 = this.f10696a + 1;
        this.f10696a = i18;
        if (!this.f10705j) {
            this.f10704i++;
        }
        int[] iArr7 = this.f10700e;
        if (i18 >= iArr7.length) {
            this.f10705j = true;
        }
        if (this.f10704i >= iArr7.length) {
            this.f10705j = true;
            this.f10704i = iArr7.length - 1;
        }
    }

    @Override // y1.b
    public final void h(float f9) {
        int i9 = this.f10703h;
        for (int i10 = 0; i9 != -1 && i10 < this.f10696a; i10++) {
            float[] fArr = this.f10702g;
            fArr[i9] = fArr[i9] / f9;
            i9 = this.f10701f[i9];
        }
    }

    @Override // y1.b
    public final float i(g gVar, boolean z) {
        int i9 = this.f10703h;
        if (i9 == -1) {
            return 0.0f;
        }
        int i10 = 0;
        int i11 = -1;
        while (i9 != -1 && i10 < this.f10696a) {
            if (this.f10700e[i9] == gVar.f10736t) {
                if (i9 == this.f10703h) {
                    this.f10703h = this.f10701f[i9];
                } else {
                    int[] iArr = this.f10701f;
                    iArr[i11] = iArr[i9];
                }
                if (z) {
                    gVar.b(this.f10697b);
                }
                gVar.C--;
                this.f10696a--;
                this.f10700e[i9] = -1;
                if (this.f10705j) {
                    this.f10704i = i9;
                }
                return this.f10702g[i9];
            }
            i10++;
            i11 = i9;
            i9 = this.f10701f[i9];
        }
        return 0.0f;
    }

    @Override // y1.b
    public final void j() {
        int i9 = this.f10703h;
        for (int i10 = 0; i9 != -1 && i10 < this.f10696a; i10++) {
            float[] fArr = this.f10702g;
            fArr[i9] = fArr[i9] * (-1.0f);
            i9 = this.f10701f[i9];
        }
    }

    @Override // y1.b
    public final int k() {
        return this.f10696a;
    }

    public final String toString() {
        int i9 = this.f10703h;
        String string = "";
        for (int i10 = 0; i9 != -1 && i10 < this.f10696a; i10++) {
            StringBuilder sbR = a2.a.r(a2.a.n(string, " -> "));
            sbR.append(this.f10702g[i9]);
            sbR.append(" : ");
            StringBuilder sbR2 = a2.a.r(sbR.toString());
            sbR2.append(((g[]) this.f10698c.f4736d)[this.f10700e[i9]]);
            string = sbR2.toString();
            i9 = this.f10701f[i9];
        }
        return string;
    }
}

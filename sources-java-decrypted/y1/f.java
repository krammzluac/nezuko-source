package y1;

import androidx.compose.ui.platform.f0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class f extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g[] f10731f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g[] f10732g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10733h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d.e f10734i;

    @Override // y1.c
    public final g d(boolean[] zArr) {
        int i9 = -1;
        for (int i10 = 0; i10 < this.f10733h; i10++) {
            g[] gVarArr = this.f10731f;
            g gVar = gVarArr[i10];
            if (!zArr[gVar.f10736t]) {
                d.e eVar = this.f10734i;
                eVar.f3639t = gVar;
                int i11 = 8;
                if (i9 != -1) {
                    g gVar2 = gVarArr[i9];
                    while (i11 >= 0) {
                        float f9 = gVar2.z[i11];
                        float f10 = ((g) eVar.f3639t).z[i11];
                        if (f10 != f9) {
                            if (f10 >= f9) {
                                break;
                            }
                            i9 = i10;
                            break;
                            break;
                        }
                        i11--;
                    }
                } else {
                    while (i11 >= 0) {
                        float f11 = ((g) eVar.f3639t).z[i11];
                        if (f11 > 0.0f) {
                            break;
                        }
                        if (f11 < 0.0f) {
                            i9 = i10;
                            break;
                        }
                        i11--;
                    }
                }
            }
        }
        if (i9 == -1) {
            return null;
        }
        return this.f10731f[i9];
    }

    @Override // y1.c
    public final boolean e() {
        return this.f10733h == 0;
    }

    @Override // y1.c
    public final void i(d dVar, c cVar, boolean z) {
        g gVar = cVar.f10706a;
        if (gVar == null) {
            return;
        }
        b bVar = cVar.f10709d;
        int iK = bVar.k();
        for (int i9 = 0; i9 < iK; i9++) {
            g gVarE = bVar.e(i9);
            float fA = bVar.a(i9);
            d.e eVar = this.f10734i;
            eVar.f3639t = gVarE;
            boolean z8 = gVarE.f10735s;
            float[] fArr = gVar.z;
            if (z8) {
                boolean z9 = true;
                for (int i10 = 0; i10 < 9; i10++) {
                    float[] fArr2 = ((g) eVar.f3639t).z;
                    float f9 = (fArr[i10] * fA) + fArr2[i10];
                    fArr2[i10] = f9;
                    if (Math.abs(f9) < 1.0E-4f) {
                        ((g) eVar.f3639t).z[i10] = 0.0f;
                    } else {
                        z9 = false;
                    }
                }
                if (z9) {
                    ((f) eVar.f3641v).k((g) eVar.f3639t);
                }
            } else {
                for (int i11 = 0; i11 < 9; i11++) {
                    float f10 = fArr[i11];
                    if (f10 != 0.0f) {
                        float f11 = f10 * fA;
                        if (Math.abs(f11) < 1.0E-4f) {
                            f11 = 0.0f;
                        }
                        ((g) eVar.f3639t).z[i11] = f11;
                    } else {
                        ((g) eVar.f3639t).z[i11] = 0.0f;
                    }
                }
                j(gVarE);
            }
            this.f10707b = (cVar.f10707b * fA) + this.f10707b;
        }
        k(gVar);
    }

    public final void j(g gVar) {
        int i9;
        int i10 = 1;
        int i11 = this.f10733h + 1;
        g[] gVarArr = this.f10731f;
        if (i11 > gVarArr.length) {
            g[] gVarArr2 = (g[]) Arrays.copyOf(gVarArr, gVarArr.length * 2);
            this.f10731f = gVarArr2;
            this.f10732g = (g[]) Arrays.copyOf(gVarArr2, gVarArr2.length * 2);
        }
        g[] gVarArr3 = this.f10731f;
        int i12 = this.f10733h;
        gVarArr3[i12] = gVar;
        int i13 = i12 + 1;
        this.f10733h = i13;
        if (i13 > 1 && gVarArr3[i12].f10736t > gVar.f10736t) {
            int i14 = 0;
            while (true) {
                i9 = this.f10733h;
                if (i14 >= i9) {
                    break;
                }
                this.f10732g[i14] = this.f10731f[i14];
                i14++;
            }
            Arrays.sort(this.f10732g, 0, i9, new f0(i10, this));
            for (int i15 = 0; i15 < this.f10733h; i15++) {
                this.f10731f[i15] = this.f10732g[i15];
            }
        }
        gVar.f10735s = true;
        gVar.a(this);
    }

    public final void k(g gVar) {
        int i9 = 0;
        while (i9 < this.f10733h) {
            if (this.f10731f[i9] == gVar) {
                while (true) {
                    int i10 = this.f10733h;
                    if (i9 >= i10 - 1) {
                        this.f10733h = i10 - 1;
                        gVar.f10735s = false;
                        return;
                    } else {
                        g[] gVarArr = this.f10731f;
                        int i11 = i9 + 1;
                        gVarArr[i9] = gVarArr[i11];
                        i9 = i11;
                    }
                }
            } else {
                i9++;
            }
        }
    }

    @Override // y1.c
    public final String toString() {
        String str = " goal -> (" + this.f10707b + ") : ";
        for (int i9 = 0; i9 < this.f10733h; i9++) {
            g gVar = this.f10731f[i9];
            d.e eVar = this.f10734i;
            eVar.f3639t = gVar;
            str = str + eVar + " ";
        }
        return str;
    }
}

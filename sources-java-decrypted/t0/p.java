package t0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class p extends d {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final g6.j f8764p = new g6.j(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f8765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f8767f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f8768g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f8769h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f8770i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f8771j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f8772k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final m f8773l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i f8774m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final m f8775n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f8776o;

    /* JADX WARN: Illegal instructions before constructor call */
    public p(String str, float[] fArr, r rVar, final double d9, float f9, float f10, int i9) {
        i iVar;
        i iVar2 = f8764p;
        if (d9 == 1.0d) {
            iVar = iVar2;
        } else {
            final int i10 = 0;
            iVar = new i() { // from class: t0.o
                @Override // t0.i
                public final double c(double d10) {
                    int i11 = i10;
                    double d11 = d9;
                    switch (i11) {
                        case 0:
                            if (d10 < 0.0d) {
                                d10 = 0.0d;
                            }
                            return Math.pow(d10, 1.0d / d11);
                        default:
                            if (d10 < 0.0d) {
                                d10 = 0.0d;
                            }
                            return Math.pow(d10, d11);
                    }
                }
            };
        }
        if (d9 != 1.0d) {
            final int i11 = 1;
            iVar2 = new i() { // from class: t0.o
                @Override // t0.i
                public final double c(double d10) {
                    int i12 = i11;
                    double d11 = d9;
                    switch (i12) {
                        case 0:
                            if (d10 < 0.0d) {
                                d10 = 0.0d;
                            }
                            return Math.pow(d10, 1.0d / d11);
                        default:
                            if (d10 < 0.0d) {
                                d10 = 0.0d;
                            }
                            return Math.pow(d10, d11);
                    }
                }
            };
        }
        this(str, fArr, rVar, null, iVar, iVar2, f9, f10, new q(d9, 1.0d, 0.0d, 0.0d, 0.0d), i9);
    }

    @Override // t0.d
    public final float a(int i9) {
        return this.f8767f;
    }

    @Override // t0.d
    public final float b(int i9) {
        return this.f8766e;
    }

    @Override // t0.d
    public final boolean c() {
        return this.f8776o;
    }

    @Override // t0.d
    public final long d(float f9, float f10, float f11) {
        double d9 = f9;
        m mVar = this.f8775n;
        float fC = (float) mVar.c(d9);
        float fC2 = (float) mVar.c(f10);
        float fC3 = (float) mVar.c(f11);
        float[] fArr = this.f8770i;
        return (((long) Float.floatToIntBits(q4.a.l0(fArr, fC, fC2, fC3))) << 32) | (((long) Float.floatToIntBits(q4.a.m0(fArr, fC, fC2, fC3))) & 4294967295L);
    }

    @Override // t0.d
    public final float e(float f9, float f10, float f11) {
        double d9 = f9;
        m mVar = this.f8775n;
        return q4.a.n0(this.f8770i, (float) mVar.c(d9), (float) mVar.c(f10), (float) mVar.c(f11));
    }

    @Override // t0.d
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        p pVar = (p) obj;
        if (Float.compare(pVar.f8766e, this.f8766e) != 0 || Float.compare(pVar.f8767f, this.f8767f) != 0 || !v4.d.c(this.f8765d, pVar.f8765d) || !Arrays.equals(this.f8769h, pVar.f8769h)) {
            return false;
        }
        q qVar = pVar.f8768g;
        q qVar2 = this.f8768g;
        if (qVar2 != null) {
            return v4.d.c(qVar2, qVar);
        }
        if (qVar == null) {
            return true;
        }
        if (v4.d.c(this.f8772k, pVar.f8772k)) {
            return v4.d.c(this.f8774m, pVar.f8774m);
        }
        return false;
    }

    @Override // t0.d
    public final long f(float f9, float f10, float f11, float f12, d dVar) {
        v4.d.m(dVar, "colorSpace");
        float[] fArr = this.f8771j;
        float fL0 = q4.a.l0(fArr, f9, f10, f11);
        float fM0 = q4.a.m0(fArr, f9, f10, f11);
        float fN0 = q4.a.n0(fArr, f9, f10, f11);
        m mVar = this.f8773l;
        return androidx.compose.ui.graphics.a.a((float) mVar.c(fL0), (float) mVar.c(fM0), (float) mVar.c(fN0), f12, dVar);
    }

    @Override // t0.d
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.f8769h) + ((this.f8765d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f9 = this.f8766e;
        int iFloatToIntBits = (iHashCode + (f9 == 0.0f ? 0 : Float.floatToIntBits(f9))) * 31;
        float f10 = this.f8767f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f10 == 0.0f ? 0 : Float.floatToIntBits(f10))) * 31;
        q qVar = this.f8768g;
        int iHashCode2 = iFloatToIntBits2 + (qVar != null ? qVar.hashCode() : 0);
        if (qVar == null) {
            return this.f8774m.hashCode() + ((this.f8772k.hashCode() + (iHashCode2 * 31)) * 31);
        }
        return iHashCode2;
    }

    public p(String str, float[] fArr, r rVar, final q qVar, int i9) {
        i iVar;
        i iVar2;
        double d9 = qVar.f8782f;
        double d10 = qVar.f8783g;
        if (d9 == 0.0d && d10 == 0.0d) {
            final int i10 = 0;
            iVar = new i() { // from class: t0.n
                @Override // t0.i
                public final double c(double d11) {
                    int i11 = i10;
                    q qVar2 = qVar;
                    switch (i11) {
                        case 0:
                            v4.d.m(qVar2, "$function");
                            double d12 = qVar2.f8781e;
                            double d13 = qVar2.f8780d;
                            return d11 >= d12 * d13 ? (Math.pow(d11, 1.0d / qVar2.f8777a) - qVar2.f8779c) / qVar2.f8778b : d11 / d13;
                        case 1:
                            v4.d.m(qVar2, "$function");
                            double d14 = qVar2.f8781e;
                            double d15 = qVar2.f8780d;
                            return d11 >= d14 * d15 ? (Math.pow(d11 - qVar2.f8782f, 1.0d / qVar2.f8777a) - qVar2.f8779c) / qVar2.f8778b : (d11 - qVar2.f8783g) / d15;
                        case 2:
                            v4.d.m(qVar2, "$function");
                            return d11 >= qVar2.f8781e ? Math.pow((qVar2.f8778b * d11) + qVar2.f8779c, qVar2.f8777a) : d11 * qVar2.f8780d;
                        default:
                            v4.d.m(qVar2, "$function");
                            if (d11 >= qVar2.f8781e) {
                                return Math.pow((qVar2.f8778b * d11) + qVar2.f8779c, qVar2.f8777a) + qVar2.f8782f;
                            }
                            return qVar2.f8783g + (qVar2.f8780d * d11);
                    }
                }
            };
        } else {
            final int i11 = 1;
            iVar = new i() { // from class: t0.n
                @Override // t0.i
                public final double c(double d11) {
                    int i12 = i11;
                    q qVar2 = qVar;
                    switch (i12) {
                        case 0:
                            v4.d.m(qVar2, "$function");
                            double d12 = qVar2.f8781e;
                            double d13 = qVar2.f8780d;
                            return d11 >= d12 * d13 ? (Math.pow(d11, 1.0d / qVar2.f8777a) - qVar2.f8779c) / qVar2.f8778b : d11 / d13;
                        case 1:
                            v4.d.m(qVar2, "$function");
                            double d14 = qVar2.f8781e;
                            double d15 = qVar2.f8780d;
                            return d11 >= d14 * d15 ? (Math.pow(d11 - qVar2.f8782f, 1.0d / qVar2.f8777a) - qVar2.f8779c) / qVar2.f8778b : (d11 - qVar2.f8783g) / d15;
                        case 2:
                            v4.d.m(qVar2, "$function");
                            return d11 >= qVar2.f8781e ? Math.pow((qVar2.f8778b * d11) + qVar2.f8779c, qVar2.f8777a) : d11 * qVar2.f8780d;
                        default:
                            v4.d.m(qVar2, "$function");
                            if (d11 >= qVar2.f8781e) {
                                return Math.pow((qVar2.f8778b * d11) + qVar2.f8779c, qVar2.f8777a) + qVar2.f8782f;
                            }
                            return qVar2.f8783g + (qVar2.f8780d * d11);
                    }
                }
            };
        }
        i iVar3 = iVar;
        if (d9 == 0.0d && d10 == 0.0d) {
            final int i12 = 2;
            iVar2 = new i() { // from class: t0.n
                @Override // t0.i
                public final double c(double d11) {
                    int i13 = i12;
                    q qVar2 = qVar;
                    switch (i13) {
                        case 0:
                            v4.d.m(qVar2, "$function");
                            double d12 = qVar2.f8781e;
                            double d13 = qVar2.f8780d;
                            return d11 >= d12 * d13 ? (Math.pow(d11, 1.0d / qVar2.f8777a) - qVar2.f8779c) / qVar2.f8778b : d11 / d13;
                        case 1:
                            v4.d.m(qVar2, "$function");
                            double d14 = qVar2.f8781e;
                            double d15 = qVar2.f8780d;
                            return d11 >= d14 * d15 ? (Math.pow(d11 - qVar2.f8782f, 1.0d / qVar2.f8777a) - qVar2.f8779c) / qVar2.f8778b : (d11 - qVar2.f8783g) / d15;
                        case 2:
                            v4.d.m(qVar2, "$function");
                            return d11 >= qVar2.f8781e ? Math.pow((qVar2.f8778b * d11) + qVar2.f8779c, qVar2.f8777a) : d11 * qVar2.f8780d;
                        default:
                            v4.d.m(qVar2, "$function");
                            if (d11 >= qVar2.f8781e) {
                                return Math.pow((qVar2.f8778b * d11) + qVar2.f8779c, qVar2.f8777a) + qVar2.f8782f;
                            }
                            return qVar2.f8783g + (qVar2.f8780d * d11);
                    }
                }
            };
        } else {
            final int i13 = 3;
            iVar2 = new i() { // from class: t0.n
                @Override // t0.i
                public final double c(double d11) {
                    int i14 = i13;
                    q qVar2 = qVar;
                    switch (i14) {
                        case 0:
                            v4.d.m(qVar2, "$function");
                            double d12 = qVar2.f8781e;
                            double d13 = qVar2.f8780d;
                            return d11 >= d12 * d13 ? (Math.pow(d11, 1.0d / qVar2.f8777a) - qVar2.f8779c) / qVar2.f8778b : d11 / d13;
                        case 1:
                            v4.d.m(qVar2, "$function");
                            double d14 = qVar2.f8781e;
                            double d15 = qVar2.f8780d;
                            return d11 >= d14 * d15 ? (Math.pow(d11 - qVar2.f8782f, 1.0d / qVar2.f8777a) - qVar2.f8779c) / qVar2.f8778b : (d11 - qVar2.f8783g) / d15;
                        case 2:
                            v4.d.m(qVar2, "$function");
                            return d11 >= qVar2.f8781e ? Math.pow((qVar2.f8778b * d11) + qVar2.f8779c, qVar2.f8777a) : d11 * qVar2.f8780d;
                        default:
                            v4.d.m(qVar2, "$function");
                            if (d11 >= qVar2.f8781e) {
                                return Math.pow((qVar2.f8778b * d11) + qVar2.f8779c, qVar2.f8777a) + qVar2.f8782f;
                            }
                            return qVar2.f8783g + (qVar2.f8780d * d11);
                    }
                }
            };
        }
        this(str, fArr, rVar, null, iVar3, iVar2, 0.0f, 1.0f, qVar, i9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:38:0x0215  */
    /* JADX WARN: Code duplicated, block: B:63:0x0264  */
    /* JADX WARN: Code duplicated, block: B:65:0x027c  */
    /* JADX WARN: Code duplicated, block: B:66:0x027e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0282  */
    /* JADX WARN: Code duplicated, block: B:71:0x0295  */
    /* JADX WARN: Code duplicated, block: B:72:0x0297  */
    /* JADX WARN: Code duplicated, block: B:75:0x029b A[LOOP:1: B:61:0x025e->B:75:0x029b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:86:0x02a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x02a2 A[SYNTHETIC] */
    public p(String str, float[] fArr, r rVar, float[] fArr2, i iVar, i iVar2, float f9, float f10, q qVar, int i9) {
        p pVar;
        double d9;
        boolean z;
        boolean z8;
        super(str, c.f8710a, i9);
        v4.d.m(str, "name");
        v4.d.m(fArr, "primaries");
        v4.d.m(iVar, "oetf");
        v4.d.m(iVar2, "eotf");
        this.f8765d = rVar;
        this.f8766e = f9;
        this.f8767f = f10;
        this.f8768g = qVar;
        this.f8772k = iVar;
        boolean z9 = false;
        z9 = false;
        z9 = false;
        z9 = false;
        z9 = false;
        z9 = false;
        this.f8773l = new m(this, z9 ? 1 : 0);
        this.f8774m = iVar2;
        this.f8775n = new m(this, 1);
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f9 >= f10) {
            throw new IllegalArgumentException("Invalid range: min=" + f9 + ", max=" + f10 + "; min must be strictly < max");
        }
        float[] fArr3 = new float[6];
        if (fArr.length == 9) {
            float f11 = fArr[0];
            float f12 = fArr[1];
            float f13 = f11 + f12 + fArr[2];
            fArr3[0] = f11 / f13;
            fArr3[1] = f12 / f13;
            float f14 = fArr[3];
            float f15 = fArr[4];
            float f16 = f14 + f15 + fArr[5];
            fArr3[2] = f14 / f16;
            fArr3[3] = f15 / f16;
            float f17 = fArr[6];
            float f18 = fArr[7];
            float f19 = f17 + f18 + fArr[8];
            fArr3[4] = f17 / f19;
            fArr3[5] = f18 / f19;
        } else {
            System.arraycopy(fArr, 0, fArr3, 0, 6);
        }
        this.f8769h = fArr3;
        if (fArr2 == null) {
            float f20 = fArr3[0];
            float f21 = fArr3[1];
            float f22 = fArr3[2];
            float f23 = fArr3[3];
            float f24 = fArr3[4];
            float f25 = fArr3[5];
            float f26 = 1;
            float f27 = (f26 - f20) / f21;
            float f28 = (f26 - f22) / f23;
            float f29 = (f26 - f24) / f25;
            float f30 = rVar.f8784a;
            float f31 = rVar.f8785b;
            float f32 = (f26 - f30) / f31;
            float f33 = f20 / f21;
            float f34 = (f22 / f23) - f33;
            float f35 = (f30 / f31) - f33;
            float f36 = f28 - f27;
            float f37 = (f24 / f25) - f33;
            float f38 = (((f32 - f27) * f34) - (f35 * f36)) / (((f29 - f27) * f34) - (f36 * f37));
            float f39 = (f35 - (f37 * f38)) / f34;
            float f40 = (1.0f - f39) - f38;
            float f41 = f40 / f21;
            float f42 = f39 / f23;
            float f43 = f38 / f25;
            this.f8770i = new float[]{f41 * f20, f40, ((1.0f - f20) - f21) * f41, f42 * f22, f39, ((1.0f - f22) - f23) * f42, f43 * f24, f38, ((1.0f - f24) - f25) * f43};
        } else {
            if (fArr2.length != 9) {
                throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
            }
            this.f8770i = fArr2;
        }
        this.f8771j = q4.a.a0(this.f8770i);
        float fC = s5.e.c(fArr3);
        float[] fArr4 = e.f8718a;
        if (fC / s5.e.c(e.f8719b) > 0.9f) {
            float[] fArr5 = e.f8718a;
            float f44 = fArr3[0] - fArr5[0];
            float f45 = fArr3[1] - fArr5[1];
            float[] fArr6 = {f44, f45, fArr3[2] - fArr5[2], fArr3[3] - fArr5[3], fArr3[4] - fArr5[4], fArr3[5] - fArr5[5]};
            if (s5.e.e(f44, f45, fArr5[0] - fArr5[4], fArr5[1] - fArr5[5]) >= 0.0f && s5.e.e(fArr5[0] - fArr5[2], fArr5[1] - fArr5[3], fArr6[0], fArr6[1]) >= 0.0f && s5.e.e(fArr6[2], fArr6[3], fArr5[2] - fArr5[0], fArr5[3] - fArr5[1]) >= 0.0f && s5.e.e(fArr5[2] - fArr5[4], fArr5[3] - fArr5[5], fArr6[2], fArr6[3]) >= 0.0f && s5.e.e(fArr6[4], fArr6[5], fArr5[4] - fArr5[2], fArr5[5] - fArr5[3]) >= 0.0f) {
                if (s5.e.e(fArr5[4] - fArr5[0], fArr5[5] - fArr5[1], fArr6[4], fArr6[5]) < 0.0f) {
                }
            }
            int i10 = (f9 > 0.0f ? 1 : (f9 == 0.0f ? 0 : -1));
        } else {
            int i11 = (f9 > 0.0f ? 1 : (f9 == 0.0f ? 0 : -1));
        }
        if (i9 != 0) {
            float[] fArr7 = e.f8718a;
            if (fArr3 == fArr7) {
                if (q4.a.B(rVar, j.f8752d) && f9 == 0.0f && f10 == 1.0f) {
                    float[] fArr8 = e.f8718a;
                    pVar = e.f8720c;
                    for (d9 = 0.0d; d9 <= 1.0d; d9 += 0.00392156862745098d) {
                        if (Math.abs(iVar.c(d9) - pVar.f8772k.c(d9)) <= 0.001d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            if (Math.abs(iVar2.c(d9) - pVar.f8774m.c(d9)) <= 0.001d) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (!z8) {
                            }
                        }
                    }
                    z9 = true;
                }
            } else {
                for (int i12 = 0; i12 < 6; i12++) {
                    if (Float.compare(fArr3[i12], fArr7[i12]) == 0 || Math.abs(fArr3[i12] - fArr7[i12]) <= 0.001f) {
                    }
                }
                if (q4.a.B(rVar, j.f8752d)) {
                    float[] fArr9 = e.f8718a;
                    pVar = e.f8720c;
                    while (d9 <= 1.0d) {
                        if (Math.abs(iVar.c(d9) - pVar.f8772k.c(d9)) <= 0.001d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            if (Math.abs(iVar2.c(d9) - pVar.f8774m.c(d9)) <= 0.001d) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (!z8) {
                            }
                        }
                    }
                    z9 = true;
                }
            }
        } else {
            z9 = true;
        }
        this.f8776o = z9;
    }
}

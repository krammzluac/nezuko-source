package j2;

import android.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f5621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f5622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f5623e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f5624f;

    public a(float f9, float f10, float f11, float f12, float f13, float f14) {
        this.f5619a = f9;
        this.f5620b = f10;
        this.f5621c = f11;
        this.f5622d = f12;
        this.f5623e = f13;
        this.f5624f = f14;
    }

    public static a a(int i9) {
        q qVar = q.f5655k;
        float fB = b.b(Color.red(i9));
        float fB2 = b.b(Color.green(i9));
        float fB3 = b.b(Color.blue(i9));
        float[][] fArr = b.f5628d;
        float[] fArr2 = fArr[0];
        float f9 = (fArr2[2] * fB3) + (fArr2[1] * fB2) + (fArr2[0] * fB);
        float[] fArr3 = fArr[1];
        float f10 = (fArr3[2] * fB3) + (fArr3[1] * fB2) + (fArr3[0] * fB);
        float[] fArr4 = fArr[2];
        float f11 = (fB3 * fArr4[2]) + (fB2 * fArr4[1]) + (fB * fArr4[0]);
        float[][] fArr5 = b.f5625a;
        float[] fArr6 = fArr5[0];
        float f12 = (fArr6[2] * f11) + (fArr6[1] * f10) + (fArr6[0] * f9);
        float[] fArr7 = fArr5[1];
        float f13 = (fArr7[2] * f11) + (fArr7[1] * f10) + (fArr7[0] * f9);
        float[] fArr8 = fArr5[2];
        float f14 = (f11 * fArr8[2]) + (f10 * fArr8[1]) + (f9 * fArr8[0]);
        float[] fArr9 = qVar.f5662g;
        float f15 = fArr9[0] * f12;
        float f16 = fArr9[1] * f13;
        float f17 = fArr9[2] * f14;
        float fAbs = Math.abs(f15);
        float f18 = qVar.f5663h;
        float fPow = (float) Math.pow(((double) (fAbs * f18)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (Math.abs(f16) * f18)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (Math.abs(f17) * f18)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f15) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f16) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f17) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d9 = fSignum3;
        float f19 = ((float) (((((double) fSignum2) * (-12.0d)) + (((double) fSignum) * 11.0d)) + d9)) / 11.0f;
        float f20 = ((float) (((double) (fSignum + fSignum2)) - (d9 * 2.0d))) / 9.0f;
        float f21 = fSignum2 * 20.0f;
        float f22 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f21)) / 20.0f;
        float f23 = (((fSignum * 40.0f) + f21) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f20, f19)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f24 = fAtan2;
        float f25 = (3.1415927f * f24) / 180.0f;
        float f26 = f23 * qVar.f5657b;
        float f27 = qVar.f5656a;
        float f28 = qVar.f5659d;
        float fPow4 = ((float) Math.pow(f26 / f27, qVar.f5665j * f28)) * 100.0f;
        Math.sqrt(fPow4 / 100.0f);
        float f29 = f27 + 4.0f;
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, qVar.f5661f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) f24) < 20.14d ? 360.0f + f24 : f24)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * qVar.f5660e) * qVar.f5658c) * ((float) Math.sqrt((f20 * f20) + (f19 * f19)))) / (f22 + 0.305f), 0.9d));
        float fSqrt = fPow5 * ((float) Math.sqrt(((double) fPow4) / 100.0d));
        float f30 = qVar.f5664i * fSqrt;
        Math.sqrt((fPow5 * f28) / f29);
        float f31 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f30 * 0.0228f) + 1.0f)) * 43.85965f;
        double d10 = f25;
        return new a(f24, fSqrt, fPow4, f31, fLog * ((float) Math.cos(d10)), fLog * ((float) Math.sin(d10)));
    }

    public static a b(float f9, float f10, float f11) {
        q qVar = q.f5655k;
        float f12 = qVar.f5659d;
        double d9 = ((double) f9) / 100.0d;
        Math.sqrt(d9);
        float f13 = qVar.f5656a + 4.0f;
        float f14 = qVar.f5664i * f10;
        Math.sqrt(((f10 / ((float) Math.sqrt(d9))) * qVar.f5659d) / f13);
        float f15 = (1.7f * f9) / ((0.007f * f9) + 1.0f);
        float fLog = ((float) Math.log((((double) f14) * 0.0228d) + 1.0d)) * 43.85965f;
        double d10 = (3.1415927f * f11) / 180.0f;
        return new a(f11, f10, f9, f15, fLog * ((float) Math.cos(d10)), fLog * ((float) Math.sin(d10)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    public final int c(q qVar) {
        float fSqrt;
        float f9 = this.f5620b;
        double d9 = f9;
        float f10 = this.f5621c;
        if (d9 != 0.0d) {
            double d10 = f10;
            if (d10 == 0.0d) {
                fSqrt = 0.0f;
            } else {
                fSqrt = f9 / ((float) Math.sqrt(d10 / 100.0d));
            }
        } else {
            fSqrt = 0.0f;
        }
        float fPow = (float) Math.pow(((double) fSqrt) / Math.pow(1.64d - Math.pow(0.29d, qVar.f5661f), 0.73d), 1.1111111111111112d);
        double d11 = (this.f5619a * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + d11) + 3.8d)) * 0.25f;
        float fPow2 = qVar.f5656a * ((float) Math.pow(((double) f10) / 100.0d, (1.0d / ((double) qVar.f5659d)) / ((double) qVar.f5665j)));
        float f11 = fCos * 3846.1538f * qVar.f5660e * qVar.f5658c;
        float f12 = fPow2 / qVar.f5657b;
        float fSin = (float) Math.sin(d11);
        float fCos2 = (float) Math.cos(d11);
        float f13 = (((0.305f + f12) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + (((11.0f * fPow) * fCos2) + (f11 * 23.0f)));
        float f14 = fCos2 * f13;
        float f15 = f13 * fSin;
        float f16 = f12 * 460.0f;
        float f17 = ((288.0f * f15) + ((451.0f * f14) + f16)) / 1403.0f;
        float f18 = ((f16 - (891.0f * f14)) - (261.0f * f15)) / 1403.0f;
        float f19 = ((f16 - (f14 * 220.0f)) - (f15 * 6300.0f)) / 1403.0f;
        float fMax = (float) Math.max(0.0d, (((double) Math.abs(f17)) * 27.13d) / (400.0d - ((double) Math.abs(f17))));
        float fSignum = Math.signum(f17);
        float f20 = 100.0f / qVar.f5663h;
        float fPow3 = fSignum * f20 * ((float) Math.pow(fMax, 2.380952380952381d));
        float fSignum2 = Math.signum(f18) * f20 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f18)) * 27.13d) / (400.0d - ((double) Math.abs(f18)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f19) * f20 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f19)) * 27.13d) / (400.0d - ((double) Math.abs(f19)))), 2.380952380952381d));
        float[] fArr = qVar.f5662g;
        float f21 = fPow3 / fArr[0];
        float f22 = fSignum2 / fArr[1];
        float f23 = fSignum3 / fArr[2];
        float[][] fArr2 = b.f5626b;
        float[] fArr3 = fArr2[0];
        float f24 = (fArr3[2] * f23) + (fArr3[1] * f22) + (fArr3[0] * f21);
        float[] fArr4 = fArr2[1];
        float f25 = (fArr4[2] * f23) + (fArr4[1] * f22) + (fArr4[0] * f21);
        float[] fArr5 = fArr2[2];
        return k2.a.a(f24, f25, (f23 * fArr5[2]) + (f22 * fArr5[1]) + (f21 * fArr5[0]));
    }
}

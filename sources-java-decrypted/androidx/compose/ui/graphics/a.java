package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.os.Build;
import n0.o;
import s0.d0;
import s0.e;
import s0.g;
import s0.j0;
import s0.k;
import s0.r;
import s0.t;
import s0.u;
import s0.z;
import t0.c;
import t0.d;
import t0.m;
import t0.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final long a(float f9, float f10, float f11, float f12, d dVar) {
        v4.d.m(dVar, "colorSpace");
        float fB = dVar.b(0);
        if (f9 <= dVar.a(0) && fB <= f9) {
            float fB2 = dVar.b(1);
            if (f10 <= dVar.a(1) && fB2 <= f10) {
                float fB3 = dVar.b(2);
                if (f11 <= dVar.a(2) && fB3 <= f11 && 0.0f <= f12 && f12 <= 1.0f) {
                    if (dVar.c()) {
                        long j5 = (((long) ((((((int) ((f9 * 255.0f) + 0.5f)) << 16) | (((int) ((f12 * 255.0f) + 0.5f)) << 24)) | (((int) ((f10 * 255.0f) + 0.5f)) << 8)) | ((int) ((f11 * 255.0f) + 0.5f)))) & 4294967295L) << 32;
                        int i9 = r.f8403h;
                        return j5;
                    }
                    int i10 = c.f8714e;
                    if (((int) (dVar.f8716b >> 32)) != 3) {
                        throw new IllegalArgumentException("Color only works with ColorSpaces with 3 components".toString());
                    }
                    int i11 = dVar.f8717c;
                    if (i11 == -1) {
                        throw new IllegalArgumentException("Unknown color space, please use a color space in ColorSpaces".toString());
                    }
                    long jA = ((((long) t.a(f10)) & 65535) << 32) | ((((long) t.a(f9)) & 65535) << 48) | ((((long) t.a(f11)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f12, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i11) & 63);
                    int i12 = r.f8403h;
                    return jA;
                }
            }
        }
        throw new IllegalArgumentException(("red = " + f9 + ", green = " + f10 + ", blue = " + f11 + ", alpha = " + f12 + " outside the range for " + dVar).toString());
    }

    public static final long b(long j5) {
        long j9 = (j5 & 4294967295L) << 32;
        int i9 = r.f8403h;
        return j9;
    }

    public static long c(int i9, int i10, int i11) {
        long j5 = ((long) (((((i9 & 255) << 16) | (-16777216)) | ((i10 & 255) << 8)) | (i11 & 255))) << 32;
        int i12 = r.f8403h;
        return j5;
    }

    public static final e d() {
        return new e(new Paint(7));
    }

    public static final g e() {
        return new g(new Path());
    }

    public static final long f(long j5, long j9) {
        float f9;
        float f10;
        long jA = r.a(j5, r.f(j9));
        float fD = r.d(j9);
        float fD2 = r.d(jA);
        float f11 = 1.0f - fD2;
        float f12 = (fD * f11) + fD2;
        float fH = r.h(jA);
        float fH2 = r.h(j9);
        float f13 = 0.0f;
        if (f12 == 0.0f) {
            f9 = 0.0f;
        } else {
            f9 = (((fH2 * fD) * f11) + (fH * fD2)) / f12;
        }
        float fG = r.g(jA);
        float fG2 = r.g(j9);
        if (f12 == 0.0f) {
            f10 = 0.0f;
        } else {
            f10 = (((fG2 * fD) * f11) + (fG * fD2)) / f12;
        }
        float fE = r.e(jA);
        float fE2 = r.e(j9);
        if (f12 != 0.0f) {
            f13 = (((fE2 * fD) * f11) + (fE * fD2)) / f12;
        }
        return a(f9, f10, f13, f12, r.f(j9));
    }

    public static final o g(o oVar, i7.c cVar) {
        v4.d.m(oVar, "<this>");
        v4.d.m(cVar, "block");
        return oVar.c(new BlockGraphicsLayerElement(cVar));
    }

    public static o h(o oVar, float f9, d0 d0Var, boolean z, int i9) {
        float f10 = (i9 & 1) != 0 ? 1.0f : 0.0f;
        float f11 = (i9 & 2) != 0 ? 1.0f : 0.0f;
        float f12 = (i9 & 4) != 0 ? 1.0f : f9;
        float f13 = (i9 & 512) != 0 ? 8.0f : 0.0f;
        long j5 = (i9 & 1024) != 0 ? j0.f8386b : 0L;
        d0 d0Var2 = (i9 & 2048) != 0 ? z.f8414a : d0Var;
        boolean z8 = (i9 & 4096) != 0 ? false : z;
        long j9 = (i9 & 16384) != 0 ? u.f8409a : 0L;
        long j10 = (i9 & 32768) != 0 ? u.f8409a : 0L;
        v4.d.m(oVar, "$this$graphicsLayer");
        v4.d.m(d0Var2, "shape");
        return oVar.c(new GraphicsLayerModifierNodeElement(f10, f11, f12, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f13, j5, d0Var2, z8, j9, j10, 0));
    }

    public static final float i(long j5) {
        d dVarF = r.f(j5);
        if (!c.a(dVarF.f8716b, c.f8710a)) {
            throw new IllegalArgumentException(("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) c.b(dVarF.f8716b))).toString());
        }
        double dH = r.h(j5);
        m mVar = ((p) dVarF).f8775n;
        double dC = mVar.c(dH);
        float fC = (float) ((mVar.c(r.e(j5)) * 0.0722d) + (mVar.c(r.g(j5)) * 0.7152d) + (dC * 0.2126d));
        if (fC <= 0.0f) {
            return 0.0f;
        }
        if (fC >= 1.0f) {
            return 1.0f;
        }
        return fC;
    }

    public static final void j(Matrix matrix, float[] fArr) {
        v4.d.m(fArr, "$this$setFrom");
        v4.d.m(matrix, "matrix");
        matrix.getValues(fArr);
        float f9 = fArr[0];
        float f10 = fArr[1];
        float f11 = fArr[2];
        float f12 = fArr[3];
        float f13 = fArr[4];
        float f14 = fArr[5];
        float f15 = fArr[6];
        float f16 = fArr[7];
        float f17 = fArr[8];
        fArr[0] = f9;
        fArr[1] = f12;
        fArr[2] = 0.0f;
        fArr[3] = f15;
        fArr[4] = f10;
        fArr[5] = f13;
        fArr[6] = 0.0f;
        fArr[7] = f16;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f11;
        fArr[13] = f14;
        fArr[14] = 0.0f;
        fArr[15] = f17;
    }

    public static final BlendMode k(int i9) {
        if (k.a(i9, 0)) {
            return BlendMode.CLEAR;
        }
        if (k.a(i9, 1)) {
            return BlendMode.SRC;
        }
        if (k.a(i9, 2)) {
            return BlendMode.DST;
        }
        if (k.a(i9, 3)) {
            return BlendMode.SRC_OVER;
        }
        if (k.a(i9, 4)) {
            return BlendMode.DST_OVER;
        }
        if (k.a(i9, 5)) {
            return BlendMode.SRC_IN;
        }
        if (k.a(i9, 6)) {
            return BlendMode.DST_IN;
        }
        if (k.a(i9, 7)) {
            return BlendMode.SRC_OUT;
        }
        if (k.a(i9, 8)) {
            return BlendMode.DST_OUT;
        }
        if (k.a(i9, 9)) {
            return BlendMode.SRC_ATOP;
        }
        if (k.a(i9, 10)) {
            return BlendMode.DST_ATOP;
        }
        if (k.a(i9, 11)) {
            return BlendMode.XOR;
        }
        if (k.a(i9, 12)) {
            return BlendMode.PLUS;
        }
        if (k.a(i9, 13)) {
            return BlendMode.MODULATE;
        }
        if (k.a(i9, 14)) {
            return BlendMode.SCREEN;
        }
        if (k.a(i9, 15)) {
            return BlendMode.OVERLAY;
        }
        if (k.a(i9, 16)) {
            return BlendMode.DARKEN;
        }
        if (k.a(i9, 17)) {
            return BlendMode.LIGHTEN;
        }
        if (k.a(i9, 18)) {
            return BlendMode.COLOR_DODGE;
        }
        if (k.a(i9, 19)) {
            return BlendMode.COLOR_BURN;
        }
        if (k.a(i9, 20)) {
            return BlendMode.HARD_LIGHT;
        }
        if (k.a(i9, 21)) {
            return BlendMode.SOFT_LIGHT;
        }
        if (k.a(i9, 22)) {
            return BlendMode.DIFFERENCE;
        }
        if (k.a(i9, 23)) {
            return BlendMode.EXCLUSION;
        }
        if (k.a(i9, 24)) {
            return BlendMode.MULTIPLY;
        }
        if (k.a(i9, 25)) {
            return BlendMode.HUE;
        }
        if (k.a(i9, 26)) {
            return BlendMode.SATURATION;
        }
        if (k.a(i9, 27)) {
            return BlendMode.COLOR;
        }
        return k.a(i9, 28) ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    public static final int l(long j5) {
        float[] fArr = t0.e.f8718a;
        return (int) (r.a(j5, t0.e.f8720c) >>> 32);
    }

    public static final Bitmap.Config m(int i9) {
        if (!z.c(i9, 0)) {
            if (z.c(i9, 1)) {
                return Bitmap.Config.ALPHA_8;
            }
            if (z.c(i9, 2)) {
                return Bitmap.Config.RGB_565;
            }
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 26 && z.c(i9, 3)) {
                return Bitmap.Config.RGBA_F16;
            }
            if (i10 >= 26 && z.c(i9, 4)) {
                return Bitmap.Config.HARDWARE;
            }
        }
        return Bitmap.Config.ARGB_8888;
    }

    public static final PorterDuff.Mode n(int i9) {
        if (k.a(i9, 0)) {
            return PorterDuff.Mode.CLEAR;
        }
        if (k.a(i9, 1)) {
            return PorterDuff.Mode.SRC;
        }
        if (k.a(i9, 2)) {
            return PorterDuff.Mode.DST;
        }
        if (!k.a(i9, 3)) {
            if (k.a(i9, 4)) {
                return PorterDuff.Mode.DST_OVER;
            }
            if (k.a(i9, 5)) {
                return PorterDuff.Mode.SRC_IN;
            }
            if (k.a(i9, 6)) {
                return PorterDuff.Mode.DST_IN;
            }
            if (k.a(i9, 7)) {
                return PorterDuff.Mode.SRC_OUT;
            }
            if (k.a(i9, 8)) {
                return PorterDuff.Mode.DST_OUT;
            }
            if (k.a(i9, 9)) {
                return PorterDuff.Mode.SRC_ATOP;
            }
            if (k.a(i9, 10)) {
                return PorterDuff.Mode.DST_ATOP;
            }
            if (k.a(i9, 11)) {
                return PorterDuff.Mode.XOR;
            }
            if (k.a(i9, 12)) {
                return PorterDuff.Mode.ADD;
            }
            if (k.a(i9, 14)) {
                return PorterDuff.Mode.SCREEN;
            }
            if (k.a(i9, 15)) {
                return PorterDuff.Mode.OVERLAY;
            }
            if (k.a(i9, 16)) {
                return PorterDuff.Mode.DARKEN;
            }
            if (k.a(i9, 17)) {
                return PorterDuff.Mode.LIGHTEN;
            }
            if (k.a(i9, 13)) {
                return PorterDuff.Mode.MULTIPLY;
            }
        }
        return PorterDuff.Mode.SRC_OVER;
    }
}

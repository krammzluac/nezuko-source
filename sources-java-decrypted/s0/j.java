package s0;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static final t0.d a(Bitmap bitmap) {
        t0.d dVarB;
        v4.d.m(bitmap, "<this>");
        ColorSpace colorSpace = bitmap.getColorSpace();
        if (colorSpace != null && (dVarB = b(colorSpace)) != null) {
            return dVarB;
        }
        float[] fArr = t0.e.f8718a;
        return t0.e.f8720c;
    }

    public static final t0.d b(ColorSpace colorSpace) {
        v4.d.m(colorSpace, "<this>");
        if (!v4.d.c(colorSpace, ColorSpace.get(ColorSpace.Named.SRGB))) {
            if (v4.d.c(colorSpace, ColorSpace.get(ColorSpace.Named.ACES))) {
                return t0.e.f8732o;
            }
            if (v4.d.c(colorSpace, ColorSpace.get(ColorSpace.Named.ACESCG))) {
                return t0.e.f8733p;
            }
            if (v4.d.c(colorSpace, ColorSpace.get(ColorSpace.Named.ADOBE_RGB))) {
                return t0.e.f8730m;
            }
            if (v4.d.c(colorSpace, ColorSpace.get(ColorSpace.Named.BT2020))) {
                return t0.e.f8725h;
            }
            if (v4.d.c(colorSpace, ColorSpace.get(ColorSpace.Named.BT709))) {
                return t0.e.f8724g;
            }
            if (v4.d.c(colorSpace, ColorSpace.get(ColorSpace.Named.CIE_LAB))) {
                return t0.e.f8735r;
            }
            if (v4.d.c(colorSpace, ColorSpace.get(ColorSpace.Named.CIE_XYZ))) {
                return t0.e.f8734q;
            }
            if (v4.d.c(colorSpace, ColorSpace.get(ColorSpace.Named.DCI_P3))) {
                return t0.e.f8726i;
            }
            if (v4.d.c(colorSpace, ColorSpace.get(ColorSpace.Named.DISPLAY_P3))) {
                return t0.e.f8727j;
            }
            if (v4.d.c(colorSpace, ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB))) {
                return t0.e.f8722e;
            }
            if (v4.d.c(colorSpace, ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB))) {
                return t0.e.f8723f;
            }
            if (v4.d.c(colorSpace, ColorSpace.get(ColorSpace.Named.LINEAR_SRGB))) {
                return t0.e.f8721d;
            }
            if (v4.d.c(colorSpace, ColorSpace.get(ColorSpace.Named.NTSC_1953))) {
                return t0.e.f8728k;
            }
            if (v4.d.c(colorSpace, ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB))) {
                return t0.e.f8731n;
            }
            if (v4.d.c(colorSpace, ColorSpace.get(ColorSpace.Named.SMPTE_C))) {
                return t0.e.f8729l;
            }
        }
        return t0.e.f8720c;
    }

    public static final Bitmap c(int i9, int i10, int i11, boolean z, t0.d dVar) {
        v4.d.m(dVar, "colorSpace");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((DisplayMetrics) null, i9, i10, androidx.compose.ui.graphics.a.m(i11), z, d(dVar));
        v4.d.l(bitmapCreateBitmap, "createBitmap(\n          …orkColorSpace()\n        )");
        return bitmapCreateBitmap;
    }

    public static final ColorSpace d(t0.d dVar) {
        ColorSpace.Named named;
        v4.d.m(dVar, "<this>");
        if (v4.d.c(dVar, t0.e.f8720c)) {
            named = ColorSpace.Named.SRGB;
        } else if (v4.d.c(dVar, t0.e.f8732o)) {
            named = ColorSpace.Named.ACES;
        } else if (v4.d.c(dVar, t0.e.f8733p)) {
            named = ColorSpace.Named.ACESCG;
        } else if (v4.d.c(dVar, t0.e.f8730m)) {
            named = ColorSpace.Named.ADOBE_RGB;
        } else if (v4.d.c(dVar, t0.e.f8725h)) {
            named = ColorSpace.Named.BT2020;
        } else if (v4.d.c(dVar, t0.e.f8724g)) {
            named = ColorSpace.Named.BT709;
        } else if (v4.d.c(dVar, t0.e.f8735r)) {
            named = ColorSpace.Named.CIE_LAB;
        } else if (v4.d.c(dVar, t0.e.f8734q)) {
            named = ColorSpace.Named.CIE_XYZ;
        } else if (v4.d.c(dVar, t0.e.f8726i)) {
            named = ColorSpace.Named.DCI_P3;
        } else if (v4.d.c(dVar, t0.e.f8727j)) {
            named = ColorSpace.Named.DISPLAY_P3;
        } else if (v4.d.c(dVar, t0.e.f8722e)) {
            named = ColorSpace.Named.EXTENDED_SRGB;
        } else if (v4.d.c(dVar, t0.e.f8723f)) {
            named = ColorSpace.Named.LINEAR_EXTENDED_SRGB;
        } else if (v4.d.c(dVar, t0.e.f8721d)) {
            named = ColorSpace.Named.LINEAR_SRGB;
        } else if (v4.d.c(dVar, t0.e.f8728k)) {
            named = ColorSpace.Named.NTSC_1953;
        } else if (v4.d.c(dVar, t0.e.f8731n)) {
            named = ColorSpace.Named.PRO_PHOTO_RGB;
        } else {
            named = v4.d.c(dVar, t0.e.f8729l) ? ColorSpace.Named.SMPTE_C : ColorSpace.Named.SRGB;
        }
        ColorSpace colorSpace = ColorSpace.get(named);
        v4.d.l(colorSpace, "get(frameworkNamedSpace)");
        return colorSpace;
    }
}

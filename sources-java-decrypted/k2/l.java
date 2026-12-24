package k2;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.ParcelFileDescriptor;
import d.g0;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class l extends g0 {
    public static Font A(FontFamily fontFamily, int i9) {
        FontStyle fontStyle = new FontStyle((i9 & 1) != 0 ? 700 : 400, (i9 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iB = B(fontStyle, font.getStyle());
        for (int i10 = 1; i10 < fontFamily.getSize(); i10++) {
            Font font2 = fontFamily.getFont(i10);
            int iB2 = B(fontStyle, font2.getStyle());
            if (iB2 < iB) {
                font = font2;
                iB = iB2;
            }
        }
        return font;
    }

    public static int B(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // d.g0
    public final Typeface o(Context context, j2.f fVar, Resources resources, int i9) {
        try {
            FontFamily.Builder builder = null;
            for (j2.g gVar : fVar.f5630a) {
                try {
                    Font fontBuild = new Font.Builder(resources, gVar.f5636f).setWeight(gVar.f5632b).setSlant(gVar.f5633c ? 1 : 0).setTtcIndex(gVar.f5635e).setFontVariationSettings(gVar.f5634d).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(A(fontFamilyBuild, i9).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // d.g0
    public final Typeface p(Context context, o2.h[] hVarArr, int i9) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily.Builder builder = null;
            for (o2.h hVar : hVarArr) {
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(hVar.f6850a, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                        }
                    } else {
                        try {
                            Font fontBuild = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(hVar.f6852c).setSlant(hVar.f6853d ? 1 : 0).setTtcIndex(hVar.f6851b).build();
                            if (builder == null) {
                                builder = new FontFamily.Builder(fontBuild);
                            } else {
                                builder.addFont(fontBuild);
                            }
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(A(fontFamilyBuild, i9).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // d.g0
    public final Typeface q(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // d.g0
    public final Typeface r(Context context, Resources resources, int i9, String str, int i10) {
        try {
            Font fontBuild = new Font.Builder(resources, i9).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // d.g0
    public final o2.h t(int i9, o2.h[] hVarArr) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}

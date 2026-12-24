package j2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f5652a = new ThreadLocal();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f5653b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f5654c = new Object();

    public static void a(l lVar, int i9, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f5654c) {
            try {
                WeakHashMap weakHashMap = f5653b;
                SparseArray sparseArray = (SparseArray) weakHashMap.get(lVar);
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    weakHashMap.put(lVar, sparseArray);
                }
                sparseArray.append(i9, new k(colorStateList, lVar.f5644a.getConfiguration(), theme));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b3  */
    public static Typeface b(Context context, int i9, TypedValue typedValue, int i10, i8.d dVar, boolean z, boolean z8) {
        String str;
        Resources resources = context.getResources();
        resources.getValue(i9, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i9) + "\" (" + Integer.toHexString(i9) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceA = null;
        if (string.startsWith("res/")) {
            int i11 = typedValue.assetCookie;
            o.f fVar = k2.g.f5906b;
            Typeface typefaceR = (Typeface) fVar.b(k2.g.b(resources, i9, string, i11, i10));
            if (typefaceR != null) {
                if (dVar != null) {
                    dVar.h(typefaceR);
                }
            } else if (!z8) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        e eVarF = a6.b.F(resources.getXml(i9), resources);
                        if (eVarF == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (dVar != null) {
                                dVar.g(-3);
                            }
                        } else {
                            typefaceA = k2.g.a(context, eVarF, resources, i9, string, typedValue.assetCookie, i10, dVar, z);
                        }
                    } else {
                        int i12 = typedValue.assetCookie;
                        typefaceR = k2.g.f5905a.r(context, resources, i9, string, i10);
                        if (typefaceR != null) {
                            fVar.c(k2.g.b(resources, i9, string, i12, i10), typefaceR);
                        }
                        if (dVar != null) {
                            if (typefaceR != null) {
                                dVar.h(typefaceR);
                            } else {
                                dVar.g(-3);
                            }
                        }
                    }
                } catch (IOException e9) {
                    e = e9;
                    str = "Failed to read xml resource ";
                    Log.e("ResourcesCompat", str.concat(string), e);
                    if (dVar != null) {
                        dVar.g(-3);
                    }
                } catch (XmlPullParserException e10) {
                    e = e10;
                    str = "Failed to parse xml resource ";
                    Log.e("ResourcesCompat", str.concat(string), e);
                    if (dVar != null) {
                        dVar.g(-3);
                    }
                }
            }
            typefaceA = typefaceR;
        } else if (dVar != null) {
            dVar.g(-3);
        }
        if (typefaceA != null || dVar != null || z8) {
            return typefaceA;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i9) + " could not be retrieved.");
    }
}

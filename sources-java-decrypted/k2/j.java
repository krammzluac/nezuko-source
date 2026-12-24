package k2;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class j extends h {
    public final Constructor A;
    public final Method B;
    public final Method C;
    public final Method D;
    public final Method E;
    public final Method F;
    public final Class z;

    public j() {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method methodI;
        Method methodJ;
        Method method2;
        Method methodK;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            methodI = I(cls);
            methodJ = J(cls);
            method2 = cls.getMethod("freeze", new Class[0]);
            method = cls.getMethod("abortCreation", new Class[0]);
            methodK = K(cls);
        } catch (ClassNotFoundException | NoSuchMethodException e9) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e9.getClass().getName()), e9);
            cls = null;
            method = null;
            constructor = null;
            methodI = null;
            methodJ = null;
            method2 = null;
            methodK = null;
        }
        this.z = cls;
        this.A = constructor;
        this.B = methodI;
        this.C = methodJ;
        this.D = method2;
        this.E = method;
        this.F = methodK;
    }

    public static Method I(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public static Method J(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    public final void C(Object obj) {
        try {
            this.E.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean D(Context context, Object obj, String str, int i9, int i10, int i11, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.B.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface E(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.z, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.F.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean F(Object obj) {
        try {
            return ((Boolean) this.D.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final boolean G() {
        Method method = this.B;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return method != null;
    }

    public final Object H() {
        try {
            return this.A.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method K(Class cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance((Class<?>) cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // k2.h, d.g0
    public final Typeface o(Context context, j2.f fVar, Resources resources, int i9) {
        if (!G()) {
            return super.o(context, fVar, resources, i9);
        }
        Object objH = H();
        if (objH == null) {
            return null;
        }
        for (j2.g gVar : fVar.f5630a) {
            if (!D(context, objH, gVar.f5631a, gVar.f5635e, gVar.f5632b, gVar.f5633c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(gVar.f5634d))) {
                C(objH);
                return null;
            }
        }
        if (F(objH)) {
            return E(objH);
        }
        return null;
    }

    @Override // k2.h, d.g0
    public final Typeface p(Context context, o2.h[] hVarArr, int i9) {
        Typeface typefaceE;
        if (hVarArr.length < 1) {
            return null;
        }
        if (!G()) {
            o2.h hVarT = t(i9, hVarArr);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(hVarT.f6850a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(hVarT.f6852c).setItalic(hVarT.f6853d).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } catch (Throwable th) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException unused) {
                return null;
            }
        }
        HashMap map = new HashMap();
        for (o2.h hVar : hVarArr) {
            if (hVar.f6854e == 0) {
                Uri uri = hVar.f6850a;
                if (!map.containsKey(uri)) {
                    map.put(uri, q4.a.h0(context, uri));
                }
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        Object objH = H();
        if (objH == null) {
            return null;
        }
        boolean z = false;
        for (o2.h hVar2 : hVarArr) {
            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(hVar2.f6850a);
            if (byteBuffer != null) {
                try {
                    if (!((Boolean) this.C.invoke(objH, byteBuffer, Integer.valueOf(hVar2.f6851b), null, Integer.valueOf(hVar2.f6852c), Integer.valueOf(hVar2.f6853d ? 1 : 0))).booleanValue()) {
                        C(objH);
                        return null;
                    }
                    z = true;
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            }
        }
        if (!z) {
            C(objH);
            return null;
        }
        if (F(objH) && (typefaceE = E(objH)) != null) {
            return Typeface.create(typefaceE, i9);
        }
        return null;
    }

    @Override // d.g0
    public final Typeface r(Context context, Resources resources, int i9, String str, int i10) {
        if (!G()) {
            return super.r(context, resources, i9, str, i10);
        }
        Object objH = H();
        if (objH == null) {
            return null;
        }
        if (!D(context, objH, str, 0, -1, -1, null)) {
            C(objH);
            return null;
        }
        if (F(objH)) {
            return E(objH);
        }
        return null;
    }
}

package k2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import d.g0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class h extends g0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static Class f5907u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static Constructor f5908v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static Method f5909w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static Method f5910x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static boolean f5911y = false;

    public h() {
        super(15, (a2.a) null);
    }

    public static boolean A(Object obj, String str, int i9, boolean z) {
        B();
        try {
            return ((Boolean) f5909w.invoke(obj, str, Integer.valueOf(i9), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e9) {
            throw new RuntimeException(e9);
        }
    }

    public static void B() {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        if (f5911y) {
            return;
        }
        f5911y = true;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e9) {
            Log.e("TypefaceCompatApi21Impl", e9.getClass().getName(), e9);
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        f5908v = constructor;
        f5907u = cls;
        f5909w = method2;
        f5910x = method;
    }

    @Override // d.g0
    public Typeface o(Context context, j2.f fVar, Resources resources, int i9) {
        B();
        try {
            Object objNewInstance = f5908v.newInstance(new Object[0]);
            for (j2.g gVar : fVar.f5630a) {
                File fileX = q4.a.X(context);
                if (fileX == null) {
                    return null;
                }
                try {
                    if (!q4.a.I(fileX, resources, gVar.f5636f)) {
                        fileX.delete();
                        return null;
                    }
                    boolean zA = A(objNewInstance, fileX.getPath(), gVar.f5632b, gVar.f5633c);
                    fileX.delete();
                    if (!zA) {
                        return null;
                    }
                } catch (RuntimeException unused) {
                    fileX.delete();
                    return null;
                } catch (Throwable th) {
                    fileX.delete();
                    throw th;
                }
            }
            B();
            try {
                Object objNewInstance2 = Array.newInstance((Class<?>) f5907u, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) f5910x.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e9) {
                throw new RuntimeException(e9);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // d.g0
    public Typeface p(Context context, o2.h[] hVarArr, int i9) {
        File file;
        if (hVarArr.length < 1) {
            return null;
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(t(i9, hVarArr).f6850a, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                try {
                    String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptorOpenFileDescriptor.getFd());
                    file = OsConstants.S_ISREG(Os.stat(str).st_mode) ? new File(str) : null;
                } catch (ErrnoException unused) {
                }
                if (file != null && file.canRead()) {
                    Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceCreateFromFile;
                }
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    Typeface typefaceQ = q(context, fileInputStream);
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceQ;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException unused2) {
            return null;
        }
    }
}

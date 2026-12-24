package k2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import d.g0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i extends g0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Class f5912u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Constructor f5913v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Method f5914w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Method f5915x;

    static {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e9) {
            Log.e("TypefaceCompatApi24Impl", e9.getClass().getName(), e9);
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        f5913v = constructor;
        f5912u = cls;
        f5914w = method2;
        f5915x = method;
    }

    public static boolean A(Object obj, ByteBuffer byteBuffer, int i9, int i10, boolean z) {
        try {
            return ((Boolean) f5914w.invoke(obj, byteBuffer, Integer.valueOf(i9), null, Integer.valueOf(i10), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface B(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f5912u, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f5915x.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b A[LOOP:0: B:9:0x0016->B:37:0x006b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x005d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x006a A[SYNTHETIC] */
    @Override // d.g0
    public final Typeface o(Context context, j2.f fVar, Resources resources, int i9) {
        Object objNewInstance;
        MappedByteBuffer map;
        try {
            objNewInstance = f5913v.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        for (j2.g gVar : fVar.f5630a) {
            int i10 = gVar.f5636f;
            File fileX = q4.a.X(context);
            if (fileX != null) {
                try {
                    if (q4.a.I(fileX, resources, i10)) {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(fileX);
                            try {
                                FileChannel channel = fileInputStream.getChannel();
                                map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                fileInputStream.close();
                                fileX.delete();
                            } catch (Throwable th) {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (IOException unused2) {
                            map = null;
                        }
                    } else {
                        fileX.delete();
                    }
                    if (map == null) {
                        return null;
                    }
                    if (!A(objNewInstance, map, gVar.f5635e, gVar.f5632b, gVar.f5633c)) {
                        return null;
                    }
                } catch (Throwable th3) {
                    fileX.delete();
                    throw th3;
                }
            }
            map = null;
            if (map == null) {
                return null;
            }
            if (!A(objNewInstance, map, gVar.f5635e, gVar.f5632b, gVar.f5633c)) {
                return null;
            }
        }
        return B(objNewInstance);
    }

    @Override // d.g0
    public final Typeface p(Context context, o2.h[] hVarArr, int i9) {
        Object objNewInstance;
        try {
            objNewInstance = f5913v.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        o.k kVar = new o.k();
        for (o2.h hVar : hVarArr) {
            Uri uri = hVar.f6850a;
            ByteBuffer byteBufferH0 = (ByteBuffer) kVar.getOrDefault(uri, null);
            if (byteBufferH0 == null) {
                byteBufferH0 = q4.a.h0(context, uri);
                kVar.put(uri, byteBufferH0);
            }
            if (byteBufferH0 == null) {
                return null;
            }
            if (!A(objNewInstance, byteBufferH0, hVar.f6851b, hVar.f6852c, hVar.f6853d)) {
                return null;
            }
        }
        Typeface typefaceB = B(objNewInstance);
        if (typefaceB == null) {
            return null;
        }
        return Typeface.create(typefaceB, i9);
    }
}

package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class y7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f3225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f3226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w7 f3227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f3228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f3229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f3230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f3231g;

    /* JADX WARN: Code duplicated, block: B:8:0x002b  */
    static {
        w7 w7Var;
        Field declaredField;
        Field declaredField2;
        Unsafe unsafeJ = j();
        f3225a = unsafeJ;
        f3226b = j5.f2967a;
        boolean zQ = q(Long.TYPE);
        boolean zQ2 = q(Integer.TYPE);
        Field field = null;
        if (unsafeJ == null) {
            w7Var = null;
        } else if (zQ) {
            w7Var = new w7(unsafeJ, 1);
        } else if (zQ2) {
            w7Var = new w7(unsafeJ, 0);
        } else {
            w7Var = null;
        }
        f3227c = w7Var;
        f3228d = w7Var == null ? false : w7Var.d();
        f3229e = w7Var == null ? false : w7Var.c();
        f3230f = i(byte[].class);
        i(boolean[].class);
        l(boolean[].class);
        i(int[].class);
        l(int[].class);
        i(long[].class);
        l(long[].class);
        i(float[].class);
        l(float[].class);
        i(double[].class);
        l(double[].class);
        i(Object[].class);
        l(Object[].class);
        try {
            declaredField = Buffer.class.getDeclaredField("effectiveDirectAddress");
        } catch (Throwable unused) {
            declaredField = null;
        }
        if (declaredField != null) {
            field = declaredField;
        } else {
            try {
                declaredField2 = Buffer.class.getDeclaredField("address");
            } catch (Throwable unused2) {
                declaredField2 = null;
            }
            if (declaredField2 != null && declaredField2.getType() == Long.TYPE) {
                field = declaredField2;
            }
        }
        if (field != null && w7Var != null) {
            w7Var.f3215a.objectFieldOffset(field);
        }
        f3231g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static double a(long j5, Object obj) {
        w7 w7Var = f3227c;
        switch (w7Var.f3198b) {
            case 0:
                break;
            default:
                break;
        }
        return Double.longBitsToDouble(w7Var.f(j5, obj));
    }

    public static Object b(Class cls) {
        try {
            return f3225a.allocateInstance(cls);
        } catch (InstantiationException e9) {
            throw new IllegalStateException(e9);
        }
    }

    public static void c(int i9, long j5, Object obj) {
        f3227c.a(i9, j5, obj);
    }

    public static void d(long j5, Object obj, Object obj2) {
        f3227c.f3215a.putObject(obj, j5, obj2);
    }

    public static void e(Object obj, long j5, double d9) {
        w7 w7Var = f3227c;
        switch (w7Var.f3198b) {
            case 0:
                w7Var.b(obj, j5, Double.doubleToLongBits(d9));
                break;
            default:
                w7Var.b(obj, j5, Double.doubleToLongBits(d9));
                break;
        }
    }

    public static void f(Object obj, long j5, float f9) {
        w7 w7Var = f3227c;
        switch (w7Var.f3198b) {
            case 0:
                w7Var.a(Float.floatToIntBits(f9), j5, obj);
                break;
            default:
                w7Var.a(Float.floatToIntBits(f9), j5, obj);
                break;
        }
    }

    public static void g(byte[] bArr, long j5, byte b9) {
        long j9 = f3230f + j5;
        int i9 = f3227c.f3198b;
        boolean z = f3231g;
        switch (i9) {
            case 0:
                if (!z) {
                    p(bArr, j9, b9);
                } else {
                    m(bArr, j9, b9);
                }
                break;
            default:
                if (!z) {
                    p(bArr, j9, b9);
                } else {
                    m(bArr, j9, b9);
                }
                break;
        }
    }

    public static float h(long j5, Object obj) {
        w7 w7Var = f3227c;
        switch (w7Var.f3198b) {
            case 0:
                break;
            default:
                break;
        }
        return Float.intBitsToFloat(w7Var.e(j5, obj));
    }

    public static int i(Class cls) {
        if (f3229e) {
            return f3227c.f3215a.arrayBaseOffset(cls);
        }
        return -1;
    }

    public static Unsafe j() {
        try {
            return (Unsafe) AccessController.doPrivileged(new b8());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int k(long j5, Object obj) {
        return f3227c.e(j5, obj);
    }

    public static void l(Class cls) {
        if (f3229e) {
            f3227c.f3215a.arrayIndexScale(cls);
        }
    }

    public static void m(Object obj, long j5, byte b9) {
        long j9 = (-4) & j5;
        int iE = f3227c.e(j9, obj);
        int i9 = ((~((int) j5)) & 3) << 3;
        c(((255 & b9) << i9) | (iE & (~(255 << i9))), j9, obj);
    }

    public static void n(Object obj, long j5, boolean z) {
        int i9 = f3227c.f3198b;
        boolean z8 = f3231g;
        switch (i9) {
            case 0:
                if (!z8) {
                    p(obj, j5, z ? (byte) 1 : (byte) 0);
                } else {
                    m(obj, j5, z ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!z8) {
                    p(obj, j5, z ? (byte) 1 : (byte) 0);
                } else {
                    m(obj, j5, z ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    public static long o(long j5, Object obj) {
        return f3227c.f(j5, obj);
    }

    public static void p(Object obj, long j5, byte b9) {
        long j9 = (-4) & j5;
        int i9 = (((int) j5) & 3) << 3;
        c(((255 & b9) << i9) | (f3227c.e(j9, obj) & (~(255 << i9))), j9, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean q(Class cls) {
        try {
            Class cls2 = f3226b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static Object r(long j5, Object obj) {
        return f3227c.f3215a.getObject(obj, j5);
    }

    public static boolean s(long j5, Object obj) {
        w7 w7Var = f3227c;
        int i9 = w7Var.f3198b;
        boolean z = f3231g;
        switch (i9) {
            case 0:
                if (z) {
                    if (((byte) (w7Var.e((-4) & j5, obj) >>> ((int) (((~j5) & 3) << 3)))) == 0) {
                        return false;
                    }
                } else if (((byte) (w7Var.e((-4) & j5, obj) >>> ((int) ((j5 & 3) << 3)))) == 0) {
                    return false;
                }
                return true;
            default:
                if (z) {
                    if (((byte) (w7Var.e((-4) & j5, obj) >>> ((int) (((~j5) & 3) << 3)))) == 0) {
                        return false;
                    }
                } else if (((byte) (w7Var.e((-4) & j5, obj) >>> ((int) ((j5 & 3) << 3)))) == 0) {
                    return false;
                }
                return true;
        }
    }
}

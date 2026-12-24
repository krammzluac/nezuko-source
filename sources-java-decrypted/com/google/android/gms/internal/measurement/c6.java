package com.google.android.gms.internal.measurement;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class c6 extends h5 {
    private static Map<Object, c6> zzc = new ConcurrentHashMap();
    protected t7 zzb;
    private int zzd;

    public c6() {
        this.zza = 0;
        this.zzd = -1;
        this.zzb = t7.f3153f;
    }

    public static c6 d(Class cls) {
        c6 c6Var = zzc.get(cls);
        if (c6Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                c6Var = zzc.get(cls);
            } catch (ClassNotFoundException e9) {
                throw new IllegalStateException("Class initialization cannot fail.", e9);
            }
        }
        if (c6Var == null) {
            c6Var = (c6) ((c6) y7.b(cls)).g(6);
            if (c6Var == null) {
                throw new IllegalStateException();
            }
            zzc.put(cls, c6Var);
        }
        return c6Var;
    }

    public static k6 e(k6 k6Var) {
        int size = k6Var.size();
        return k6Var.c(size == 0 ? 10 : size << 1);
    }

    public static s6 f(g6 g6Var) {
        int size = g6Var.size();
        int i9 = size == 0 ? 10 : size << 1;
        s6 s6Var = (s6) g6Var;
        if (i9 >= s6Var.f3144u) {
            return new s6(Arrays.copyOf(s6Var.f3143t, i9), s6Var.f3144u, true);
        }
        throw new IllegalArgumentException();
    }

    public static Object h(Object obj, Method method, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e9) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e9);
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static void j(Class cls, c6 c6Var) {
        c6Var.p();
        zzc.put(cls, c6Var);
    }

    public static final boolean k(c6 c6Var, boolean z) {
        byte bByteValue = ((Byte) c6Var.g(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        l7 l7Var = l7.f3014c;
        l7Var.getClass();
        boolean zJ = l7Var.a(c6Var.getClass()).j(c6Var);
        if (z) {
            c6Var.g(2);
        }
        return zJ;
    }

    @Override // com.google.android.gms.internal.measurement.h5
    public final int a(n7 n7Var) {
        if (q()) {
            if (n7Var == null) {
                l7 l7Var = l7.f3014c;
                l7Var.getClass();
                n7Var = l7Var.a(getClass());
            }
            int iF = n7Var.f(this);
            if (iF >= 0) {
                return iF;
            }
            throw new IllegalStateException(a2.a.k("serialized size must be non-negative, was ", iF));
        }
        int i9 = this.zzd;
        if ((i9 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i9 & Integer.MAX_VALUE;
        }
        if (n7Var == null) {
            l7 l7Var2 = l7.f3014c;
            l7Var2.getClass();
            n7Var = l7Var2.a(getClass());
        }
        int iF2 = n7Var.f(this);
        n(iF2);
        return iF2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        l7 l7Var = l7.f3014c;
        l7Var.getClass();
        return l7Var.a(getClass()).h(this, (c6) obj);
    }

    public abstract Object g(int i9);

    public final int hashCode() {
        if (q()) {
            l7 l7Var = l7.f3014c;
            l7Var.getClass();
            return l7Var.a(getClass()).i(this);
        }
        if (this.zza == 0) {
            l7 l7Var2 = l7.f3014c;
            l7Var2.getClass();
            this.zza = l7Var2.a(getClass()).i(this);
        }
        return this.zza;
    }

    public final void i(s5 s5Var) {
        l7 l7Var = l7.f3014c;
        l7Var.getClass();
        n7 n7VarA = l7Var.a(getClass());
        y3.z zVar = s5Var.f3138b;
        if (zVar == null) {
            zVar = new y3.z(s5Var);
        }
        n7VarA.e(this, zVar);
    }

    public final a6 l() {
        return (a6) g(5);
    }

    public final a6 m() {
        a6 a6Var = (a6) g(5);
        a6Var.a(this);
        return a6Var;
    }

    public final void n(int i9) {
        if (i9 < 0) {
            throw new IllegalStateException(a2.a.k("serialized size must be non-negative, was ", i9));
        }
        this.zzd = (i9 & Integer.MAX_VALUE) | (this.zzd & Integer.MIN_VALUE);
    }

    public final void o() {
        l7 l7Var = l7.f3014c;
        l7Var.getClass();
        l7Var.a(getClass()).g(this);
        p();
    }

    public final void p() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final boolean q() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = d7.f2798a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        d7.b(this, sb, 0);
        return sb.toString();
    }
}

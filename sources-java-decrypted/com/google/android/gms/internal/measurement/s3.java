package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s3 extends c6 {
    private static final s3 zzc;
    private static volatile h7 zzd;
    private g6 zze;
    private g6 zzf;
    private k6 zzg;
    private k6 zzh;

    static {
        s3 s3Var = new s3();
        zzc = s3Var;
        c6.j(s3.class, s3Var);
    }

    public s3() {
        s6 s6Var = s6.f3142v;
        this.zze = s6Var;
        this.zzf = s6Var;
        k7 k7Var = k7.f2986v;
        this.zzg = k7Var;
        this.zzh = k7Var;
    }

    public static void B(s3 s3Var) {
        s3Var.getClass();
        s3Var.zzh = k7.f2986v;
    }

    public static void C(s3 s3Var, List list) {
        k6 k6Var = s3Var.zzh;
        if (!((k5) k6Var).f2985s) {
            s3Var.zzh = c6.e(k6Var);
        }
        h5.b(list, s3Var.zzh);
    }

    public static r3 D() {
        return (r3) zzc.l();
    }

    public static s3 E() {
        return zzc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void s(s3 s3Var, List list) {
        g6 g6Var = s3Var.zze;
        if (!((k5) g6Var).f2985s) {
            s3Var.zze = c6.f(g6Var);
        }
        h5.b(list, s3Var.zze);
    }

    public static void t(s3 s3Var) {
        s3Var.getClass();
        s3Var.zze = s6.f3142v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void v(s3 s3Var, List list) {
        g6 g6Var = s3Var.zzf;
        if (!((k5) g6Var).f2985s) {
            s3Var.zzf = c6.f(g6Var);
        }
        h5.b(list, s3Var.zzf);
    }

    public static void w(s3 s3Var) {
        s3Var.getClass();
        s3Var.zzf = s6.f3142v;
    }

    public static void y(s3 s3Var) {
        s3Var.getClass();
        s3Var.zzg = k7.f2986v;
    }

    public static void z(s3 s3Var, ArrayList arrayList) {
        k6 k6Var = s3Var.zzg;
        if (!((k5) k6Var).f2985s) {
            s3Var.zzg = c6.e(k6Var);
        }
        h5.b(arrayList, s3Var.zzg);
    }

    public final int A() {
        return this.zze.size();
    }

    public final k6 F() {
        return this.zzg;
    }

    public final List G() {
        return this.zzf;
    }

    public final k6 H() {
        return this.zzh;
    }

    public final List I() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        switch (x2.f3205a[i9 - 1]) {
            case 1:
                return new s3();
            case 2:
                return new r3(zzc);
            case 3:
                return new m7(zzc, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zze", "zzf", "zzg", e3.class, "zzh", u3.class});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (s3.class) {
                        try {
                            b6Var = zzd;
                            if (b6Var == null) {
                                b6Var = new b6();
                                zzd = b6Var;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return b6Var;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final int r() {
        return this.zzg.size();
    }

    public final int u() {
        return this.zzf.size();
    }

    public final int x() {
        return this.zzh.size();
    }
}

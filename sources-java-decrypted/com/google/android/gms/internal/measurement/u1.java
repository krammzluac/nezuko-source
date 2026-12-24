package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class u1 extends c6 {
    private static final u1 zzc;
    private static volatile h7 zzd;
    private int zze;
    private int zzf;
    private k6 zzg;
    private k6 zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        u1 u1Var = new u1();
        zzc = u1Var;
        c6.j(u1.class, u1Var);
    }

    public u1() {
        k7 k7Var = k7.f2986v;
        this.zzg = k7Var;
        this.zzh = k7Var;
    }

    public static void t(u1 u1Var, int i9, w1 w1Var) {
        u1Var.getClass();
        k6 k6Var = u1Var.zzh;
        if (!((k5) k6Var).f2985s) {
            u1Var.zzh = c6.e(k6Var);
        }
        u1Var.zzh.set(i9, w1Var);
    }

    public static void u(u1 u1Var, int i9, d2 d2Var) {
        u1Var.getClass();
        k6 k6Var = u1Var.zzg;
        if (!((k5) k6Var).f2985s) {
            u1Var.zzg = c6.e(k6Var);
        }
        u1Var.zzg.set(i9, d2Var);
    }

    public final boolean A() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        switch (s1.f3135a[i9 - 1]) {
            case 1:
                return new u1();
            case 2:
                return new t1(zzc);
            case 3:
                return new m7(zzc, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zze", "zzf", "zzg", d2.class, "zzh", w1.class, "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (u1.class) {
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
        return this.zzf;
    }

    public final w1 s(int i9) {
        return (w1) this.zzh.get(i9);
    }

    public final int v() {
        return this.zzh.size();
    }

    public final d2 w(int i9) {
        return (d2) this.zzg.get(i9);
    }

    public final int x() {
        return this.zzg.size();
    }

    public final List y() {
        return this.zzh;
    }

    public final List z() {
        return this.zzg;
    }
}

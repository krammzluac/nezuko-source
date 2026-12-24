package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class u3 extends c6 {
    private static final u3 zzc;
    private static volatile h7 zzd;
    private int zze;
    private int zzf;
    private g6 zzg = s6.f3142v;

    static {
        u3 u3Var = new u3();
        zzc = u3Var;
        c6.j(u3.class, u3Var);
    }

    public static void t(u3 u3Var, int i9) {
        u3Var.zze |= 1;
        u3Var.zzf = i9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void u(u3 u3Var, List list) {
        g6 g6Var = u3Var.zzg;
        if (!((k5) g6Var).f2985s) {
            u3Var.zzg = c6.f(g6Var);
        }
        h5.b(list, u3Var.zzg);
    }

    public static t3 w() {
        return (t3) zzc.l();
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        switch (x2.f3205a[i9 - 1]) {
            case 1:
                return new u3();
            case 2:
                return new t3(zzc);
            case 3:
                return new m7(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (u3.class) {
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

    public final long s(int i9) {
        s6 s6Var = (s6) this.zzg;
        s6Var.g(i9);
        return s6Var.f3143t[i9];
    }

    public final int v() {
        return this.zzf;
    }

    public final List x() {
        return this.zzg;
    }

    public final boolean y() {
        return (this.zze & 1) != 0;
    }
}

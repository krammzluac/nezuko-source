package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class n3 extends c6 {
    private static final n3 zzc;
    private static volatile h7 zzd;
    private int zze;
    private k6 zzf = k7.f2986v;
    private String zzg = "";
    private String zzh = "";
    private int zzi;

    static {
        n3 n3Var = new n3();
        zzc = n3Var;
        c6.j(n3.class, n3Var);
    }

    public static void t(n3 n3Var, p3 p3Var) {
        n3Var.getClass();
        k6 k6Var = n3Var.zzf;
        if (!((k5) k6Var).f2985s) {
            n3Var.zzf = c6.e(k6Var);
        }
        n3Var.zzf.add(p3Var);
    }

    public static void u(n3 n3Var, String str) {
        n3Var.getClass();
        str.getClass();
        n3Var.zze |= 2;
        n3Var.zzh = str;
    }

    public static m3 v() {
        return (m3) zzc.l();
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        switch (x2.f3205a[i9 - 1]) {
            case 1:
                return new n3();
            case 2:
                return new m3(zzc);
            case 3:
                return new m7(zzc, "\u0001\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zze", "zzf", p3.class, "zzg", "zzh", "zzi", y3.f3220a});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (n3.class) {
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
        return this.zzf.size();
    }

    public final p3 s() {
        return (p3) this.zzf.get(0);
    }

    public final List w() {
        return this.zzf;
    }
}

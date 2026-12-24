package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class w1 extends c6 {
    private static final w1 zzc;
    private static volatile h7 zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private k6 zzh = k7.f2986v;
    private boolean zzi;
    private b2 zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;

    static {
        w1 w1Var = new w1();
        zzc = w1Var;
        c6.j(w1.class, w1Var);
    }

    public static void t(w1 w1Var, int i9, y1 y1Var) {
        w1Var.getClass();
        k6 k6Var = w1Var.zzh;
        if (!((k5) k6Var).f2985s) {
            w1Var.zzh = c6.e(k6Var);
        }
        w1Var.zzh.set(i9, y1Var);
    }

    public static void u(w1 w1Var, String str) {
        w1Var.getClass();
        w1Var.zze |= 2;
        w1Var.zzg = str;
    }

    public static v1 w() {
        return (v1) zzc.l();
    }

    public final boolean A() {
        return this.zzk;
    }

    public final boolean B() {
        return this.zzl;
    }

    public final boolean C() {
        return this.zzm;
    }

    public final boolean D() {
        return (this.zze & 8) != 0;
    }

    public final boolean E() {
        return (this.zze & 1) != 0;
    }

    public final boolean F() {
        return (this.zze & 64) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        switch (s1.f3135a[i9 - 1]) {
            case 1:
                return new w1();
            case 2:
                return new v1(zzc);
            case 3:
                return new m7(zzc, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", y1.class, "zzi", "zzj", "zzk", "zzl", "zzm"});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (w1.class) {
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
        return this.zzh.size();
    }

    public final y1 s(int i9) {
        return (y1) this.zzh.get(i9);
    }

    public final int v() {
        return this.zzf;
    }

    public final b2 x() {
        b2 b2Var = this.zzj;
        return b2Var == null ? b2.t() : b2Var;
    }

    public final String y() {
        return this.zzg;
    }

    public final k6 z() {
        return this.zzh;
    }
}

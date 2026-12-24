package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class c3 extends c6 {
    private static final c3 zzc;
    private static volatile h7 zzd;
    private int zze;
    private int zzf;
    private s3 zzg;
    private s3 zzh;
    private boolean zzi;

    static {
        c3 c3Var = new c3();
        zzc = c3Var;
        c6.j(c3.class, c3Var);
    }

    public static void s(c3 c3Var, int i9) {
        c3Var.zze |= 1;
        c3Var.zzf = i9;
    }

    public static void t(c3 c3Var, s3 s3Var) {
        c3Var.getClass();
        c3Var.zzg = s3Var;
        c3Var.zze |= 2;
    }

    public static void u(c3 c3Var, boolean z) {
        c3Var.zze |= 8;
        c3Var.zzi = z;
    }

    public static b3 v() {
        return (b3) zzc.l();
    }

    public static void w(c3 c3Var, s3 s3Var) {
        c3Var.getClass();
        s3Var.getClass();
        c3Var.zzh = s3Var;
        c3Var.zze |= 4;
    }

    public final boolean A() {
        return (this.zze & 1) != 0;
    }

    public final boolean B() {
        return (this.zze & 8) != 0;
    }

    public final boolean C() {
        return (this.zze & 4) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        switch (x2.f3205a[i9 - 1]) {
            case 1:
                return new c3();
            case 2:
                return new b3(zzc);
            case 3:
                return new m7(zzc, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (c3.class) {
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

    public final s3 x() {
        s3 s3Var = this.zzg;
        return s3Var == null ? s3.E() : s3Var;
    }

    public final s3 y() {
        s3 s3Var = this.zzh;
        return s3Var == null ? s3.E() : s3Var;
    }

    public final boolean z() {
        return this.zzi;
    }
}

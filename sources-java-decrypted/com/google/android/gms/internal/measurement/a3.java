package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class a3 extends c6 {
    private static final a3 zzc;
    private static volatile h7 zzd;
    private int zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;

    static {
        a3 a3Var = new a3();
        zzc = a3Var;
        c6.j(a3.class, a3Var);
    }

    public static void A(a3 a3Var, boolean z) {
        a3Var.zze |= 32;
        a3Var.zzk = z;
    }

    public static void C(a3 a3Var, boolean z) {
        a3Var.zze |= 64;
        a3Var.zzl = z;
    }

    public static z2 r() {
        return (z2) zzc.l();
    }

    public static void s(a3 a3Var, boolean z) {
        a3Var.zze |= 1;
        a3Var.zzf = z;
    }

    public static void t(a3 a3Var, boolean z) {
        a3Var.zze |= 2;
        a3Var.zzg = z;
    }

    public static a3 u() {
        return zzc;
    }

    public static void v(a3 a3Var, boolean z) {
        a3Var.zze |= 4;
        a3Var.zzh = z;
    }

    public static void w(a3 a3Var, boolean z) {
        a3Var.zze |= 8;
        a3Var.zzi = z;
    }

    public static void y(a3 a3Var, boolean z) {
        a3Var.zze |= 16;
        a3Var.zzj = z;
    }

    public final boolean B() {
        return this.zzf;
    }

    public final boolean D() {
        return this.zzl;
    }

    public final boolean E() {
        return this.zzg;
    }

    public final boolean F() {
        return this.zzh;
    }

    public final boolean G() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        switch (x2.f3205a[i9 - 1]) {
            case 1:
                return new a3();
            case 2:
                return new z2(zzc);
            case 3:
                return new m7(zzc, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (a3.class) {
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

    public final boolean x() {
        return this.zzk;
    }

    public final boolean z() {
        return this.zzj;
    }
}

package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class w3 extends c6 {
    private static final w3 zzc;
    private static volatile h7 zzd;
    private int zze;
    private long zzf;
    private String zzg = "";
    private String zzh = "";
    private long zzi;
    private float zzj;
    private double zzk;

    static {
        w3 w3Var = new w3();
        zzc = w3Var;
        c6.j(w3.class, w3Var);
    }

    public static void B(w3 w3Var) {
        w3Var.zze &= -33;
        w3Var.zzk = 0.0d;
    }

    public static v3 D() {
        return (v3) zzc.l();
    }

    public static void s(w3 w3Var, double d9) {
        w3Var.zze |= 32;
        w3Var.zzk = d9;
    }

    public static void t(w3 w3Var, long j5) {
        w3Var.zze |= 1;
        w3Var.zzf = j5;
    }

    public static void u(w3 w3Var, String str) {
        w3Var.getClass();
        str.getClass();
        w3Var.zze |= 2;
        w3Var.zzg = str;
    }

    public static void v(w3 w3Var) {
        w3Var.zze &= -5;
        w3Var.zzh = zzc.zzh;
    }

    public static void x(w3 w3Var) {
        w3Var.zze &= -9;
        w3Var.zzi = 0L;
    }

    public static void y(w3 w3Var, long j5) {
        w3Var.zze |= 8;
        w3Var.zzi = j5;
    }

    public static void z(w3 w3Var, String str) {
        w3Var.getClass();
        str.getClass();
        w3Var.zze |= 4;
        w3Var.zzh = str;
    }

    public final long A() {
        return this.zzi;
    }

    public final long C() {
        return this.zzf;
    }

    public final String E() {
        return this.zzg;
    }

    public final String F() {
        return this.zzh;
    }

    public final boolean G() {
        return (this.zze & 32) != 0;
    }

    public final boolean H() {
        return (this.zze & 16) != 0;
    }

    public final boolean I() {
        return (this.zze & 8) != 0;
    }

    public final boolean J() {
        return (this.zze & 1) != 0;
    }

    public final boolean K() {
        return (this.zze & 4) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        switch (x2.f3205a[i9 - 1]) {
            case 1:
                return new w3();
            case 2:
                return new v3(zzc);
            case 3:
                return new m7(zzc, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (w3.class) {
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

    public final double r() {
        return this.zzk;
    }

    public final float w() {
        return this.zzj;
    }
}

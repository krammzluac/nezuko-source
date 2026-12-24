package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class e3 extends c6 {
    private static final e3 zzc;
    private static volatile h7 zzd;
    private int zze;
    private int zzf;
    private long zzg;

    static {
        e3 e3Var = new e3();
        zzc = e3Var;
        c6.j(e3.class, e3Var);
    }

    public static void s(e3 e3Var, int i9) {
        e3Var.zze |= 1;
        e3Var.zzf = i9;
    }

    public static void t(e3 e3Var, long j5) {
        e3Var.zze |= 2;
        e3Var.zzg = j5;
    }

    public static d3 v() {
        return (d3) zzc.l();
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        switch (x2.f3205a[i9 - 1]) {
            case 1:
                return new e3();
            case 2:
                return new d3(zzc);
            case 3:
                return new m7(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (e3.class) {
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

    public final long u() {
        return this.zzg;
    }

    public final boolean w() {
        return (this.zze & 2) != 0;
    }

    public final boolean x() {
        return (this.zze & 1) != 0;
    }
}

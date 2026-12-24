package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class d2 extends c6 {
    private static final d2 zzc;
    private static volatile h7 zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private y1 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        d2 d2Var = new d2();
        zzc = d2Var;
        c6.j(d2.class, d2Var);
    }

    public static void s(d2 d2Var, String str) {
        d2Var.getClass();
        d2Var.zze |= 2;
        d2Var.zzg = str;
    }

    public static c2 u() {
        return (c2) zzc.l();
    }

    public final boolean A() {
        return (this.zze & 32) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        switch (s1.f3135a[i9 - 1]) {
            case 1:
                return new d2();
            case 2:
                return new c2(zzc);
            case 3:
                return new m7(zzc, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (d2.class) {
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

    public final y1 t() {
        y1 y1Var = this.zzh;
        return y1Var == null ? y1.s() : y1Var;
    }

    public final String v() {
        return this.zzg;
    }

    public final boolean w() {
        return this.zzi;
    }

    public final boolean x() {
        return this.zzj;
    }

    public final boolean y() {
        return this.zzk;
    }

    public final boolean z() {
        return (this.zze & 1) != 0;
    }
}

package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class y1 extends c6 {
    private static final y1 zzc;
    private static volatile h7 zzd;
    private int zze;
    private e2 zzf;
    private b2 zzg;
    private boolean zzh;
    private String zzi = "";

    static {
        y1 y1Var = new y1();
        zzc = y1Var;
        c6.j(y1.class, y1Var);
    }

    public static void r(y1 y1Var, String str) {
        y1Var.getClass();
        y1Var.zze |= 8;
        y1Var.zzi = str;
    }

    public static y1 s() {
        return zzc;
    }

    public final boolean A() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        switch (s1.f3135a[i9 - 1]) {
            case 1:
                return new y1();
            case 2:
                return new x1(zzc);
            case 3:
                return new m7(zzc, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (y1.class) {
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

    public final b2 t() {
        b2 b2Var = this.zzg;
        return b2Var == null ? b2.t() : b2Var;
    }

    public final e2 u() {
        e2 e2Var = this.zzf;
        return e2Var == null ? e2.u() : e2Var;
    }

    public final String v() {
        return this.zzi;
    }

    public final boolean w() {
        return this.zzh;
    }

    public final boolean x() {
        return (this.zze & 4) != 0;
    }

    public final boolean y() {
        return (this.zze & 2) != 0;
    }

    public final boolean z() {
        return (this.zze & 8) != 0;
    }
}

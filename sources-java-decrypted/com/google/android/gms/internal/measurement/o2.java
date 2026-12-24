package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class o2 extends c6 {
    private static final o2 zzc;
    private static volatile h7 zzd;
    private int zze;
    private String zzf = "";
    private boolean zzg;
    private boolean zzh;
    private int zzi;

    static {
        o2 o2Var = new o2();
        zzc = o2Var;
        c6.j(o2.class, o2Var);
    }

    public static void s(o2 o2Var, String str) {
        o2Var.getClass();
        str.getClass();
        o2Var.zze |= 1;
        o2Var.zzf = str;
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        switch (h2.f2917a[i9 - 1]) {
            case 1:
                return new o2();
            case 2:
                return new n2(zzc);
            case 3:
                return new m7(zzc, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (o2.class) {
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
        return this.zzi;
    }

    public final String t() {
        return this.zzf;
    }

    public final boolean u() {
        return this.zzg;
    }

    public final boolean v() {
        return this.zzh;
    }

    public final boolean w() {
        return (this.zze & 2) != 0;
    }

    public final boolean x() {
        return (this.zze & 4) != 0;
    }

    public final boolean y() {
        return (this.zze & 8) != 0;
    }
}

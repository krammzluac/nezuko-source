package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class u2 extends c6 {
    private static final u2 zzc;
    private static volatile h7 zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private int zzi;

    static {
        u2 u2Var = new u2();
        zzc = u2Var;
        c6.j(u2.class, u2Var);
    }

    public static u2 t() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        Object obj = null;
        switch (h2.f2917a[i9 - 1]) {
            case 1:
                return new u2();
            case 2:
                return new a2(10, obj);
            case 3:
                return new m7(zzc, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004င\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (u2.class) {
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

    public final String u() {
        return this.zzg;
    }

    public final String v() {
        return this.zzf;
    }
}

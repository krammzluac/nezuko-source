package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class r2 extends c6 {
    private static final r2 zzc;
    private static volatile h7 zzd;
    private int zze;
    private int zzf = 14;
    private int zzg = 11;
    private int zzh = 60;

    static {
        r2 r2Var = new r2();
        zzc = r2Var;
        c6.j(r2.class, r2Var);
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        Object obj = null;
        switch (h2.f2917a[i9 - 1]) {
            case 1:
                return new r2();
            case 2:
                return new a2(7, obj);
            case 3:
                return new m7(zzc, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (r2.class) {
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
}

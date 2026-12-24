package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class l3 extends c6 {
    private static final l3 zzc;
    private static volatile h7 zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private y2 zzh;

    static {
        l3 l3Var = new l3();
        zzc = l3Var;
        c6.j(l3.class, l3Var);
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        a2.a aVar = null;
        switch (x2.f3205a[i9 - 1]) {
            case 1:
                return new l3();
            case 2:
                return new a2(12, aVar);
            case 3:
                return new m7(zzc, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (l3.class) {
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

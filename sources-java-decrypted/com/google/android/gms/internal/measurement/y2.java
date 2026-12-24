package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class y2 extends c6 {
    private static final y2 zzc;
    private static volatile h7 zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzk = "";
    private String zzl = "";

    static {
        y2 y2Var = new y2();
        zzc = y2Var;
        c6.j(y2.class, y2Var);
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        a2.a aVar = null;
        switch (x2.f3205a[i9 - 1]) {
            case 1:
                return new y2();
            case 2:
                return new a2(11, aVar);
            case 3:
                return new m7(zzc, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (y2.class) {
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

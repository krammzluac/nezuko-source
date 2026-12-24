package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class i3 extends c6 {
    private static final i3 zzc;
    private static volatile h7 zzd;
    private int zze;
    private String zzf = "";
    private long zzg;

    static {
        i3 i3Var = new i3();
        zzc = i3Var;
        c6.j(i3.class, i3Var);
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        switch (x2.f3205a[i9 - 1]) {
            case 1:
                return new i3();
            case 2:
                return new h3(zzc);
            case 3:
                return new m7(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (i3.class) {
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

package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class q3 extends c6 {
    private static final q3 zzc;
    private static volatile h7 zzd;
    private int zze;
    private int zzf = 1;
    private k6 zzg = k7.f2986v;

    static {
        q3 q3Var = new q3();
        zzc = q3Var;
        c6.j(q3.class, q3Var);
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        switch (x2.f3205a[i9 - 1]) {
            case 1:
                return new q3();
            case 2:
                return new h3(zzc);
            case 3:
                return new m7(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"zze", "zzf", z3.f3237a, "zzg", i3.class});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (q3.class) {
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

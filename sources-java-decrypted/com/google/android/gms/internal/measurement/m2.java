package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class m2 extends c6 {
    private static final m2 zzc;
    private static volatile h7 zzd;
    private int zze;
    private String zzf = "";
    private k6 zzg = k7.f2986v;
    private boolean zzh;

    static {
        m2 m2Var = new m2();
        zzc = m2Var;
        c6.j(m2.class, m2Var);
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        Object obj = null;
        switch (h2.f2917a[i9 - 1]) {
            case 1:
                return new m2();
            case 2:
                return new a2(6, obj);
            case 3:
                return new m7(zzc, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zze", "zzf", "zzg", s2.class, "zzh"});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (m2.class) {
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

    public final String s() {
        return this.zzf;
    }
}

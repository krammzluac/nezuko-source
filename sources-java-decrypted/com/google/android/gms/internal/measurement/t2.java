package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class t2 extends c6 {
    private static final t2 zzc;
    private static volatile h7 zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";

    static {
        t2 t2Var = new t2();
        zzc = t2Var;
        c6.j(t2.class, t2Var);
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        Object obj = null;
        switch (h2.f2917a[i9 - 1]) {
            case 1:
                return new t2();
            case 2:
                return new a2(9, obj);
            case 3:
                return new m7(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (t2.class) {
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

    public final String t() {
        return this.zzg;
    }
}

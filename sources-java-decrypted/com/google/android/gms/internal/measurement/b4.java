package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class b4 extends c6 {
    private static final b4 zzc;
    private static volatile h7 zzd;
    private int zze;
    private String zzf = "";
    private k6 zzg = k7.f2986v;

    static {
        b4 b4Var = new b4();
        zzc = b4Var;
        c6.j(b4.class, b4Var);
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        z1 z1Var = null;
        switch (e4.f2808a[i9 - 1]) {
            case 1:
                return new b4();
            case 2:
                return new a2(14, z1Var);
            case 3:
                return new m7(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zze", "zzf", "zzg", d4.class});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (b4.class) {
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

    public final k6 t() {
        return this.zzg;
    }
}

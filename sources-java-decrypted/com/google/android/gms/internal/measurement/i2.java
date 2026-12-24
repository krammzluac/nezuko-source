package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class i2 extends c6 {
    private static final i2 zzc;
    private static volatile h7 zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        i2 i2Var = new i2();
        zzc = i2Var;
        c6.j(i2.class, i2Var);
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        int i10 = 3;
        Object obj = null;
        switch (h2.f2917a[i9 - 1]) {
            case 1:
                return new i2();
            case 2:
                return new a2(i10, obj);
            case 3:
                return new m7(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zze", "zzf", w2.f3194a, "zzg", v2.f3172a});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (i2.class) {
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

    public final int s() {
        int i9;
        int i10 = this.zzg;
        if (i10 != 0) {
            i9 = 2;
            if (i10 != 1) {
                i9 = i10 != 2 ? 0 : 3;
            }
        } else {
            i9 = 1;
        }
        if (i9 == 0) {
            return 1;
        }
        return i9;
    }

    public final int t() {
        int iG = a2.a.g(this.zzf);
        if (iG == 0) {
            return 1;
        }
        return iG;
    }
}

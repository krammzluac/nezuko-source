package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class j2 extends c6 {
    private static final j2 zzc;
    private static volatile h7 zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        j2 j2Var = new j2();
        zzc = j2Var;
        c6.j(j2.class, j2Var);
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        int i10 = 4;
        Object obj = null;
        switch (h2.f2917a[i9 - 1]) {
            case 1:
                return new j2();
            case 2:
                return new a2(i10, obj);
            case 3:
                w2 w2Var = w2.f3194a;
                return new m7(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zze", "zzf", w2Var, "zzg", w2Var});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (j2.class) {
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
        int iG = a2.a.g(this.zzg);
        if (iG == 0) {
            return 1;
        }
        return iG;
    }

    public final int t() {
        int iG = a2.a.g(this.zzf);
        if (iG == 0) {
            return 1;
        }
        return iG;
    }
}

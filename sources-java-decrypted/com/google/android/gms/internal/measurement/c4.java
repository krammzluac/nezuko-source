package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class c4 extends c6 {
    private static final c4 zzc;
    private static volatile h7 zzd;
    private int zze;
    private k6 zzf = k7.f2986v;
    private a4 zzg;

    static {
        c4 c4Var = new c4();
        zzc = c4Var;
        c6.j(c4.class, c4Var);
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        z1 z1Var = null;
        switch (e4.f2808a[i9 - 1]) {
            case 1:
                return new c4();
            case 2:
                return new a2(15, z1Var);
            case 3:
                return new m7(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zze", "zzf", d4.class, "zzg"});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (c4.class) {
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

    public final a4 r() {
        a4 a4Var = this.zzg;
        return a4Var == null ? a4.t() : a4Var;
    }

    public final k6 t() {
        return this.zzf;
    }
}

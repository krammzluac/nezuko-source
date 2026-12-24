package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class b2 extends c6 {
    private static final b2 zzc;
    private static volatile h7 zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    static {
        b2 b2Var = new b2();
        zzc = b2Var;
        c6.j(b2.class, b2Var);
    }

    public static b2 t() {
        return zzc;
    }

    public final boolean A() {
        return (this.zze & 2) != 0;
    }

    public final boolean B() {
        return (this.zze & 16) != 0;
    }

    public final boolean C() {
        return (this.zze & 8) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        int i10 = 0;
        switch (s1.f3135a[i9 - 1]) {
            case 1:
                return new b2();
            case 2:
                return new a2(i10, i10);
            case 3:
                return new m7(zzc, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zze", "zzf", f2.f2872a, "zzg", "zzh", "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (b2.class) {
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

    public final int r() {
        int iF = a2.a.f(this.zzf);
        if (iF == 0) {
            return 1;
        }
        return iF;
    }

    public final String u() {
        return this.zzh;
    }

    public final String v() {
        return this.zzj;
    }

    public final String w() {
        return this.zzi;
    }

    public final boolean x() {
        return this.zzg;
    }

    public final boolean y() {
        return (this.zze & 1) != 0;
    }

    public final boolean z() {
        return (this.zze & 4) != 0;
    }
}

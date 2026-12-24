package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d4 extends c6 {
    private static final d4 zzc;
    private static volatile h7 zzd;
    private int zze;
    private int zzf;
    private k6 zzg = k7.f2986v;
    private String zzh = "";
    private String zzi = "";
    private boolean zzj;
    private double zzk;

    static {
        d4 d4Var = new d4();
        zzc = d4Var;
        c6.j(d4.class, d4Var);
    }

    public final boolean A() {
        return (this.zze & 4) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        z1 z1Var = null;
        switch (e4.f2808a[i9 - 1]) {
            case 1:
                return new d4();
            case 2:
                return new a2(16, z1Var);
            case 3:
                return new m7(zzc, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zze", "zzf", f4.f2873a, "zzg", d4.class, "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (d4.class) {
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

    public final double r() {
        return this.zzk;
    }

    public final int s() {
        int iH = a2.a.h(this.zzf);
        if (iH == 0) {
            return 1;
        }
        return iH;
    }

    public final String u() {
        return this.zzh;
    }

    public final String v() {
        return this.zzi;
    }

    public final List w() {
        return this.zzg;
    }

    public final boolean x() {
        return this.zzj;
    }

    public final boolean y() {
        return (this.zze & 8) != 0;
    }

    public final boolean z() {
        return (this.zze & 16) != 0;
    }
}

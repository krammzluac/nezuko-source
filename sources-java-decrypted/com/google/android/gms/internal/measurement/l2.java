package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class l2 extends c6 {
    private static final l2 zzc;
    private static volatile h7 zzd;
    private int zze;
    private k6 zzf;
    private k6 zzg;
    private k6 zzh;
    private boolean zzi;
    private k6 zzj;

    static {
        l2 l2Var = new l2();
        zzc = l2Var;
        c6.j(l2.class, l2Var);
    }

    public l2() {
        k7 k7Var = k7.f2986v;
        this.zzf = k7Var;
        this.zzg = k7Var;
        this.zzh = k7Var;
        this.zzj = k7Var;
    }

    public static l2 s() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        int i10 = 2;
        Object obj = null;
        switch (h2.f2917a[i9 - 1]) {
            case 1:
                return new l2();
            case 2:
                return new a2(i10, obj);
            case 3:
                return new m7(zzc, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zze", "zzf", i2.class, "zzg", j2.class, "zzh", k2.class, "zzi", "zzj", i2.class});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (l2.class) {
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

    public final k6 t() {
        return this.zzh;
    }

    public final List u() {
        return this.zzf;
    }

    public final List v() {
        return this.zzg;
    }

    public final List w() {
        return this.zzj;
    }

    public final boolean x() {
        return this.zzi;
    }

    public final boolean y() {
        return (this.zze & 1) != 0;
    }
}

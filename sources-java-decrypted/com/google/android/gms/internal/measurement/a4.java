package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a4 extends c6 {
    private static final a4 zzc;
    private static volatile h7 zzd;
    private k6 zze = k7.f2986v;

    static {
        a4 a4Var = new a4();
        zzc = a4Var;
        c6.j(a4.class, a4Var);
    }

    public static a4 t() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        z1 z1Var = null;
        switch (e4.f2808a[i9 - 1]) {
            case 1:
                return new a4();
            case 2:
                return new a2(13, z1Var);
            case 3:
                return new m7(zzc, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", b4.class});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (a4.class) {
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
        return this.zze.size();
    }

    public final List u() {
        return this.zze;
    }
}

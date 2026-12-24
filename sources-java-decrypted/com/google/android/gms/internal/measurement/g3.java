package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class g3 extends c6 {
    private static final g3 zzc;
    private static volatile h7 zzd;
    private int zze;
    private k6 zzf = k7.f2986v;
    private String zzg = "";
    private long zzh;
    private long zzi;
    private int zzj;

    static {
        g3 g3Var = new g3();
        zzc = g3Var;
        c6.j(g3.class, g3Var);
    }

    public static void B(long j5, g3 g3Var) {
        g3Var.zze |= 4;
        g3Var.zzi = j5;
    }

    public static f3 E() {
        return (f3) zzc.l();
    }

    public static void t(int i9, g3 g3Var) {
        g3Var.K();
        g3Var.zzf.remove(i9);
    }

    public static void u(long j5, g3 g3Var) {
        g3Var.zze |= 2;
        g3Var.zzh = j5;
    }

    public static void v(g3 g3Var) {
        g3Var.getClass();
        g3Var.zzf = k7.f2986v;
    }

    public static void w(g3 g3Var, int i9, k3 k3Var) {
        g3Var.getClass();
        g3Var.K();
        g3Var.zzf.set(i9, k3Var);
    }

    public static void x(g3 g3Var, k3 k3Var) {
        g3Var.getClass();
        k3Var.getClass();
        g3Var.K();
        g3Var.zzf.add(k3Var);
    }

    public static void y(g3 g3Var, Iterable iterable) {
        g3Var.K();
        h5.b(iterable, g3Var.zzf);
    }

    public static void z(g3 g3Var, String str) {
        g3Var.getClass();
        str.getClass();
        g3Var.zze |= 1;
        g3Var.zzg = str;
    }

    public final int A() {
        return this.zzf.size();
    }

    public final long C() {
        return this.zzi;
    }

    public final long D() {
        return this.zzh;
    }

    public final String F() {
        return this.zzg;
    }

    public final k6 G() {
        return this.zzf;
    }

    public final boolean H() {
        return (this.zze & 8) != 0;
    }

    public final boolean I() {
        return (this.zze & 4) != 0;
    }

    public final boolean J() {
        return (this.zze & 2) != 0;
    }

    public final void K() {
        k6 k6Var = this.zzf;
        if (((k5) k6Var).f2985s) {
            return;
        }
        this.zzf = c6.e(k6Var);
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        switch (x2.f3205a[i9 - 1]) {
            case 1:
                return new g3();
            case 2:
                return new f3(zzc);
            case 3:
                return new m7(zzc, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zze", "zzf", k3.class, "zzg", "zzh", "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (g3.class) {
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
        return this.zzj;
    }

    public final k3 s(int i9) {
        return (k3) this.zzf.get(i9);
    }
}

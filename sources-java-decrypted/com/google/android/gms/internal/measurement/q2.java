package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class q2 extends c6 {
    private static final q2 zzc;
    private static volatile h7 zzd;
    private int zze;
    private long zzf;
    private String zzg = "";
    private int zzh;
    private k6 zzi;
    private k6 zzj;
    private k6 zzk;
    private String zzl;
    private boolean zzm;
    private k6 zzn;
    private k6 zzo;
    private String zzp;
    private String zzq;
    private l2 zzr;
    private r2 zzs;
    private u2 zzt;
    private s2 zzu;

    static {
        q2 q2Var = new q2();
        zzc = q2Var;
        c6.j(q2.class, q2Var);
    }

    public q2() {
        k7 k7Var = k7.f2986v;
        this.zzi = k7Var;
        this.zzj = k7Var;
        this.zzk = k7Var;
        this.zzl = "";
        this.zzn = k7Var;
        this.zzo = k7Var;
        this.zzp = "";
        this.zzq = "";
    }

    public static void t(q2 q2Var) {
        q2Var.getClass();
        q2Var.zzk = k7.f2986v;
    }

    public static void u(q2 q2Var, int i9, o2 o2Var) {
        q2Var.getClass();
        k6 k6Var = q2Var.zzj;
        if (!((k5) k6Var).f2985s) {
            q2Var.zzj = c6.e(k6Var);
        }
        q2Var.zzj.set(i9, o2Var);
    }

    public static p2 y() {
        return (p2) zzc.l();
    }

    public static q2 z() {
        return zzc;
    }

    public final u2 A() {
        u2 u2Var = this.zzt;
        return u2Var == null ? u2.t() : u2Var;
    }

    public final String B() {
        return this.zzg;
    }

    public final String C() {
        return this.zzp;
    }

    public final List D() {
        return this.zzk;
    }

    public final k6 E() {
        return this.zzo;
    }

    public final k6 F() {
        return this.zzn;
    }

    public final k6 G() {
        return this.zzi;
    }

    public final boolean H() {
        return this.zzm;
    }

    public final boolean I() {
        return (this.zze & 128) != 0;
    }

    public final boolean J() {
        return (this.zze & 2) != 0;
    }

    public final boolean K() {
        return (this.zze & 512) != 0;
    }

    public final boolean L() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        switch (h2.f2917a[i9 - 1]) {
            case 1:
                return new q2();
            case 2:
                return new p2(zzc);
            case 3:
                return new m7(zzc, "\u0001\u0010\u0000\u0001\u0001\u0012\u0010\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", t2.class, "zzj", o2.class, "zzk", u1.class, "zzl", "zzm", "zzn", c4.class, "zzo", m2.class, "zzp", "zzq", "zzr", "zzs", "zzt", "zzu"});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (q2.class) {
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
        return this.zzn.size();
    }

    public final o2 s(int i9) {
        return (o2) this.zzj.get(i9);
    }

    public final int v() {
        return this.zzj.size();
    }

    public final long w() {
        return this.zzf;
    }

    public final l2 x() {
        l2 l2Var = this.zzr;
        return l2Var == null ? l2.s() : l2Var;
    }
}

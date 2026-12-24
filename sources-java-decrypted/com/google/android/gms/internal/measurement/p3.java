package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class p3 extends c6 {
    private static final p3 zzc;
    private static volatile h7 zzd;
    private String zzaa;
    private long zzab;
    private int zzac;
    private String zzad;
    private String zzae;
    private boolean zzaf;
    private k6 zzag;
    private String zzah;
    private int zzai;
    private int zzaj;
    private int zzak;
    private String zzal;
    private long zzam;
    private long zzan;
    private String zzao;
    private String zzap;
    private int zzaq;
    private String zzar;
    private q3 zzas;
    private i6 zzat;
    private long zzau;
    private long zzav;
    private String zzaw;
    private String zzax;
    private int zzay;
    private boolean zzaz;
    private String zzba;
    private boolean zzbb;
    private l3 zzbc;
    private String zzbd;
    private k6 zzbe;
    private String zzbf;
    private long zzbg;
    private boolean zzbh;
    private String zzbi;
    private boolean zzbj;
    private String zzbk;
    private int zzbl;
    private String zzbm;
    private a3 zzbn;
    private int zzbo;
    private int zze;
    private int zzf;
    private int zzg;
    private k6 zzh;
    private k6 zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private String zzo;
    private String zzp;
    private String zzq;
    private String zzr;
    private int zzs;
    private String zzt;
    private String zzu;
    private String zzv;
    private long zzw;
    private long zzx;
    private String zzy;
    private boolean zzz;

    static {
        p3 p3Var = new p3();
        zzc = p3Var;
        c6.j(p3.class, p3Var);
    }

    public p3() {
        k7 k7Var = k7.f2986v;
        this.zzh = k7Var;
        this.zzi = k7Var;
        this.zzo = "";
        this.zzp = "";
        this.zzq = "";
        this.zzr = "";
        this.zzt = "";
        this.zzu = "";
        this.zzv = "";
        this.zzy = "";
        this.zzaa = "";
        this.zzad = "";
        this.zzae = "";
        this.zzag = k7Var;
        this.zzah = "";
        this.zzal = "";
        this.zzao = "";
        this.zzap = "";
        this.zzar = "";
        this.zzat = d6.f2795v;
        this.zzaw = "";
        this.zzax = "";
        this.zzba = "";
        this.zzbd = "";
        this.zzbe = k7Var;
        this.zzbf = "";
        this.zzbi = "";
        this.zzbk = "";
        this.zzbm = "";
    }

    public static void A(p3 p3Var, w3 w3Var) {
        p3Var.getClass();
        p3Var.M0();
        p3Var.zzi.add(w3Var);
    }

    public static void A1(p3 p3Var) {
        p3Var.zze &= -262145;
        p3Var.zzaa = zzc.zzaa;
    }

    public static void B(p3 p3Var, ArrayList arrayList) {
        List list = p3Var.zzat;
        if (!((k5) list).f2985s) {
            int size = list.size();
            int i9 = size == 0 ? 10 : size << 1;
            d6 d6Var = (d6) list;
            if (i9 < d6Var.f2797u) {
                throw new IllegalArgumentException();
            }
            p3Var.zzat = new d6(Arrays.copyOf(d6Var.f2796t, i9), d6Var.f2797u, true);
        }
        h5.b(arrayList, p3Var.zzat);
    }

    public static void C(p3 p3Var, boolean z) {
        p3Var.zzf |= 65536;
        p3Var.zzbh = z;
    }

    public static void C1(p3 p3Var) {
        p3Var.zze &= -2097153;
        p3Var.zzad = zzc.zzad;
    }

    public static void D(p3 p3Var) {
        p3Var.zze &= -268435457;
        p3Var.zzal = zzc.zzal;
    }

    public static void D1(p3 p3Var, long j5) {
        p3Var.zze |= 524288;
        p3Var.zzab = j5;
    }

    public static void E1(p3 p3Var, String str) {
        p3Var.getClass();
        str.getClass();
        p3Var.zze |= 2048;
        p3Var.zzt = str;
    }

    public static void F0(p3 p3Var) {
        p3Var.zzf &= -8193;
        p3Var.zzbd = zzc.zzbd;
    }

    public static void G0(p3 p3Var, int i9) {
        p3Var.zzf |= 1048576;
        p3Var.zzbl = i9;
    }

    public static void G1(p3 p3Var) {
        p3Var.getClass();
        p3Var.zzag = k7.f2986v;
    }

    public static void H0(p3 p3Var, long j5) {
        p3Var.zzf |= 32;
        p3Var.zzav = j5;
    }

    public static void H1(p3 p3Var, String str) {
        p3Var.getClass();
        str.getClass();
        p3Var.zze |= 4096;
        p3Var.zzu = str;
    }

    public static void I0(p3 p3Var, String str) {
        p3Var.getClass();
        str.getClass();
        p3Var.zzf |= 128;
        p3Var.zzax = str;
    }

    public static void J0(p3 p3Var, ArrayList arrayList) {
        p3Var.L0();
        h5.b(arrayList, p3Var.zzh);
    }

    public static void J1(p3 p3Var, String str) {
        p3Var.getClass();
        str.getClass();
        p3Var.zze |= 8192;
        p3Var.zzv = str;
    }

    public static void K0(p3 p3Var, boolean z) {
        p3Var.zze |= 131072;
        p3Var.zzz = z;
    }

    public static void L1(p3 p3Var, String str) {
        p3Var.getClass();
        str.getClass();
        p3Var.zze |= 65536;
        p3Var.zzy = str;
    }

    public static void N1(p3 p3Var, String str) {
        p3Var.getClass();
        p3Var.zze |= 262144;
        p3Var.zzaa = str;
    }

    public static void O0(p3 p3Var) {
        p3Var.getClass();
        p3Var.zzh = k7.f2986v;
    }

    public static void P0(p3 p3Var, int i9) {
        p3Var.zzf |= 8388608;
        p3Var.zzbo = i9;
    }

    public static void P1(p3 p3Var, String str) {
        p3Var.getClass();
        p3Var.zze |= 2097152;
        p3Var.zzad = str;
    }

    public static void Q0(p3 p3Var, long j5) {
        p3Var.zzf |= 32768;
        p3Var.zzbg = j5;
    }

    public static void R0(p3 p3Var, String str) {
        p3Var.getClass();
        str.getClass();
        p3Var.zzf |= 8192;
        p3Var.zzbd = str;
    }

    public static void R1(p3 p3Var, String str) {
        p3Var.getClass();
        str.getClass();
        p3Var.zze |= 4194304;
        p3Var.zzae = str;
    }

    public static void S0(p3 p3Var) {
        p3Var.zze |= 8388608;
        p3Var.zzaf = false;
    }

    public static void T1(p3 p3Var, String str) {
        p3Var.getClass();
        p3Var.zze |= 16777216;
        p3Var.zzah = str;
    }

    public static void U0(p3 p3Var) {
        p3Var.zze &= -17;
        p3Var.zzm = 0L;
    }

    public static void V0(p3 p3Var, int i9) {
        p3Var.L0();
        p3Var.zzh.remove(i9);
    }

    public static o3 V1() {
        return (o3) zzc.l();
    }

    public static void W0(p3 p3Var, long j5) {
        p3Var.zze |= 2;
        p3Var.zzj = j5;
    }

    public static void X0(p3 p3Var, String str) {
        p3Var.getClass();
        str.getClass();
        p3Var.zzf |= 16384;
        p3Var.zzbf = str;
    }

    public static void Y0(p3 p3Var, ArrayList arrayList) {
        k6 k6Var = p3Var.zzag;
        if (!((k5) k6Var).f2985s) {
            p3Var.zzag = c6.e(k6Var);
        }
        h5.b(arrayList, p3Var.zzag);
    }

    public static void a1(p3 p3Var) {
        p3Var.zze &= -33;
        p3Var.zzn = 0L;
    }

    public static void b1(p3 p3Var, int i9) {
        p3Var.M0();
        p3Var.zzi.remove(i9);
    }

    public static void c1(p3 p3Var, long j5) {
        p3Var.zze |= 4;
        p3Var.zzk = j5;
    }

    public static void d1(p3 p3Var, String str) {
        p3Var.getClass();
        str.getClass();
        p3Var.zzf |= 131072;
        p3Var.zzbi = str;
    }

    public static void f0(p3 p3Var) {
        p3Var.zze &= Integer.MAX_VALUE;
        p3Var.zzao = zzc.zzao;
    }

    public static void f1(p3 p3Var) {
        p3Var.zze &= -129;
        p3Var.zzp = zzc.zzp;
    }

    public static void g0(p3 p3Var, long j5) {
        p3Var.zzf |= 16;
        p3Var.zzau = j5;
    }

    public static void g1(p3 p3Var, int i9) {
        p3Var.zze |= 1024;
        p3Var.zzs = i9;
    }

    public static void h0(p3 p3Var, String str) {
        p3Var.getClass();
        str.getClass();
        p3Var.zzf |= 4;
        p3Var.zzar = str;
    }

    public static void h1(p3 p3Var, long j5) {
        p3Var.zze |= 8;
        p3Var.zzl = j5;
    }

    public static void i0(p3 p3Var, Set set) {
        k6 k6Var = p3Var.zzbe;
        if (!((k5) k6Var).f2985s) {
            p3Var.zzbe = c6.e(k6Var);
        }
        h5.b(set, p3Var.zzbe);
    }

    public static void i1(p3 p3Var, String str) {
        p3Var.getClass();
        str.getClass();
        p3Var.zzf |= 524288;
        p3Var.zzbk = str;
    }

    public static void j0(p3 p3Var, boolean z) {
        p3Var.zzf |= 262144;
        p3Var.zzbj = z;
    }

    public static void k0(p3 p3Var) {
        p3Var.zze |= 1;
        p3Var.zzg = 1;
    }

    public static void k1(p3 p3Var) {
        p3Var.getClass();
        p3Var.zze |= 64;
        p3Var.zzo = "android";
    }

    public static void l1(p3 p3Var, int i9) {
        p3Var.zze |= 1048576;
        p3Var.zzac = i9;
    }

    public static void m1(p3 p3Var, long j5) {
        p3Var.zze |= 16;
        p3Var.zzm = j5;
    }

    public static void n1(p3 p3Var) {
        p3Var.zze &= -257;
        p3Var.zzq = zzc.zzq;
    }

    public static void p1(p3 p3Var) {
        p3Var.zze &= -65537;
        p3Var.zzy = zzc.zzy;
    }

    public static void q1(p3 p3Var, int i9) {
        p3Var.zze |= 33554432;
        p3Var.zzai = i9;
    }

    public static void r1(p3 p3Var, long j5) {
        p3Var.zze |= 32;
        p3Var.zzn = j5;
    }

    public static void s1(p3 p3Var, String str) {
        p3Var.getClass();
        str.getClass();
        p3Var.zze |= 128;
        p3Var.zzp = str;
    }

    public static void u(p3 p3Var, int i9) {
        p3Var.zzf |= 2;
        p3Var.zzaq = i9;
    }

    public static void u1(p3 p3Var) {
        p3Var.zze &= -131073;
        p3Var.zzz = false;
    }

    public static void v(p3 p3Var, int i9, g3 g3Var) {
        p3Var.getClass();
        p3Var.L0();
        p3Var.zzh.set(i9, g3Var);
    }

    public static void v1(p3 p3Var, long j5) {
        p3Var.zze |= 16384;
        p3Var.zzw = j5;
    }

    public static void w(p3 p3Var, int i9, w3 w3Var) {
        p3Var.getClass();
        p3Var.M0();
        p3Var.zzi.set(i9, w3Var);
    }

    public static void w1(p3 p3Var, String str) {
        p3Var.getClass();
        str.getClass();
        p3Var.zze |= 256;
        p3Var.zzq = str;
    }

    public static void x(p3 p3Var, long j5) {
        p3Var.zze |= 536870912;
        p3Var.zzam = j5;
    }

    public static void y(p3 p3Var, a3 a3Var) {
        p3Var.getClass();
        p3Var.zzbn = a3Var;
        p3Var.zzf |= 4194304;
    }

    public static void y1(p3 p3Var) {
        p3Var.zze |= 32768;
        p3Var.zzx = 87000L;
    }

    public static void z(p3 p3Var, g3 g3Var) {
        p3Var.getClass();
        p3Var.L0();
        p3Var.zzh.add(g3Var);
    }

    public static void z1(p3 p3Var, String str) {
        p3Var.getClass();
        str.getClass();
        p3Var.zze |= 512;
        p3Var.zzr = str;
    }

    public final boolean A0() {
        return (this.zzf & 32768) != 0;
    }

    public final boolean B0() {
        return (this.zze & 1024) != 0;
    }

    public final long B1() {
        return this.zzl;
    }

    public final boolean C0() {
        return (this.zze & 2) != 0;
    }

    public final boolean D0() {
        return (this.zze & 32768) != 0;
    }

    public final String E() {
        return this.zzv;
    }

    public final int E0() {
        return this.zzac;
    }

    public final String F() {
        return this.zzbi;
    }

    public final long F1() {
        return this.zzw;
    }

    public final String G() {
        return this.zzax;
    }

    public final String H() {
        return this.zzbk;
    }

    public final String I() {
        return this.zzq;
    }

    public final long I1() {
        return this.zzn;
    }

    public final String J() {
        return this.zzao;
    }

    public final String K() {
        return this.zzah;
    }

    public final long K1() {
        return this.zzm;
    }

    public final String L() {
        return this.zzae;
    }

    public final void L0() {
        k6 k6Var = this.zzh;
        if (((k5) k6Var).f2985s) {
            return;
        }
        this.zzh = c6.e(k6Var);
    }

    public final String M() {
        return this.zzad;
    }

    public final void M0() {
        k6 k6Var = this.zzi;
        if (((k5) k6Var).f2985s) {
            return;
        }
        this.zzi = c6.e(k6Var);
    }

    public final long M1() {
        return this.zzk;
    }

    public final String N() {
        return this.zzo;
    }

    public final int N0() {
        return this.zzh.size();
    }

    public final String O() {
        return this.zzy;
    }

    public final long O1() {
        return this.zzbg;
    }

    public final String P() {
        return this.zzbd;
    }

    public final String Q() {
        return this.zzr;
    }

    public final long Q1() {
        return this.zzj;
    }

    public final k6 R() {
        return this.zzag;
    }

    public final k6 S() {
        return this.zzh;
    }

    public final long S1() {
        return this.zzx;
    }

    public final k6 T() {
        return this.zzi;
    }

    public final int T0() {
        return this.zzg;
    }

    public final boolean U() {
        return this.zzbh;
    }

    public final a3 U1() {
        a3 a3Var = this.zzbn;
        return a3Var == null ? a3.u() : a3Var;
    }

    public final boolean V() {
        return this.zzbj;
    }

    public final boolean W() {
        return this.zzz;
    }

    public final String W1() {
        return this.zzar;
    }

    public final boolean X() {
        return this.zzaf;
    }

    public final String X1() {
        return this.zzu;
    }

    public final boolean Y() {
        return (this.zze & 33554432) != 0;
    }

    public final String Y1() {
        return this.zzaa;
    }

    public final boolean Z() {
        return (this.zzf & 4194304) != 0;
    }

    public final int Z0() {
        return this.zzaq;
    }

    public final String Z1() {
        return this.zzt;
    }

    public final boolean a0() {
        return (this.zze & 1048576) != 0;
    }

    public final boolean b0() {
        return (this.zze & 536870912) != 0;
    }

    public final boolean c0() {
        return (this.zzf & 131072) != 0;
    }

    public final int d0() {
        return this.zzai;
    }

    public final w3 e0(int i9) {
        return (w3) this.zzi.get(i9);
    }

    public final int e1() {
        return this.zzs;
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final Object g(int i9) {
        switch (x2.f3205a[i9 - 1]) {
            case 1:
                return new p3();
            case 2:
                return new o3(zzc);
            case 3:
                return new m7(zzc, "\u0001=\u0000\u0002\u0001M=\u0000\u0005\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5᠌(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.Cဂ/Dဇ0Gဈ1Hဇ2Iဈ3Jင4Kဈ5Lဉ6Mင7", new Object[]{"zze", "zzf", "zzg", "zzh", g3.class, "zzi", w3.class, "zzj", "zzk", "zzl", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzm", "zzaf", "zzag", c3.class, "zzah", "zzai", "zzaj", "zzak", "zzal", "zzam", "zzan", "zzao", "zzap", "zzaq", "zzar", "zzas", "zzat", "zzau", "zzav", "zzaw", "zzax", "zzay", x3.f3206a, "zzaz", "zzba", "zzbb", "zzbc", "zzbd", "zzbe", "zzbf", "zzbg", "zzbh", "zzbi", "zzbj", "zzbk", "zzbl", "zzbm", "zzbn", "zzbo"});
            case 4:
                return zzc;
            case 5:
                h7 b6Var = zzd;
                if (b6Var == null) {
                    synchronized (p3.class) {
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

    public final int j1() {
        return this.zzi.size();
    }

    public final boolean l0() {
        return (this.zzf & 128) != 0;
    }

    public final boolean m0() {
        return (this.zzf & 524288) != 0;
    }

    public final boolean n0() {
        return (this.zze & 524288) != 0;
    }

    public final boolean o0() {
        return (this.zzf & 16) != 0;
    }

    public final long o1() {
        return this.zzam;
    }

    public final boolean p0() {
        return (this.zze & 8) != 0;
    }

    public final boolean q0() {
        return (this.zze & 16384) != 0;
    }

    public final String r() {
        return this.zzp;
    }

    public final boolean r0() {
        return (this.zzf & 262144) != 0;
    }

    public final int s() {
        return this.zzbl;
    }

    public final boolean s0() {
        return (this.zze & 131072) != 0;
    }

    public final g3 t(int i9) {
        return (g3) this.zzh.get(i9);
    }

    public final boolean t0() {
        return (this.zze & 32) != 0;
    }

    public final long t1() {
        return this.zzab;
    }

    public final boolean u0() {
        return (this.zze & 16) != 0;
    }

    public final boolean v0() {
        return (this.zze & 1) != 0;
    }

    public final boolean w0() {
        return (this.zzf & 2) != 0;
    }

    public final boolean x0() {
        return (this.zze & 8388608) != 0;
    }

    public final long x1() {
        return this.zzau;
    }

    public final boolean y0() {
        return (this.zzf & 8192) != 0;
    }

    public final boolean z0() {
        return (this.zze & 4) != 0;
    }
}

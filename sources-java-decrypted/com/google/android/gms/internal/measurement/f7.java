package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class f7 implements n7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c7 f2881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s7 f2882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u5 f2883c;

    public f7(s7 s7Var, u5 u5Var, c7 c7Var) {
        this.f2882b = s7Var;
        u5Var.getClass();
        this.f2883c = u5Var;
        this.f2881a = c7Var;
    }

    @Override // com.google.android.gms.internal.measurement.n7
    public final c6 b() {
        c7 c7Var = this.f2881a;
        return c7Var instanceof c6 ? (c6) ((c6) c7Var).g(4) : ((a6) ((c6) c7Var).g(5)).c();
    }

    @Override // com.google.android.gms.internal.measurement.n7
    public final void c(Object obj, Object obj2) {
        p7.h(this.f2882b, obj, obj2);
    }

    @Override // com.google.android.gms.internal.measurement.n7
    public final void d(Object obj, byte[] bArr, int i9, int i10, l5 l5Var) {
        c6 c6Var = (c6) obj;
        if (c6Var.zzb == t7.f3153f) {
            c6Var.zzb = t7.f();
        }
        a2.a.v(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.n7
    public final void e(Object obj, y3.z zVar) {
        this.f2883c.getClass();
        a2.a.v(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.n7
    public final int f(Object obj) {
        this.f2882b.getClass();
        t7 t7Var = ((c6) obj).zzb;
        int i9 = t7Var.f3157d;
        if (i9 != -1) {
            return i9;
        }
        int iD = 0;
        for (int i10 = 0; i10 < t7Var.f3154a; i10++) {
            int i11 = t7Var.f3155b[i10] >>> 3;
            p5 p5Var = (p5) t7Var.f3156c[i10];
            iD += s5.d(3, p5Var) + s5.z(2, i11) + (s5.B(8) << 1);
        }
        t7Var.f3157d = iD;
        return iD;
    }

    @Override // com.google.android.gms.internal.measurement.n7
    public final void g(Object obj) {
        this.f2882b.getClass();
        s7.c(obj);
        this.f2883c.getClass();
        a2.a.v(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.n7
    public final boolean h(Object obj, Object obj2) {
        s7 s7Var = this.f2882b;
        s7Var.getClass();
        t7 t7Var = ((c6) obj).zzb;
        s7Var.getClass();
        return t7Var.equals(((c6) obj2).zzb);
    }

    @Override // com.google.android.gms.internal.measurement.n7
    public final int i(Object obj) {
        this.f2882b.getClass();
        return ((c6) obj).zzb.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.n7
    public final boolean j(Object obj) {
        this.f2883c.getClass();
        a2.a.v(obj);
        throw null;
    }
}

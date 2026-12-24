package r0;

import s7.z;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f7793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f7799g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f7800h;

    static {
        long j5 = a.f7777a;
        z.c(a.b(j5), a.c(j5));
    }

    public e(float f9, float f10, float f11, float f12, long j5, long j9, long j10, long j11) {
        this.f7793a = f9;
        this.f7794b = f10;
        this.f7795c = f11;
        this.f7796d = f12;
        this.f7797e = j5;
        this.f7798f = j9;
        this.f7799g = j10;
        this.f7800h = j11;
    }

    public final float a() {
        return this.f7796d - this.f7794b;
    }

    public final float b() {
        return this.f7795c - this.f7793a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f7793a, eVar.f7793a) == 0 && Float.compare(this.f7794b, eVar.f7794b) == 0 && Float.compare(this.f7795c, eVar.f7795c) == 0 && Float.compare(this.f7796d, eVar.f7796d) == 0 && a.a(this.f7797e, eVar.f7797e) && a.a(this.f7798f, eVar.f7798f) && a.a(this.f7799g, eVar.f7799g) && a.a(this.f7800h, eVar.f7800h);
    }

    public final int hashCode() {
        int i9 = a2.a.i(this.f7796d, a2.a.i(this.f7795c, a2.a.i(this.f7794b, Float.floatToIntBits(this.f7793a) * 31, 31), 31), 31);
        long j5 = this.f7797e;
        long j9 = this.f7798f;
        int i10 = (((int) (j9 ^ (j9 >>> 32))) + ((((int) (j5 ^ (j5 >>> 32))) + i9) * 31)) * 31;
        long j10 = this.f7799g;
        int i11 = (((int) (j10 ^ (j10 >>> 32))) + i10) * 31;
        long j11 = this.f7800h;
        return ((int) (j11 ^ (j11 >>> 32))) + i11;
    }

    public final String toString() {
        String str = q4.a.H0(this.f7793a) + ", " + q4.a.H0(this.f7794b) + ", " + q4.a.H0(this.f7795c) + ", " + q4.a.H0(this.f7796d);
        long j5 = this.f7797e;
        long j9 = this.f7798f;
        boolean zA = a.a(j5, j9);
        long j10 = this.f7799g;
        long j11 = this.f7800h;
        if (!zA || !a.a(j9, j10) || !a.a(j10, j11)) {
            return "RoundRect(rect=" + str + ", topLeft=" + ((Object) a.d(j5)) + ", topRight=" + ((Object) a.d(j9)) + ", bottomRight=" + ((Object) a.d(j10)) + ", bottomLeft=" + ((Object) a.d(j11)) + ')';
        }
        if (a.b(j5) == a.c(j5)) {
            return "RoundRect(rect=" + str + ", radius=" + q4.a.H0(a.b(j5)) + ')';
        }
        return "RoundRect(rect=" + str + ", x=" + q4.a.H0(a.b(j5)) + ", y=" + q4.a.H0(a.c(j5)) + ')';
    }
}

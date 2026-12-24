package z4;

import android.animation.TimeInterpolator;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f11085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f11086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TimeInterpolator f11087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11089e;

    public final TimeInterpolator a() {
        TimeInterpolator timeInterpolator = this.f11087c;
        return timeInterpolator != null ? timeInterpolator : a.f11080b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f11085a == cVar.f11085a && this.f11086b == cVar.f11086b && this.f11088d == cVar.f11088d && this.f11089e == cVar.f11089e) {
            return a().getClass().equals(cVar.a().getClass());
        }
        return false;
    }

    public final int hashCode() {
        long j5 = this.f11085a;
        long j9 = this.f11086b;
        return ((((a().getClass().hashCode() + (((((int) (j5 ^ (j5 >>> 32))) * 31) + ((int) (j9 ^ (j9 >>> 32)))) * 31)) * 31) + this.f11088d) * 31) + this.f11089e;
    }

    public final String toString() {
        return "\n" + c.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + this.f11085a + " duration: " + this.f11086b + " interpolator: " + a().getClass() + " repeatCount: " + this.f11088d + " repeatMode: " + this.f11089e + "}\n";
    }
}

package v1;

import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class c implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9095a;

    public c(long j5) {
        this.f9095a = j5;
        if (j5 == s0.r.f8402g) {
            throw new IllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.".toString());
        }
    }

    @Override // v1.p
    public final long a() {
        return this.f9095a;
    }

    @Override // v1.p
    public final s0.n b() {
        return null;
    }

    @Override // v1.p
    public final float c() {
        return s0.r.d(this.f9095a);
    }

    @Override // v1.p
    public final /* synthetic */ p d(p pVar) {
        return y1.a(this, pVar);
    }

    @Override // v1.p
    public final /* synthetic */ p e(i7.a aVar) {
        return y1.c(this, aVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && s0.r.c(this.f9095a, ((c) obj).f9095a);
    }

    public final int hashCode() {
        int i9 = s0.r.f8403h;
        return y6.j.a(this.f9095a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) s0.r.i(this.f9095a)) + ')';
    }
}

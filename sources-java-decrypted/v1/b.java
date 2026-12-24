package v1;

import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class b implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s0.o f9093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9094b;

    public b(s0.o oVar, float f9) {
        v4.d.m(oVar, "value");
        this.f9093a = oVar;
        this.f9094b = f9;
    }

    @Override // v1.p
    public final long a() {
        int i9 = s0.r.f8403h;
        return s0.r.f8402g;
    }

    @Override // v1.p
    public final s0.n b() {
        return this.f9093a;
    }

    @Override // v1.p
    public final float c() {
        return this.f9094b;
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
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return v4.d.c(this.f9093a, bVar.f9093a) && Float.compare(this.f9094b, bVar.f9094b) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f9094b) + (this.f9093a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BrushStyle(value=");
        sb.append(this.f9093a);
        sb.append(", alpha=");
        return a2.a.p(sb, this.f9094b, ')');
    }
}

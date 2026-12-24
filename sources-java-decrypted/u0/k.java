package u0;

import s0.h0;
import s0.i0;

/* JADX INFO: loaded from: classes.dex */
public final class k extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8957e;

    public k(float f9, float f10, int i9, int i10, int i11) {
        f9 = (i11 & 1) != 0 ? 0.0f : f9;
        f10 = (i11 & 2) != 0 ? 4.0f : f10;
        i9 = (i11 & 4) != 0 ? 0 : i9;
        i10 = (i11 & 8) != 0 ? 0 : i10;
        this.f8954b = f9;
        this.f8955c = f10;
        this.f8956d = i9;
        this.f8957e = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f8954b != kVar.f8954b || this.f8955c != kVar.f8955c || !h0.a(this.f8956d, kVar.f8956d) || !i0.a(this.f8957e, kVar.f8957e)) {
            return false;
        }
        kVar.getClass();
        return v4.d.c(null, null);
    }

    public final int hashCode() {
        return (((a2.a.i(this.f8955c, Float.floatToIntBits(this.f8954b) * 31, 31) + this.f8956d) * 31) + this.f8957e) * 31;
    }

    public final String toString() {
        return "Stroke(width=" + this.f8954b + ", miter=" + this.f8955c + ", cap=" + ((Object) h0.b(this.f8956d)) + ", join=" + ((Object) i0.b(this.f8957e)) + ", pathEffect=null)";
    }
}

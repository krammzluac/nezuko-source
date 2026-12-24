package q1;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k1.c f7426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k1.y f7428c;

    static {
        k0.l.a(w.f7421s, x.f7422t);
    }

    public y(k1.c cVar, long j5, k1.y yVar) {
        k1.y yVar2;
        this.f7426a = cVar;
        String str = cVar.f5765s;
        int length = str.length();
        int i9 = k1.y.f5890c;
        int i10 = (int) (j5 >> 32);
        int iU = v4.d.u(i10, 0, length);
        int i11 = (int) (j5 & 4294967295L);
        int iU2 = v4.d.u(i11, 0, length);
        this.f7427b = (iU == i10 && iU2 == i11) ? j5 : s4.h.d(iU, iU2);
        if (yVar != null) {
            int length2 = str.length();
            long j9 = yVar.f5891a;
            int i12 = (int) (j9 >> 32);
            int iU3 = v4.d.u(i12, 0, length2);
            int i13 = (int) (j9 & 4294967295L);
            int iU4 = v4.d.u(i13, 0, length2);
            yVar2 = new k1.y((iU3 == i12 && iU4 == i13) ? j9 : s4.h.d(iU3, iU4));
        } else {
            yVar2 = null;
        }
        this.f7428c = yVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        long j5 = yVar.f7427b;
        int i9 = k1.y.f5890c;
        return this.f7427b == j5 && v4.d.c(this.f7428c, yVar.f7428c) && v4.d.c(this.f7426a, yVar.f7426a);
    }

    public final int hashCode() {
        int i9;
        int iHashCode = this.f7426a.hashCode() * 31;
        int i10 = k1.y.f5890c;
        long j5 = this.f7427b;
        int i11 = (((int) (j5 ^ (j5 >>> 32))) + iHashCode) * 31;
        k1.y yVar = this.f7428c;
        if (yVar != null) {
            long j9 = yVar.f5891a;
            i9 = (int) (j9 ^ (j9 >>> 32));
        } else {
            i9 = 0;
        }
        return i11 + i9;
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.f7426a) + "', selection=" + ((Object) k1.y.c(this.f7427b)) + ", composition=" + this.f7428c + ')';
    }
}

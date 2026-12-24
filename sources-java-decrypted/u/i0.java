package u;

/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f8878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q4.a f8880c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return Float.compare(this.f8878a, i0Var.f8878a) == 0 && this.f8879b == i0Var.f8879b && v4.d.c(this.f8880c, i0Var.f8880c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public final int hashCode() {
        int iFloatToIntBits = Float.floatToIntBits(this.f8878a) * 31;
        boolean z = this.f8879b;
        ?? r8 = z;
        if (z) {
            r8 = 1;
        }
        int i9 = (iFloatToIntBits + r8) * 31;
        q4.a aVar = this.f8880c;
        return i9 + (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.f8878a + ", fill=" + this.f8879b + ", crossAxisAlignment=" + this.f8880c + ')';
    }
}

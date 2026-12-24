package l1;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6262c;

    public e(int i9, int i10, boolean z) {
        this.f6260a = i9;
        this.f6261b = i10;
        this.f6262c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f6260a == eVar.f6260a && this.f6261b == eVar.f6261b && this.f6262c == eVar.f6262c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final int hashCode() {
        int i9 = ((this.f6260a * 31) + this.f6261b) * 31;
        boolean z = this.f6262c;
        ?? r8 = z;
        if (z) {
            r8 = 1;
        }
        return i9 + r8;
    }

    public final String toString() {
        return "BidiRun(start=" + this.f6260a + ", end=" + this.f6261b + ", isRtl=" + this.f6262c + ')';
    }
}

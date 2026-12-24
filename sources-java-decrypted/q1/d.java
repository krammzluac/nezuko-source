package q1;

import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7388b;

    public d(int i9, int i10) {
        this.f7387a = i9;
        this.f7388b = i10;
        if (i9 < 0 || i10 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i9 + " and " + i10 + " respectively.").toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f7387a == dVar.f7387a && this.f7388b == dVar.f7388b;
    }

    public final int hashCode() {
        return (this.f7387a * 31) + this.f7388b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextCommand(lengthBeforeCursor=");
        sb.append(this.f7387a);
        sb.append(", lengthAfterCursor=");
        return y1.i(sb, this.f7388b, ')');
    }
}

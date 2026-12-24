package q1;

import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7392b;

    public e(int i9, int i10) {
        this.f7391a = i9;
        this.f7392b = i10;
        if (i9 < 0 || i10 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i9 + " and " + i10 + " respectively.").toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f7391a == eVar.f7391a && this.f7392b == eVar.f7392b;
    }

    public final int hashCode() {
        return (this.f7391a * 31) + this.f7392b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb.append(this.f7391a);
        sb.append(", lengthAfterCursor=");
        return y1.i(sb, this.f7392b, ')');
    }
}

package k1;

import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f5800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5802c;

    public k(s1.c cVar, int i9, int i10) {
        this.f5800a = cVar;
        this.f5801b = i9;
        this.f5802c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return v4.d.c(this.f5800a, kVar.f5800a) && this.f5801b == kVar.f5801b && this.f5802c == kVar.f5802c;
    }

    public final int hashCode() {
        return (((this.f5800a.hashCode() * 31) + this.f5801b) * 31) + this.f5802c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        sb.append(this.f5800a);
        sb.append(", startIndex=");
        sb.append(this.f5801b);
        sb.append(", endIndex=");
        return y1.i(sb, this.f5802c, ')');
    }
}

package k1;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f5793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f5798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f5799g;

    public j(a aVar, int i9, int i10, int i11, int i12, float f9, float f10) {
        this.f5793a = aVar;
        this.f5794b = i9;
        this.f5795c = i10;
        this.f5796d = i11;
        this.f5797e = i12;
        this.f5798f = f9;
        this.f5799g = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return v4.d.c(this.f5793a, jVar.f5793a) && this.f5794b == jVar.f5794b && this.f5795c == jVar.f5795c && this.f5796d == jVar.f5796d && this.f5797e == jVar.f5797e && Float.compare(this.f5798f, jVar.f5798f) == 0 && Float.compare(this.f5799g, jVar.f5799g) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f5799g) + a2.a.i(this.f5798f, ((((((((this.f5793a.hashCode() * 31) + this.f5794b) * 31) + this.f5795c) * 31) + this.f5796d) * 31) + this.f5797e) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphInfo(paragraph=");
        sb.append(this.f5793a);
        sb.append(", startIndex=");
        sb.append(this.f5794b);
        sb.append(", endIndex=");
        sb.append(this.f5795c);
        sb.append(", startLineIndex=");
        sb.append(this.f5796d);
        sb.append(", endLineIndex=");
        sb.append(this.f5797e);
        sb.append(", top=");
        sb.append(this.f5798f);
        sb.append(", bottom=");
        return a2.a.p(sb, this.f5799g, ')');
    }
}

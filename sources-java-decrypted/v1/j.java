package v1;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f9105b = new j(i.f9103b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9106a;

    public j(float f9) {
        this.f9106a = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        float f9 = ((j) obj).f9106a;
        float f10 = i.f9102a;
        return Float.compare(this.f9106a, f9) == 0;
    }

    public final int hashCode() {
        float f9 = i.f9102a;
        return (Float.floatToIntBits(this.f9106a) * 31) + 17;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("LineHeightStyle(alignment=");
        float f9 = this.f9106a;
        if (f9 == 0.0f) {
            float f10 = i.f9102a;
            str = "LineHeightStyle.Alignment.Top";
        } else if (f9 == i.f9102a) {
            str = "LineHeightStyle.Alignment.Center";
        } else if (f9 == i.f9103b) {
            str = "LineHeightStyle.Alignment.Proportional";
        } else if (f9 == i.f9104c) {
            str = "LineHeightStyle.Alignment.Bottom";
        } else {
            str = "LineHeightStyle.Alignment(topPercentage = " + f9 + ')';
        }
        sb.append((Object) str);
        sb.append(", trim=");
        sb.append((Object) "LineHeightStyle.Trim.Both");
        sb.append(')');
        return sb.toString();
    }
}

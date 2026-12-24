package v1;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f9100b = 66305;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9101a;

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f9101a == ((h) obj).f9101a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f9101a;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("LineBreak(strategy=");
        int i9 = this.f9101a;
        sb.append((Object) e.b(i9 & 255));
        sb.append(", strictness=");
        sb.append((Object) f.b((i9 >> 8) & 255));
        sb.append(", wordBreak=");
        int i10 = (i9 >> 16) & 255;
        if (i10 == 1) {
            str = "WordBreak.None";
        } else {
            str = i10 == 2 ? "WordBreak.Phrase" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }
}

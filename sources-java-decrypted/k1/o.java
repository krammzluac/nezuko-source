package k1;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5817a = true;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            return this.f5817a == ((o) obj).f5817a;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f5817a ? 1231 : 1237) * 31;
    }

    public final String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.f5817a + ", emojiSupportMatch=" + ((Object) f.a(0)) + ')';
    }
}

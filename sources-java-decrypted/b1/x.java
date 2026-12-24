package b1;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2242a;

    public final boolean equals(Object obj) {
        if (obj instanceof x) {
            return this.f2242a == ((x) obj).f2242a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2242a;
    }

    public final String toString() {
        return "PointerKeyboardModifiers(packedValue=" + this.f2242a + ')';
    }
}

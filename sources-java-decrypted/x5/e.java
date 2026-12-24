package x5;

/* JADX INFO: loaded from: classes.dex */
public final class e extends d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Object f10590s;

    public e(Object obj) {
        this.f10590s = obj;
    }

    @Override // x5.d
    public final Object a() {
        return this.f10590s;
    }

    @Override // x5.d
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f10590s.equals(((e) obj).f10590s);
        }
        return false;
    }

    public final int hashCode() {
        return this.f10590s.hashCode() + 1502476572;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f10590s);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 13);
        sb.append("Optional.of(");
        sb.append(strValueOf);
        sb.append(")");
        return sb.toString();
    }
}

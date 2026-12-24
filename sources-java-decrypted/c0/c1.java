package c0;

/* JADX INFO: loaded from: classes.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2426b;

    public c1(Integer num, Object obj) {
        this.f2425a = num;
        this.f2426b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return v4.d.c(this.f2425a, c1Var.f2425a) && v4.d.c(this.f2426b, c1Var.f2426b);
    }

    public final int hashCode() {
        int iHashCode;
        Object obj = this.f2425a;
        int iHashCode2 = 0;
        if (obj instanceof Enum) {
            iHashCode = ((Enum) obj).ordinal();
        } else {
            iHashCode = obj != null ? obj.hashCode() : 0;
        }
        int i9 = iHashCode * 31;
        Object obj2 = this.f2426b;
        if (obj2 instanceof Enum) {
            iHashCode2 = ((Enum) obj2).ordinal();
        } else if (obj2 != null) {
            iHashCode2 = obj2.hashCode();
        }
        return iHashCode2 + i9;
    }

    public final String toString() {
        return "JoinedKey(left=" + this.f2425a + ", right=" + this.f2426b + ')';
    }
}

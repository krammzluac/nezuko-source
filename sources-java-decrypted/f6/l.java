package f6;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f4393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4395c;

    public l(int i9, int i10, Class cls) {
        this(t.a(cls), i9, i10);
    }

    public static l a(Class cls) {
        return new l(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f4393a.equals(lVar.f4393a) && this.f4394b == lVar.f4394b && this.f4395c == lVar.f4395c;
    }

    public final int hashCode() {
        return ((((this.f4393a.hashCode() ^ 1000003) * 1000003) ^ this.f4394b) * 1000003) ^ this.f4395c;
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f4393a);
        sb.append(", type=");
        int i9 = this.f4394b;
        if (i9 == 1) {
            str = "required";
        } else {
            str = i9 == 0 ? "optional" : "set";
        }
        sb.append(str);
        sb.append(", injection=");
        int i10 = this.f4395c;
        if (i10 == 0) {
            str2 = "direct";
        } else if (i10 == 1) {
            str2 = "provider";
        } else {
            if (i10 != 2) {
                throw new AssertionError(a2.a.k("Unsupported injection: ", i10));
            }
            str2 = "deferred";
        }
        return a2.a.q(sb, str2, "}");
    }

    public l(t tVar, int i9, int i10) {
        this.f4393a = tVar;
        this.f4394b = i9;
        this.f4395c = i10;
    }
}

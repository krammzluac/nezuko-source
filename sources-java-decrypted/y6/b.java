package y6;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Comparable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final b f10883t = new b();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f10884s;

    public b() {
        if (!new o7.e(0, 255, 1).b(1) || !new o7.e(0, 255, 1).b(8) || !new o7.e(0, 255, 1).b(21)) {
            throw new IllegalArgumentException("Version components are out of range: 1.8.21".toString());
        }
        this.f10884s = 67605;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        b bVar = (b) obj;
        v4.d.m(bVar, "other");
        return this.f10884s - bVar.f10884s;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        b bVar = obj instanceof b ? (b) obj : null;
        return bVar != null && this.f10884s == bVar.f10884s;
    }

    public final int hashCode() {
        return this.f10884s;
    }

    public final String toString() {
        return "1.8.21";
    }
}

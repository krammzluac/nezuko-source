package h8;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m8.h f4890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m8.h f4891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m8.h f4892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m8.h f4893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final m8.h f4894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final m8.h f4895i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m8.h f4897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m8.h f4898c;

    static {
        m8.h hVar = m8.h.f6563v;
        f4890d = j8.k.c(":");
        f4891e = j8.k.c(":status");
        f4892f = j8.k.c(":method");
        f4893g = j8.k.c(":path");
        f4894h = j8.k.c(":scheme");
        f4895i = j8.k.c(":authority");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(String str, String str2) {
        this(j8.k.c(str), j8.k.c(str2));
        v4.d.m(str, "name");
        v4.d.m(str2, "value");
        m8.h hVar = m8.h.f6563v;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return v4.d.c(this.f4897b, cVar.f4897b) && v4.d.c(this.f4898c, cVar.f4898c);
    }

    public final int hashCode() {
        m8.h hVar = this.f4897b;
        int iHashCode = (hVar != null ? hVar.hashCode() : 0) * 31;
        m8.h hVar2 = this.f4898c;
        return iHashCode + (hVar2 != null ? hVar2.hashCode() : 0);
    }

    public final String toString() {
        return this.f4897b.i() + ": " + this.f4898c.i();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(m8.h hVar, String str) {
        this(hVar, j8.k.c(str));
        v4.d.m(hVar, "name");
        v4.d.m(str, "value");
        m8.h hVar2 = m8.h.f6563v;
    }

    public c(m8.h hVar, m8.h hVar2) {
        v4.d.m(hVar, "name");
        v4.d.m(hVar2, "value");
        this.f4897b = hVar;
        this.f4898c = hVar2;
        this.f4896a = hVar2.b() + hVar.b() + 32;
    }
}

package f6;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f4407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f4408b;

    public t(Class cls, Class cls2) {
        this.f4407a = cls;
        this.f4408b = cls2;
    }

    public static t a(Class cls) {
        return new t(s.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t.class != obj.getClass()) {
            return false;
        }
        t tVar = (t) obj;
        if (this.f4408b.equals(tVar.f4408b)) {
            return this.f4407a.equals(tVar.f4407a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4407a.hashCode() + (this.f4408b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.f4408b;
        Class cls2 = this.f4407a;
        if (cls2 == s.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}

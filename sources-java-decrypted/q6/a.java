package q6;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7454b;

    public a(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null libraryName");
        }
        this.f7453a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f7454b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f7453a.equals(aVar.f7453a) && this.f7454b.equals(aVar.f7454b);
    }

    public final int hashCode() {
        return ((this.f7453a.hashCode() ^ 1000003) * 1000003) ^ this.f7454b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryVersion{libraryName=");
        sb.append(this.f7453a);
        sb.append(", version=");
        return a2.a.q(sb, this.f7454b, "}");
    }
}

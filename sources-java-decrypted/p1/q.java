package p1;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f7038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f7039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f7042e;

    public q(e eVar, l lVar, int i9, int i10, Object obj) {
        this.f7038a = eVar;
        this.f7039b = lVar;
        this.f7040c = i9;
        this.f7041d = i10;
        this.f7042e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return v4.d.c(this.f7038a, qVar.f7038a) && v4.d.c(this.f7039b, qVar.f7039b) && j.a(this.f7040c, qVar.f7040c) && k.a(this.f7041d, qVar.f7041d) && v4.d.c(this.f7042e, qVar.f7042e);
    }

    public final int hashCode() {
        e eVar = this.f7038a;
        int iHashCode = (((((((eVar == null ? 0 : eVar.hashCode()) * 31) + this.f7039b.f7035s) * 31) + this.f7040c) * 31) + this.f7041d) * 31;
        Object obj = this.f7042e;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TypefaceRequest(fontFamily=");
        sb.append(this.f7038a);
        sb.append(", fontWeight=");
        sb.append(this.f7039b);
        sb.append(", fontStyle=");
        int i9 = this.f7040c;
        if (j.a(i9, 0)) {
            str = "Normal";
        } else {
            str = j.a(i9, 1) ? "Italic" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", fontSynthesis=");
        sb.append((Object) k.b(this.f7041d));
        sb.append(", resourceLoaderCacheKey=");
        sb.append(this.f7042e);
        sb.append(')');
        return sb.toString();
    }
}

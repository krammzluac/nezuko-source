package a8;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j.w f500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v f501b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n f504e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a0 f506g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public y f507h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public y f508i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public y f509j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f510k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f511l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public e8.d f512m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f502c = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public o f505f = new o();

    public static void b(String str, y yVar) {
        if (yVar != null) {
            if (yVar.f519y != null) {
                throw new IllegalArgumentException(str.concat(".body != null").toString());
            }
            if (yVar.z != null) {
                throw new IllegalArgumentException(str.concat(".networkResponse != null").toString());
            }
            if (yVar.A != null) {
                throw new IllegalArgumentException(str.concat(".cacheResponse != null").toString());
            }
            if (yVar.B != null) {
                throw new IllegalArgumentException(str.concat(".priorResponse != null").toString());
            }
        }
    }

    public final y a() {
        int i9 = this.f502c;
        if (!(i9 >= 0)) {
            throw new IllegalStateException(("code < 0: " + this.f502c).toString());
        }
        j.w wVar = this.f500a;
        if (wVar == null) {
            throw new IllegalStateException("request == null".toString());
        }
        v vVar = this.f501b;
        if (vVar == null) {
            throw new IllegalStateException("protocol == null".toString());
        }
        String str = this.f503d;
        if (str != null) {
            return new y(wVar, vVar, str, i9, this.f504e, this.f505f.b(), this.f506g, this.f507h, this.f508i, this.f509j, this.f510k, this.f511l, this.f512m);
        }
        throw new IllegalStateException("message == null".toString());
    }
}

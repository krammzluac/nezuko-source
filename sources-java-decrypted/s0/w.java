package s0;

/* JADX INFO: loaded from: classes.dex */
public final class w extends z {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r0.e f8411h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g f8412i;

    public w(r0.e eVar) {
        g gVar;
        this.f8411h = eVar;
        long j5 = eVar.f7800h;
        float fB = r0.a.b(j5);
        long j9 = eVar.f7799g;
        float fB2 = r0.a.b(j9);
        boolean z = false;
        long j10 = eVar.f7797e;
        long j11 = eVar.f7798f;
        boolean z8 = fB == fB2 && r0.a.b(j9) == r0.a.b(j11) && r0.a.b(j11) == r0.a.b(j10);
        if (r0.a.c(j5) == r0.a.c(j9) && r0.a.c(j9) == r0.a.c(j11) && r0.a.c(j11) == r0.a.c(j10)) {
            z = true;
        }
        if (z8 && z) {
            gVar = null;
        } else {
            g gVarE = androidx.compose.ui.graphics.a.e();
            gVarE.a(eVar);
            gVar = gVarE;
        }
        this.f8412i = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w) {
            return v4.d.c(this.f8411h, ((w) obj).f8411h);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8411h.hashCode();
    }
}

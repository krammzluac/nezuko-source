package k1;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v1.k f5803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v1.m f5804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v1.r f5806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f5807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v1.j f5808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v1.h f5809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v1.d f5810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v1.t f5811i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f5812j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5813k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f5814l;

    public m(v1.k kVar, v1.m mVar, long j5, v1.r rVar, o oVar, v1.j jVar, v1.h hVar, v1.d dVar, v1.t tVar) {
        this.f5803a = kVar;
        this.f5804b = mVar;
        this.f5805c = j5;
        this.f5806d = rVar;
        this.f5807e = oVar;
        this.f5808f = jVar;
        this.f5809g = hVar;
        this.f5810h = dVar;
        this.f5811i = tVar;
        this.f5812j = kVar != null ? kVar.f9107a : 5;
        this.f5813k = hVar != null ? hVar.f9101a : v1.h.f9100b;
        this.f5814l = dVar != null ? dVar.f9096a : 1;
        if (w1.j.a(j5, w1.j.f9617c) || w1.j.c(j5) >= 0.0f) {
            return;
        }
        throw new IllegalStateException(("lineHeight can't be negative (" + w1.j.c(j5) + ')').toString());
    }

    public final m a(m mVar) {
        if (mVar == null) {
            return this;
        }
        long j5 = mVar.f5805c;
        if (s4.h.S(j5)) {
            j5 = this.f5805c;
        }
        long j9 = j5;
        v1.r rVar = mVar.f5806d;
        if (rVar == null) {
            rVar = this.f5806d;
        }
        v1.r rVar2 = rVar;
        v1.k kVar = mVar.f5803a;
        if (kVar == null) {
            kVar = this.f5803a;
        }
        v1.k kVar2 = kVar;
        v1.m mVar2 = mVar.f5804b;
        if (mVar2 == null) {
            mVar2 = this.f5804b;
        }
        v1.m mVar3 = mVar2;
        o oVar = mVar.f5807e;
        o oVar2 = this.f5807e;
        o oVar3 = (oVar2 != null && oVar == null) ? oVar2 : oVar;
        v1.j jVar = mVar.f5808f;
        if (jVar == null) {
            jVar = this.f5808f;
        }
        v1.j jVar2 = jVar;
        v1.h hVar = mVar.f5809g;
        if (hVar == null) {
            hVar = this.f5809g;
        }
        v1.h hVar2 = hVar;
        v1.d dVar = mVar.f5810h;
        if (dVar == null) {
            dVar = this.f5810h;
        }
        v1.d dVar2 = dVar;
        v1.t tVar = mVar.f5811i;
        if (tVar == null) {
            tVar = this.f5811i;
        }
        return new m(kVar2, mVar3, j9, rVar2, oVar3, jVar2, hVar2, dVar2, tVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return v4.d.c(this.f5803a, mVar.f5803a) && v4.d.c(this.f5804b, mVar.f5804b) && w1.j.a(this.f5805c, mVar.f5805c) && v4.d.c(this.f5806d, mVar.f5806d) && v4.d.c(this.f5807e, mVar.f5807e) && v4.d.c(this.f5808f, mVar.f5808f) && v4.d.c(this.f5809g, mVar.f5809g) && v4.d.c(this.f5810h, mVar.f5810h) && v4.d.c(this.f5811i, mVar.f5811i);
    }

    public final int hashCode() {
        v1.k kVar = this.f5803a;
        int i9 = (kVar != null ? kVar.f9107a : 0) * 31;
        v1.m mVar = this.f5804b;
        int iD = (w1.j.d(this.f5805c) + ((i9 + (mVar != null ? mVar.f9112a : 0)) * 31)) * 31;
        v1.r rVar = this.f5806d;
        int iHashCode = (iD + (rVar != null ? rVar.hashCode() : 0)) * 31;
        o oVar = this.f5807e;
        int iHashCode2 = (iHashCode + (oVar != null ? oVar.hashCode() : 0)) * 31;
        v1.j jVar = this.f5808f;
        int iHashCode3 = (iHashCode2 + (jVar != null ? jVar.hashCode() : 0)) * 31;
        v1.h hVar = this.f5809g;
        int i10 = (iHashCode3 + (hVar != null ? hVar.f9101a : 0)) * 31;
        v1.d dVar = this.f5810h;
        int i11 = (i10 + (dVar != null ? dVar.f9096a : 0)) * 31;
        v1.t tVar = this.f5811i;
        return i11 + (tVar != null ? tVar.hashCode() : 0);
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + this.f5803a + ", textDirection=" + this.f5804b + ", lineHeight=" + ((Object) w1.j.e(this.f5805c)) + ", textIndent=" + this.f5806d + ", platformStyle=" + this.f5807e + ", lineHeightStyle=" + this.f5808f + ", lineBreak=" + this.f5809g + ", hyphens=" + this.f5810h + ", textMotion=" + this.f5811i + ')';
    }
}

package k1;

import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z f5892d = new z(0, 0, null, null, null, 0, null, null, 0, 4194303);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f5893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f5894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f5895c;

    /* JADX WARN: Illegal instructions before constructor call */
    public z(long j5, long j9, p1.l lVar, p1.j jVar, p1.e eVar, long j10, v1.l lVar2, v1.k kVar, long j11, int i9) {
        long j12 = (i9 & 1) != 0 ? s0.r.f8402g : j5;
        this(new t(j12 != s0.r.f8402g ? new v1.c(j12) : v1.n.f9113a, (i9 & 2) != 0 ? w1.j.f9617c : j9, (i9 & 4) != 0 ? null : lVar, (i9 & 8) != 0 ? null : jVar, (p1.k) null, (i9 & 32) != 0 ? null : eVar, (String) null, (i9 & 128) != 0 ? w1.j.f9617c : j10, (v1.a) null, (v1.q) null, (r1.d) null, (i9 & 2048) != 0 ? s0.r.f8402g : 0L, (i9 & 4096) != 0 ? null : lVar2, (s0.c0) null, (u0.e) null), new m((i9 & 16384) != 0 ? null : kVar, null, (i9 & 65536) != 0 ? w1.j.f9617c : j11, null, null, null, null, null, null), null);
    }

    public static z a(z zVar, long j5, p1.l lVar, p1.m mVar, long j9, long j10, p pVar, int i9) {
        v1.p cVar;
        long jA = (i9 & 1) != 0 ? zVar.f5893a.f5852a.a() : 0L;
        long j11 = (i9 & 2) != 0 ? zVar.f5893a.f5853b : j5;
        p1.l lVar2 = (i9 & 4) != 0 ? zVar.f5893a.f5854c : lVar;
        p1.j jVar = (i9 & 8) != 0 ? zVar.f5893a.f5855d : null;
        p1.k kVar = (i9 & 16) != 0 ? zVar.f5893a.f5856e : null;
        p1.e eVar = (i9 & 32) != 0 ? zVar.f5893a.f5857f : mVar;
        String str = (i9 & 64) != 0 ? zVar.f5893a.f5858g : null;
        long j12 = (i9 & 128) != 0 ? zVar.f5893a.f5859h : j9;
        v1.a aVar = (i9 & 256) != 0 ? zVar.f5893a.f5860i : null;
        v1.q qVar = (i9 & 512) != 0 ? zVar.f5893a.f5861j : null;
        r1.d dVar = (i9 & 1024) != 0 ? zVar.f5893a.f5862k : null;
        long j13 = (i9 & 2048) != 0 ? zVar.f5893a.f5863l : 0L;
        v1.l lVar3 = (i9 & 4096) != 0 ? zVar.f5893a.f5864m : null;
        s0.c0 c0Var = (i9 & 8192) != 0 ? zVar.f5893a.f5865n : null;
        v1.k kVar2 = (i9 & 16384) != 0 ? zVar.f5894b.f5803a : null;
        v1.m mVar2 = (32768 & i9) != 0 ? zVar.f5894b.f5804b : null;
        long j14 = (65536 & i9) != 0 ? zVar.f5894b.f5805c : j10;
        v1.r rVar = (131072 & i9) != 0 ? zVar.f5894b.f5806d : null;
        p pVar2 = (262144 & i9) != 0 ? zVar.f5895c : pVar;
        v1.j jVar2 = (524288 & i9) != 0 ? zVar.f5894b.f5808f : null;
        v1.h hVar = (1048576 & i9) != 0 ? zVar.f5894b.f5809g : null;
        v1.d dVar2 = (i9 & 2097152) != 0 ? zVar.f5894b.f5810h : null;
        t tVar = zVar.f5893a;
        if (s0.r.c(jA, tVar.f5852a.a())) {
            cVar = tVar.f5852a;
        } else {
            cVar = jA != s0.r.f8402g ? new v1.c(jA) : v1.n.f9113a;
        }
        return new z(new t(cVar, j11, lVar2, jVar, kVar, eVar, str, j12, aVar, qVar, dVar, j13, lVar3, c0Var, tVar.f5866o), new m(kVar2, mVar2, j14, rVar, pVar2 != null ? pVar2.f5818a : null, jVar2, hVar, dVar2, zVar.f5894b.f5811i), pVar2);
    }

    public final z b(z zVar) {
        return (zVar == null || v4.d.c(zVar, f5892d)) ? this : new z(this.f5893a.b(zVar.f5893a), this.f5894b.a(zVar.f5894b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return v4.d.c(this.f5893a, zVar.f5893a) && v4.d.c(this.f5894b, zVar.f5894b) && v4.d.c(this.f5895c, zVar.f5895c);
    }

    public final int hashCode() {
        int iHashCode = (this.f5894b.hashCode() + (this.f5893a.hashCode() * 31)) * 31;
        p pVar = this.f5895c;
        return iHashCode + (pVar != null ? pVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        t tVar = this.f5893a;
        sb.append((Object) s0.r.i(tVar.f5852a.a()));
        sb.append(", brush=");
        sb.append(tVar.f5852a.b());
        sb.append(", alpha=");
        sb.append(tVar.f5852a.c());
        sb.append(", fontSize=");
        sb.append((Object) w1.j.e(tVar.f5853b));
        sb.append(", fontWeight=");
        sb.append(tVar.f5854c);
        sb.append(", fontStyle=");
        sb.append(tVar.f5855d);
        sb.append(", fontSynthesis=");
        sb.append(tVar.f5856e);
        sb.append(", fontFamily=");
        sb.append(tVar.f5857f);
        sb.append(", fontFeatureSettings=");
        sb.append(tVar.f5858g);
        sb.append(", letterSpacing=");
        sb.append((Object) w1.j.e(tVar.f5859h));
        sb.append(", baselineShift=");
        sb.append(tVar.f5860i);
        sb.append(", textGeometricTransform=");
        sb.append(tVar.f5861j);
        sb.append(", localeList=");
        sb.append(tVar.f5862k);
        sb.append(", background=");
        y1.n(tVar.f5863l, sb, ", textDecoration=");
        sb.append(tVar.f5864m);
        sb.append(", shadow=");
        sb.append(tVar.f5865n);
        sb.append(", drawStyle=");
        sb.append(tVar.f5866o);
        sb.append(", textAlign=");
        m mVar = this.f5894b;
        sb.append(mVar.f5803a);
        sb.append(", textDirection=");
        sb.append(mVar.f5804b);
        sb.append(", lineHeight=");
        sb.append((Object) w1.j.e(mVar.f5805c));
        sb.append(", textIndent=");
        sb.append(mVar.f5806d);
        sb.append(", platformStyle=");
        sb.append(this.f5895c);
        sb.append(", lineHeightStyle=");
        sb.append(mVar.f5808f);
        sb.append(", lineBreak=");
        sb.append(mVar.f5809g);
        sb.append(", hyphens=");
        sb.append(mVar.f5810h);
        sb.append(", textMotion=");
        sb.append(mVar.f5811i);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public z(t tVar, m mVar) {
        v4.d.m(tVar, "spanStyle");
        o oVar = mVar.f5807e;
        this(tVar, mVar, oVar == null ? null : new p(oVar));
    }

    public z(t tVar, m mVar, p pVar) {
        v4.d.m(tVar, "spanStyle");
        this.f5893a = tVar;
        this.f5894b = mVar;
        this.f5895c = pVar;
    }
}

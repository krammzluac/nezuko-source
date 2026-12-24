package k1;

import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v1.p f5852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p1.l f5854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p1.j f5855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p1.k f5856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p1.e f5857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f5858g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f5859h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v1.a f5860i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final v1.q f5861j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final r1.d f5862k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f5863l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final v1.l f5864m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final s0.c0 f5865n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final u0.e f5866o;

    /* JADX WARN: Illegal instructions before constructor call */
    public t(long j5, long j9, p1.l lVar, p1.j jVar, p1.k kVar, p1.e eVar, String str, long j10, v1.a aVar, v1.q qVar, r1.d dVar, long j11, v1.l lVar2, s0.c0 c0Var, int i9) {
        long j12 = (i9 & 1) != 0 ? s0.r.f8402g : j5;
        this(j12 != s0.r.f8402g ? new v1.c(j12) : v1.n.f9113a, (i9 & 2) != 0 ? w1.j.f9617c : j9, (i9 & 4) != 0 ? null : lVar, (i9 & 8) != 0 ? null : jVar, (i9 & 16) != 0 ? null : kVar, (i9 & 32) != 0 ? null : eVar, (i9 & 64) != 0 ? null : str, (i9 & 128) != 0 ? w1.j.f9617c : j10, (i9 & 256) != 0 ? null : aVar, (i9 & 512) != 0 ? null : qVar, (i9 & 1024) != 0 ? null : dVar, (i9 & 2048) != 0 ? s0.r.f8402g : j11, (i9 & 4096) != 0 ? null : lVar2, (i9 & 8192) != 0 ? null : c0Var, (u0.e) null);
    }

    public final boolean a(t tVar) {
        v4.d.m(tVar, "other");
        if (this == tVar) {
            return true;
        }
        return w1.j.a(this.f5853b, tVar.f5853b) && v4.d.c(this.f5854c, tVar.f5854c) && v4.d.c(this.f5855d, tVar.f5855d) && v4.d.c(this.f5856e, tVar.f5856e) && v4.d.c(this.f5857f, tVar.f5857f) && v4.d.c(this.f5858g, tVar.f5858g) && w1.j.a(this.f5859h, tVar.f5859h) && v4.d.c(this.f5860i, tVar.f5860i) && v4.d.c(this.f5861j, tVar.f5861j) && v4.d.c(this.f5862k, tVar.f5862k) && s0.r.c(this.f5863l, tVar.f5863l) && v4.d.c(null, null);
    }

    public final t b(t tVar) {
        if (tVar == null) {
            return this;
        }
        v1.p pVarD = this.f5852a.d(tVar.f5852a);
        p1.e eVar = tVar.f5857f;
        if (eVar == null) {
            eVar = this.f5857f;
        }
        p1.e eVar2 = eVar;
        long j5 = tVar.f5853b;
        if (s4.h.S(j5)) {
            j5 = this.f5853b;
        }
        long j9 = j5;
        p1.l lVar = tVar.f5854c;
        if (lVar == null) {
            lVar = this.f5854c;
        }
        p1.l lVar2 = lVar;
        p1.j jVar = tVar.f5855d;
        if (jVar == null) {
            jVar = this.f5855d;
        }
        p1.j jVar2 = jVar;
        p1.k kVar = tVar.f5856e;
        if (kVar == null) {
            kVar = this.f5856e;
        }
        p1.k kVar2 = kVar;
        String str = tVar.f5858g;
        if (str == null) {
            str = this.f5858g;
        }
        String str2 = str;
        long j10 = tVar.f5859h;
        if (s4.h.S(j10)) {
            j10 = this.f5859h;
        }
        long j11 = j10;
        v1.a aVar = tVar.f5860i;
        if (aVar == null) {
            aVar = this.f5860i;
        }
        v1.a aVar2 = aVar;
        v1.q qVar = tVar.f5861j;
        if (qVar == null) {
            qVar = this.f5861j;
        }
        v1.q qVar2 = qVar;
        r1.d dVar = tVar.f5862k;
        if (dVar == null) {
            dVar = this.f5862k;
        }
        r1.d dVar2 = dVar;
        long j12 = s0.r.f8402g;
        long j13 = tVar.f5863l;
        long j14 = j13 != j12 ? j13 : this.f5863l;
        v1.l lVar3 = tVar.f5864m;
        if (lVar3 == null) {
            lVar3 = this.f5864m;
        }
        v1.l lVar4 = lVar3;
        s0.c0 c0Var = tVar.f5865n;
        if (c0Var == null) {
            c0Var = this.f5865n;
        }
        s0.c0 c0Var2 = c0Var;
        u0.e eVar3 = tVar.f5866o;
        if (eVar3 == null) {
            eVar3 = this.f5866o;
        }
        return new t(pVarD, j9, lVar2, jVar2, kVar2, eVar2, str2, j11, aVar2, qVar2, dVar2, j14, lVar4, c0Var2, eVar3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (a(tVar)) {
            if (v4.d.c(this.f5852a, tVar.f5852a) && v4.d.c(this.f5864m, tVar.f5864m) && v4.d.c(this.f5865n, tVar.f5865n) && v4.d.c(this.f5866o, tVar.f5866o)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        v1.p pVar = this.f5852a;
        long jA = pVar.a();
        int i9 = s0.r.f8403h;
        int iA = y6.j.a(jA) * 31;
        s0.n nVarB = pVar.b();
        int iD = (w1.j.d(this.f5853b) + ((Float.floatToIntBits(pVar.c()) + ((iA + (nVarB != null ? nVarB.hashCode() : 0)) * 31)) * 31)) * 31;
        p1.l lVar = this.f5854c;
        int i10 = (iD + (lVar != null ? lVar.f7035s : 0)) * 31;
        p1.j jVar = this.f5855d;
        int i11 = (i10 + (jVar != null ? jVar.f7028a : 0)) * 31;
        p1.k kVar = this.f5856e;
        int i12 = (i11 + (kVar != null ? kVar.f7029a : 0)) * 31;
        p1.e eVar = this.f5857f;
        int iHashCode = (i12 + (eVar != null ? eVar.hashCode() : 0)) * 31;
        String str = this.f5858g;
        int iD2 = (w1.j.d(this.f5859h) + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31)) * 31;
        v1.a aVar = this.f5860i;
        int iFloatToIntBits = (iD2 + (aVar != null ? Float.floatToIntBits(aVar.f9092a) : 0)) * 31;
        v1.q qVar = this.f5861j;
        int iHashCode2 = (iFloatToIntBits + (qVar != null ? qVar.hashCode() : 0)) * 31;
        r1.d dVar = this.f5862k;
        int iA2 = (y6.j.a(this.f5863l) + ((iHashCode2 + (dVar != null ? dVar.f7810s.hashCode() : 0)) * 31)) * 31;
        v1.l lVar2 = this.f5864m;
        int i13 = (iA2 + (lVar2 != null ? lVar2.f9111a : 0)) * 31;
        s0.c0 c0Var = this.f5865n;
        int iHashCode3 = (i13 + (c0Var != null ? c0Var.hashCode() : 0)) * 961;
        u0.e eVar2 = this.f5866o;
        return iHashCode3 + (eVar2 != null ? eVar2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        v1.p pVar = this.f5852a;
        sb.append((Object) s0.r.i(pVar.a()));
        sb.append(", brush=");
        sb.append(pVar.b());
        sb.append(", alpha=");
        sb.append(pVar.c());
        sb.append(", fontSize=");
        sb.append((Object) w1.j.e(this.f5853b));
        sb.append(", fontWeight=");
        sb.append(this.f5854c);
        sb.append(", fontStyle=");
        sb.append(this.f5855d);
        sb.append(", fontSynthesis=");
        sb.append(this.f5856e);
        sb.append(", fontFamily=");
        sb.append(this.f5857f);
        sb.append(", fontFeatureSettings=");
        sb.append(this.f5858g);
        sb.append(", letterSpacing=");
        sb.append((Object) w1.j.e(this.f5859h));
        sb.append(", baselineShift=");
        sb.append(this.f5860i);
        sb.append(", textGeometricTransform=");
        sb.append(this.f5861j);
        sb.append(", localeList=");
        sb.append(this.f5862k);
        sb.append(", background=");
        y1.n(this.f5863l, sb, ", textDecoration=");
        sb.append(this.f5864m);
        sb.append(", shadow=");
        sb.append(this.f5865n);
        sb.append(", platformStyle=null, drawStyle=");
        sb.append(this.f5866o);
        sb.append(')');
        return sb.toString();
    }

    public t(v1.p pVar, long j5, p1.l lVar, p1.j jVar, p1.k kVar, p1.e eVar, String str, long j9, v1.a aVar, v1.q qVar, r1.d dVar, long j10, v1.l lVar2, s0.c0 c0Var, u0.e eVar2) {
        this.f5852a = pVar;
        this.f5853b = j5;
        this.f5854c = lVar;
        this.f5855d = jVar;
        this.f5856e = kVar;
        this.f5857f = eVar;
        this.f5858g = str;
        this.f5859h = j9;
        this.f5860i = aVar;
        this.f5861j = qVar;
        this.f5862k = dVar;
        this.f5863l = j10;
        this.f5864m = lVar2;
        this.f5865n = c0Var;
        this.f5866o = eVar2;
    }
}

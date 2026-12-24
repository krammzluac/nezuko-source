package androidx.compose.ui.draw;

import e1.j;
import g1.u0;
import n0.d;
import n0.n;
import p0.h;
import r0.f;
import s0.s;

/* JADX INFO: loaded from: classes.dex */
final class PainterModifierNodeElement extends u0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final v0.a f837s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f838t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final d f839u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final j f840v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final float f841w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final s f842x;

    public PainterModifierNodeElement(v0.a aVar, boolean z, d dVar, j jVar, float f9, s sVar) {
        v4.d.m(aVar, "painter");
        this.f837s = aVar;
        this.f838t = z;
        this.f839u = dVar;
        this.f840v = jVar;
        this.f841w = f9;
        this.f842x = sVar;
    }

    @Override // g1.u0
    public final n d() {
        v0.a aVar = this.f837s;
        v4.d.m(aVar, "painter");
        d dVar = this.f839u;
        v4.d.m(dVar, "alignment");
        j jVar = this.f840v;
        v4.d.m(jVar, "contentScale");
        h hVar = new h();
        hVar.C = aVar;
        hVar.D = this.f838t;
        hVar.E = dVar;
        hVar.F = jVar;
        hVar.G = this.f841w;
        hVar.H = this.f842x;
        return hVar;
    }

    @Override // g1.u0
    public final boolean e() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PainterModifierNodeElement)) {
            return false;
        }
        PainterModifierNodeElement painterModifierNodeElement = (PainterModifierNodeElement) obj;
        return v4.d.c(this.f837s, painterModifierNodeElement.f837s) && this.f838t == painterModifierNodeElement.f838t && v4.d.c(this.f839u, painterModifierNodeElement.f839u) && v4.d.c(this.f840v, painterModifierNodeElement.f840v) && Float.compare(this.f841w, painterModifierNodeElement.f841w) == 0 && v4.d.c(this.f842x, painterModifierNodeElement.f842x);
    }

    @Override // g1.u0
    public final n f(n nVar) {
        h hVar = (h) nVar;
        v4.d.m(hVar, "node");
        boolean z = hVar.D;
        v0.a aVar = this.f837s;
        boolean z8 = this.f838t;
        boolean z9 = z != z8 || (z8 && !f.a(hVar.C.a(), aVar.a()));
        v4.d.m(aVar, "<set-?>");
        hVar.C = aVar;
        hVar.D = z8;
        d dVar = this.f839u;
        v4.d.m(dVar, "<set-?>");
        hVar.E = dVar;
        j jVar = this.f840v;
        v4.d.m(jVar, "<set-?>");
        hVar.F = jVar;
        hVar.G = this.f841w;
        hVar.H = this.f842x;
        if (z9) {
            g1.h.q(hVar).s();
        }
        g1.h.l(hVar);
        return hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final int hashCode() {
        int iHashCode = this.f837s.hashCode() * 31;
        boolean z = this.f838t;
        ?? r8 = z;
        if (z) {
            r8 = 1;
        }
        int i9 = a2.a.i(this.f841w, (this.f840v.hashCode() + ((this.f839u.hashCode() + ((iHashCode + r8) * 31)) * 31)) * 31, 31);
        s sVar = this.f842x;
        return i9 + (sVar == null ? 0 : sVar.hashCode());
    }

    public final String toString() {
        return "PainterModifierNodeElement(painter=" + this.f837s + ", sizeToIntrinsics=" + this.f838t + ", alignment=" + this.f839u + ", contentScale=" + this.f840v + ", alpha=" + this.f841w + ", colorFilter=" + this.f842x + ')';
    }
}

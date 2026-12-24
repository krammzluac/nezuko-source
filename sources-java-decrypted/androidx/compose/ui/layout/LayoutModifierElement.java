package androidx.compose.ui.layout;

import g1.u0;
import i7.f;
import n0.n;
import r.g;
import v4.d;

/* JADX INFO: loaded from: classes.dex */
final class LayoutModifierElement extends u0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final f f858s;

    public LayoutModifierElement(g gVar) {
        this.f858s = gVar;
    }

    @Override // g1.u0
    public final n d() {
        f fVar = this.f858s;
        d.m(fVar, "measureBlock");
        e1.n nVar = new e1.n();
        nVar.C = fVar;
        return nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutModifierElement) && d.c(this.f858s, ((LayoutModifierElement) obj).f858s);
    }

    @Override // g1.u0
    public final n f(n nVar) {
        e1.n nVar2 = (e1.n) nVar;
        d.m(nVar2, "node");
        f fVar = this.f858s;
        d.m(fVar, "<set-?>");
        nVar2.C = fVar;
        return nVar2;
    }

    public final int hashCode() {
        return this.f858s.hashCode();
    }

    public final String toString() {
        return "LayoutModifierElement(measure=" + this.f858s + ')';
    }
}

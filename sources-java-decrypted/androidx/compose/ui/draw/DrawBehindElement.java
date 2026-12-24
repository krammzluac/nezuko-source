package androidx.compose.ui.draw;

import g1.u0;
import i7.c;
import n0.n;
import v4.d;
import x.h;

/* JADX INFO: loaded from: classes.dex */
final class DrawBehindElement extends u0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c f836s;

    public DrawBehindElement(h hVar) {
        this.f836s = hVar;
    }

    @Override // g1.u0
    public final n d() {
        c cVar = this.f836s;
        d.m(cVar, "onDraw");
        p0.c cVar2 = new p0.c();
        cVar2.C = cVar;
        return cVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawBehindElement) && d.c(this.f836s, ((DrawBehindElement) obj).f836s);
    }

    @Override // g1.u0
    public final n f(n nVar) {
        p0.c cVar = (p0.c) nVar;
        d.m(cVar, "node");
        c cVar2 = this.f836s;
        d.m(cVar2, "<set-?>");
        cVar.C = cVar2;
        return cVar;
    }

    public final int hashCode() {
        return this.f836s.hashCode();
    }

    public final String toString() {
        return "DrawBehindElement(onDraw=" + this.f836s + ')';
    }
}

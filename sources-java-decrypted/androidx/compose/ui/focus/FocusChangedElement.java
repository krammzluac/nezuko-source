package androidx.compose.ui.focus;

import g1.u0;
import i7.c;
import n0.n;
import r.x0;
import v4.d;

/* JADX INFO: loaded from: classes.dex */
final class FocusChangedElement extends u0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c f843s;

    public FocusChangedElement(x0 x0Var) {
        this.f843s = x0Var;
    }

    @Override // g1.u0
    public final n d() {
        c cVar = this.f843s;
        d.m(cVar, "onFocusChanged");
        q0.a aVar = new q0.a();
        aVar.C = cVar;
        return aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusChangedElement) && d.c(this.f843s, ((FocusChangedElement) obj).f843s);
    }

    @Override // g1.u0
    public final n f(n nVar) {
        q0.a aVar = (q0.a) nVar;
        d.m(aVar, "node");
        c cVar = this.f843s;
        d.m(cVar, "<set-?>");
        aVar.C = cVar;
        return aVar;
    }

    public final int hashCode() {
        return this.f843s.hashCode();
    }

    public final String toString() {
        return "FocusChangedElement(onFocusChanged=" + this.f843s + ')';
    }
}

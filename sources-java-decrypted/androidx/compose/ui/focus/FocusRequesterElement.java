package androidx.compose.ui.focus;

import g1.u0;
import n0.n;
import q0.l;
import v4.d;

/* JADX INFO: loaded from: classes.dex */
final class FocusRequesterElement extends u0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final l f846s;

    public FocusRequesterElement(l lVar) {
        d.m(lVar, "focusRequester");
        this.f846s = lVar;
    }

    @Override // g1.u0
    public final n d() {
        l lVar = this.f846s;
        d.m(lVar, "focusRequester");
        q0.n nVar = new q0.n();
        nVar.C = lVar;
        return nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusRequesterElement) && d.c(this.f846s, ((FocusRequesterElement) obj).f846s);
    }

    @Override // g1.u0
    public final n f(n nVar) {
        q0.n nVar2 = (q0.n) nVar;
        d.m(nVar2, "node");
        nVar2.C.f7367a.l(nVar2);
        l lVar = this.f846s;
        d.m(lVar, "<set-?>");
        nVar2.C = lVar;
        lVar.f7367a.b(nVar2);
        return nVar2;
    }

    public final int hashCode() {
        return this.f846s.hashCode();
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.f846s + ')';
    }
}

package androidx.compose.ui.focus;

import g1.u0;
import i7.c;
import n0.n;
import q0.k;
import v4.d;

/* JADX INFO: loaded from: classes.dex */
final class FocusPropertiesElement extends u0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c f845s;

    public FocusPropertiesElement(c cVar) {
        this.f845s = cVar;
    }

    @Override // g1.u0
    public final n d() {
        c cVar = this.f845s;
        d.m(cVar, "focusPropertiesScope");
        k kVar = new k();
        kVar.C = cVar;
        return kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusPropertiesElement) && d.c(this.f845s, ((FocusPropertiesElement) obj).f845s);
    }

    @Override // g1.u0
    public final n f(n nVar) {
        k kVar = (k) nVar;
        d.m(kVar, "node");
        c cVar = this.f845s;
        d.m(cVar, "<set-?>");
        kVar.C = cVar;
        return kVar;
    }

    public final int hashCode() {
        return this.f845s.hashCode();
    }

    public final String toString() {
        return "FocusPropertiesElement(scope=" + this.f845s + ')';
    }
}

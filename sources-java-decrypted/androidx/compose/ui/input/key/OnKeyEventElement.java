package androidx.compose.ui.input.key;

import g1.u0;
import i7.c;
import n0.n;
import v4.d;

/* JADX INFO: loaded from: classes.dex */
public final class OnKeyEventElement extends u0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c f856s;

    public OnKeyEventElement(c cVar) {
        this.f856s = cVar;
    }

    @Override // g1.u0
    public final n d() {
        z0.c cVar = new z0.c();
        cVar.C = this.f856s;
        cVar.D = null;
        return cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OnKeyEventElement) && d.c(this.f856s, ((OnKeyEventElement) obj).f856s);
    }

    @Override // g1.u0
    public final n f(n nVar) {
        z0.c cVar = (z0.c) nVar;
        d.m(cVar, "node");
        cVar.C = this.f856s;
        cVar.D = null;
        return cVar;
    }

    public final int hashCode() {
        return this.f856s.hashCode();
    }

    public final String toString() {
        return "OnKeyEventElement(onKeyEvent=" + this.f856s + ')';
    }
}

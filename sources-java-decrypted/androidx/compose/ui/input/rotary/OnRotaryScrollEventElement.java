package androidx.compose.ui.input.rotary;

import androidx.compose.ui.platform.t;
import d1.b;
import g1.u0;
import i7.c;
import n0.n;
import v4.d;

/* JADX INFO: loaded from: classes.dex */
public final class OnRotaryScrollEventElement extends u0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c f857s = t.f1090u;

    @Override // g1.u0
    public final n d() {
        b bVar = new b();
        bVar.C = this.f857s;
        bVar.D = null;
        return bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OnRotaryScrollEventElement) && d.c(this.f857s, ((OnRotaryScrollEventElement) obj).f857s);
    }

    @Override // g1.u0
    public final n f(n nVar) {
        b bVar = (b) nVar;
        d.m(bVar, "node");
        bVar.C = this.f857s;
        bVar.D = null;
        return bVar;
    }

    public final int hashCode() {
        return this.f857s.hashCode();
    }

    public final String toString() {
        return "OnRotaryScrollEventElement(onRotaryScrollEvent=" + this.f857s + ')';
    }
}

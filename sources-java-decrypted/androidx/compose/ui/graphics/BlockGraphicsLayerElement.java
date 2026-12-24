package androidx.compose.ui.graphics;

import g1.u0;
import i7.c;
import n0.n;
import s0.m;
import v4.d;

/* JADX INFO: loaded from: classes.dex */
final class BlockGraphicsLayerElement extends u0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c f848s;

    public BlockGraphicsLayerElement(c cVar) {
        d.m(cVar, "block");
        this.f848s = cVar;
    }

    @Override // g1.u0
    public final n d() {
        c cVar = this.f848s;
        d.m(cVar, "layerBlock");
        m mVar = new m();
        mVar.C = cVar;
        return mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BlockGraphicsLayerElement) && d.c(this.f848s, ((BlockGraphicsLayerElement) obj).f848s);
    }

    @Override // g1.u0
    public final n f(n nVar) {
        m mVar = (m) nVar;
        d.m(mVar, "node");
        c cVar = this.f848s;
        d.m(cVar, "<set-?>");
        mVar.C = cVar;
        return mVar;
    }

    public final int hashCode() {
        return this.f848s.hashCode();
    }

    public final String toString() {
        return "BlockGraphicsLayerElement(block=" + this.f848s + ')';
    }
}

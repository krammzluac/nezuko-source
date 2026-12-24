package u;

import androidx.compose.ui.platform.j1;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends j1 implements e1.e0 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float f8842t = 1.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f8843u;

    public b0(boolean z) {
        this.f8843u = z;
    }

    @Override // n0.o
    public final /* synthetic */ n0.o c(n0.o oVar) {
        return a2.a.b(this, oVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        b0 b0Var = obj instanceof b0 ? (b0) obj : null;
        return b0Var != null && this.f8842t == b0Var.f8842t && this.f8843u == b0Var.f8843u;
    }

    @Override // n0.o
    public final Object h(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f8842t) * 31) + (this.f8843u ? 1231 : 1237);
    }

    @Override // n0.o
    public final /* synthetic */ boolean n(i7.c cVar) {
        return a2.a.a(this, cVar);
    }

    public final String toString() {
        return "LayoutWeightImpl(weight=" + this.f8842t + ", fill=" + this.f8843u + ')';
    }
}

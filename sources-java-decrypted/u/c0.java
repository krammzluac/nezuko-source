package u;

import androidx.compose.ui.platform.j1;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends j1 implements e1.m {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float f8844t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f8845u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f8846v = true;

    public c0(float f9, float f10) {
        this.f8844t = f9;
        this.f8845u = f10;
    }

    @Override // e1.m
    public final e1.w b(e1.y yVar, e1.u uVar, long j5) {
        v4.d.m(yVar, "$this$measure");
        e1.i0 i0VarA = uVar.a(j5);
        return yVar.f(i0VarA.f4108s, i0VarA.f4109t, z6.r.f11104s, new p.v(this, i0VarA, yVar, 4));
    }

    @Override // n0.o
    public final /* synthetic */ n0.o c(n0.o oVar) {
        return a2.a.b(this, oVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        c0 c0Var = obj instanceof c0 ? (c0) obj : null;
        return c0Var != null && w1.d.a(this.f8844t, c0Var.f8844t) && w1.d.a(this.f8845u, c0Var.f8845u) && this.f8846v == c0Var.f8846v;
    }

    @Override // n0.o
    public final Object h(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }

    public final int hashCode() {
        return a2.a.i(this.f8845u, Float.floatToIntBits(this.f8844t) * 31, 31) + (this.f8846v ? 1231 : 1237);
    }

    @Override // n0.o
    public final /* synthetic */ boolean n(i7.c cVar) {
        return a2.a.a(this, cVar);
    }

    public final String toString() {
        return "OffsetModifier(x=" + ((Object) w1.d.b(this.f8844t)) + ", y=" + ((Object) w1.d.b(this.f8845u)) + ", rtlAware=" + this.f8846v + ')';
    }
}

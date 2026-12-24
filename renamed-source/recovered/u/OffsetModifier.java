// [reconstructed] Original obfuscated name: u.c0
// [reconstructed] Recovered name: recovered.u.OffsetModifier (confidence: Tinggi)
// [reconstructed] Evidence: toString `OffsetModifier(x=, y=, rtlAware=`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.u;

import androidx.compose.ui.platform.j1;

/* JADX INFO: loaded from: classes.dex */
public final class OffsetModifier extends j1 implements e1.m {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float f8844t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f8845u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f8846v = true;

    public OffsetModifier(float f9, float f10) {
        this.f8844t = f9;
        this.f8845u = f10;
    }

    @Override // e1.m
    public final e1.w b(e1.y yVar, e1.u uVar, long j5) {
        recovered.v4.DiDalamnyaXLong.m(yVar, "$this$measure");
        e1.i0 i0VarA = uVar.a(j5);
        return yVar.f(i0VarA.f4108s, i0VarA.f4109t, z6.r.f11104s, new p.v(this, i0VarA, yVar, 4));
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ androidx.compose.ui.Modifier c(androidx.compose.ui.Modifier oVar) {
        return recovered.a2.StringBuilderConstraintLayoutCompose.b(this, oVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        c0 c0Var = obj instanceof c0 ? (c0) obj : null;
        return c0Var != null && w1.d.a(this.f8844t, c0Var.f8844t) && w1.d.a(this.f8845u, c0Var.f8845u) && this.f8846v == c0Var.f8846v;
    }

    @Override // androidx.compose.ui.Modifier
    public final Object h(Object obj, kotlin.jvm.functions.Function2 eVar) {
        return eVar.invoke(obj, this);
    }

    public final int hashCode() {
        return recovered.a2.StringBuilderConstraintLayoutCompose.i(this.f8845u, Float.floatToIntBits(this.f8844t) * 31, 31) + (this.f8846v ? 1231 : 1237);
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ boolean n(kotlin.jvm.functions.Function1 cVar) {
        return recovered.a2.StringBuilderConstraintLayoutCompose.a(this, cVar);
    }

    public final String toString() {
        return "OffsetModifier(x=" + ((Object) w1.d.b(this.f8844t)) + ", y=" + ((Object) w1.d.b(this.f8845u)) + ", rtlAware=" + this.f8846v + ')';
    }
}

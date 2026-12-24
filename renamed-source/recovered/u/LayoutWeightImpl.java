// [reconstructed] Original obfuscated name: u.b0
// [reconstructed] Recovered name: recovered.u.LayoutWeightImpl (confidence: Tinggi)
// [reconstructed] Evidence: toString `LayoutWeightImpl(weight=, fill=`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.u;

import androidx.compose.ui.platform.j1;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutWeightImpl extends j1 implements e1.e0 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float f8842t = 1.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f8843u;

    public LayoutWeightImpl(boolean z) {
        this.f8843u = z;
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ androidx.compose.ui.Modifier c(androidx.compose.ui.Modifier oVar) {
        return recovered.a2.StringBuilderConstraintLayoutCompose.b(this, oVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        b0 b0Var = obj instanceof b0 ? (b0) obj : null;
        return b0Var != null && this.f8842t == b0Var.f8842t && this.f8843u == b0Var.f8843u;
    }

    @Override // androidx.compose.ui.Modifier
    public final Object h(Object obj, kotlin.jvm.functions.Function2 eVar) {
        return eVar.invoke(obj, this);
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f8842t) * 31) + (this.f8843u ? 1231 : 1237);
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ boolean n(kotlin.jvm.functions.Function1 cVar) {
        return recovered.a2.StringBuilderConstraintLayoutCompose.a(this, cVar);
    }

    public final String toString() {
        return "LayoutWeightImpl(weight=" + this.f8842t + ", fill=" + this.f8843u + ')';
    }
}

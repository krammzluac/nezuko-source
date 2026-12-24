// [reconstructed] Original obfuscated name: u.a0
// [reconstructed] Recovered name: recovered.u.ModifierWeightFillElement (confidence: Sedang)
// [reconstructed] Evidence: string `$this$measure`, `direction`; field int+float, `new a0(1,0.8f,...)`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.u;

import androidx.compose.ui.platform.j1;
import recovered.r.DpTextUnitLayoutNodeEmit;

/* JADX INFO: loaded from: classes.dex */
public final class ModifierWeightFillElement extends j1 implements e1.m {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f8838t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f8839u;

    public ModifierWeightFillElement(int i9, float f9, d0 d0Var) {
        y1.m(i9, "direction");
        this.f8838t = i9;
        this.f8839u = f9;
    }

    @Override // e1.m
    public final e1.w b(e1.y yVar, e1.u uVar, long j5) {
        int iH;
        int iF;
        int iE;
        int iU;
        recovered.v4.DiDalamnyaXLong.m(yVar, "$this$measure");
        boolean zD = androidx.compose.ui.unit.Constraints.d(j5);
        float f9 = this.f8839u;
        int i9 = this.f8838t;
        if (!zD || i9 == 1) {
            iH = androidx.compose.ui.unit.Constraints.h(j5);
            iF = androidx.compose.ui.unit.Constraints.f(j5);
        } else {
            iH = recovered.v4.DiDalamnyaXLong.u(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.X(androidx.compose.ui.unit.Constraints.f(j5) * f9), androidx.compose.ui.unit.Constraints.h(j5), androidx.compose.ui.unit.Constraints.f(j5));
            iF = iH;
        }
        if (!androidx.compose.ui.unit.Constraints.c(j5) || i9 == 2) {
            int iG = androidx.compose.ui.unit.Constraints.g(j5);
            iE = androidx.compose.ui.unit.Constraints.e(j5);
            iU = iG;
        } else {
            iU = recovered.v4.DiDalamnyaXLong.u(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.X(androidx.compose.ui.unit.Constraints.e(j5) * f9), androidx.compose.ui.unit.Constraints.g(j5), androidx.compose.ui.unit.Constraints.e(j5));
            iE = iU;
        }
        e1.i0 i0VarA = uVar.a(recovered.a6.OkHttpHeadersComposeText.a(iH, iF, iU, iE));
        return yVar.f(i0VarA.f4108s, i0VarA.f4109t, z6.r.f11104s, new z(i0VarA, 0));
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ androidx.compose.ui.Modifier c(androidx.compose.ui.Modifier oVar) {
        return recovered.a2.StringBuilderConstraintLayoutCompose.b(this, oVar);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a0) {
            a0 a0Var = (a0) obj;
            if (this.f8838t == a0Var.f8838t && this.f8839u == a0Var.f8839u) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.Modifier
    public final Object h(Object obj, kotlin.jvm.functions.Function2 eVar) {
        return eVar.invoke(obj, this);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f8839u) + (q.i.e(this.f8838t) * 31);
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ boolean n(kotlin.jvm.functions.Function1 cVar) {
        return recovered.a2.StringBuilderConstraintLayoutCompose.a(this, cVar);
    }
}

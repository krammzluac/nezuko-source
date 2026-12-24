// [reconstructed] Original obfuscated name: g1.j
// [reconstructed] Recovered name: recovered.g1.SetterLayoutNodeMerged (confidence: Tinggi (synthetic))
// [reconstructed] Evidence: invoke case 0 set density `"$this$null"`, case lain layoutDirection/viewConfiguration
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.g1;

import androidx.compose.ui.platform.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class SetterLayoutNodeMerged extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final j f4521t = new SetterLayoutNodeMerged(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final j f4522u = new SetterLayoutNodeMerged(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final j f4523v = new SetterLayoutNodeMerged(2);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final j f4524w = new SetterLayoutNodeMerged(3);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final j f4525x = new SetterLayoutNodeMerged(4);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f4526s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SetterLayoutNodeMerged(int i9) {
        super(2);
        this.f4526s = i9;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        kotlin.Unit lVar = kotlin.Unit.f10897a;
        switch (this.f4526s) {
            case 0:
                m mVar = (m) obj;
                androidx.compose.ui.unit.Density bVar = (androidx.compose.ui.unit.Density) obj2;
                recovered.v4.DiDalamnyaXLong.m(mVar, "$this$null");
                recovered.v4.DiDalamnyaXLong.m(bVar, "it");
                i0 i0Var = (i0) mVar;
                if (!recovered.v4.DiDalamnyaXLong.c(i0Var.G, bVar)) {
                    i0Var.G = bVar;
                    i0Vaandroidx.compose.foundation.BorderStroke();
                    i0 i0VarK = i0Var.k();
                    if (i0VarK != null) {
                        i0VarK.p();
                    }
                    i0Var.r();
                }
                break;
            case 1:
                m mVar2 = (m) obj;
                androidx.compose.ui.unit.LayoutDirection iVar = (androidx.compose.ui.unit.LayoutDirection) obj2;
                recovered.v4.DiDalamnyaXLong.m(mVar2, "$this$null");
                recovered.v4.DiDalamnyaXLong.m(iVar, "it");
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.I != iVar) {
                    i0Var2.I = iVar;
                    i0Var2.s();
                    i0 i0VarK2 = i0Var2.k();
                    if (i0VarK2 != null) {
                        i0VarK2.p();
                    }
                    i0Var2.r();
                }
                break;
            case 2:
                m mVar3 = (m) obj;
                androidx.compose.ui.layout.MeasurePolicy vVar = (androidx.compose.ui.layout.MeasurePolicy) obj2;
                recovered.v4.DiDalamnyaXLong.m(mVar3, "$this$null");
                recovered.v4.DiDalamnyaXLong.m(vVar, "it");
                ((i0) mVar3).L(vVar);
                break;
            case 3:
                m mVar4 = (m) obj;
                androidx.compose.ui.Modifier oVar = (androidx.compose.ui.Modifier) obj2;
                recovered.v4.DiDalamnyaXLong.m(mVar4, "$this$null");
                recovered.v4.DiDalamnyaXLong.m(oVar, "it");
                ((i0) mVar4).M(oVar);
                break;
            default:
                m mVar5 = (m) obj;
                h2 h2Var = (h2) obj2;
                recovered.v4.DiDalamnyaXLong.m(mVar5, "$this$null");
                recovered.v4.DiDalamnyaXLong.m(h2Var, "it");
                ((i0) mVar5).J = h2Var;
                break;
        }
        return lVar;
    }
}

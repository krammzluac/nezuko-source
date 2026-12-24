// [reconstructed] Original obfuscated name: androidx.compose.ui.platform.t
// [reconstructed] Recovered name: recovered.androidx.compose.ui.platform.MergedPlatform (confidence: Tinggi (synthetic))
// [reconstructed] Evidence: 20 singleton Function1; `t.M` dipakai key composed verticalScroll
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.androidx.compose.ui.platform;

import android.content.res.Configuration;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class MergedPlatform extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f1095s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final t f1089t = new MergedPlatform(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final t f1090u = new MergedPlatform(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final t f1091v = new MergedPlatform(2);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final t f1092w = new MergedPlatform(3);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final t f1093x = new MergedPlatform(4);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final t f1094y = new MergedPlatform(5);
    public static final t z = new MergedPlatform(6);
    public static final t A = new MergedPlatform(7);
    public static final t B = new MergedPlatform(8);
    public static final t C = new MergedPlatform(9);
    public static final t D = new MergedPlatform(10);
    public static final t E = new MergedPlatform(11);
    public static final t F = new MergedPlatform(12);
    public static final t G = new MergedPlatform(13);
    public static final t H = new MergedPlatform(14);
    public static final t I = new MergedPlatform(15);
    public static final t J = new MergedPlatform(16);
    public static final t K = new MergedPlatform(17);
    public static final t L = new MergedPlatform(18);
    public static final t M = new MergedPlatform(19);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MergedPlatform(int i9) {
        super(1);
        this.f1095s = i9;
    }

    public final Boolean a(g1.i0 i0Var) {
        i1.f fVarI;
        i1.f fVarI2;
        boolean z8 = false;
        switch (this.f1095s) {
            case 3:
                recovered.v4.DiDalamnyaXLong.m(i0Var, "it");
                g1.q1 q1VarJ = recovered.s4.ComposeUnitParcelFirebase.J(i0Var);
                if (q1VarJ != null && (fVarI = g1.h.i(q1VarJ)) != null && fVarI.f5173t) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
            case 12:
                recovered.v4.DiDalamnyaXLong.m(i0Var, "it");
                g1.q1 q1VarJ2 = recovered.s4.ComposeUnitParcelFirebase.J(i0Var);
                if (q1VarJ2 != null && (fVarI2 = g1.h.i(q1VarJ2)) != null && fVarI2.f5173t) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
            case 13:
                recovered.v4.DiDalamnyaXLong.m(i0Var, "it");
                return Boolean.valueOf(recovered.s4.ComposeUnitParcelFirebase.J(i0Var) != null);
            default:
                recovered.v4.DiDalamnyaXLong.m(i0Var, "it");
                g1.q1 q1VarJ3 = recovered.s4.ComposeUnitParcelFirebase.J(i0Var);
                i1.f fVarI3 = q1VarJ3 != null ? g1.h.i(q1VarJ3) : null;
                if (fVarI3 != null && fVarI3.f5173t && fVarI3.b(i1.e.f5159g)) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
        }
    }

    public final Float b(i1.k kVar) {
        switch (this.f1095s) {
            case 4:
                recovered.v4.DiDalamnyaXLong.m(kVar, "it");
                return Float.valueOf(kVar.e().f7791c);
            case 5:
                recovered.v4.DiDalamnyaXLong.m(kVar, "it");
                return Float.valueOf(kVar.e().f7790b);
            case 6:
                recovered.v4.DiDalamnyaXLong.m(kVar, "it");
                return Float.valueOf(kVar.e().f7792d);
            case 7:
                recovered.v4.DiDalamnyaXLong.m(kVar, "it");
                return Float.valueOf(kVar.e().f7789a);
            case NezukoMenu.$stable /* 8 */:
                recovered.v4.DiDalamnyaXLong.m(kVar, "it");
                return Float.valueOf(kVar.e().f7789a);
            case 9:
                recovered.v4.DiDalamnyaXLong.m(kVar, "it");
                return Float.valueOf(kVar.e().f7790b);
            case 10:
                recovered.v4.DiDalamnyaXLong.m(kVar, "it");
                return Float.valueOf(kVar.e().f7792d);
            default:
                recovered.v4.DiDalamnyaXLong.m(kVar, "it");
                return Float.valueOf(kVar.e().f7791c);
        }
    }

    public final Float c(y6.e eVar) {
        switch (this.f1095s) {
            case 14:
                recovered.v4.DiDalamnyaXLong.m(eVar, "it");
                return Float.valueOf(((r0.d) eVar.f10885s).f7790b);
            default:
                recovered.v4.DiDalamnyaXLong.m(eVar, "it");
                return Float.valueOf(((r0.d) eVar.f10885s).f7792d);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        kotlin.Unit lVar = kotlin.Unit.f10897a;
        switch (this.f1095s) {
            case 0:
                recovered.v4.DiDalamnyaXLong.m((Configuration) obj, "it");
                return lVar;
            case 1:
                recovered.v4.DiDalamnyaXLong.m((d1.c) obj, "it");
                return Boolean.FALSE;
            case 2:
                recovered.v4.DiDalamnyaXLong.m((i1.r) obj, "$this$$receiver");
                return lVar;
            case 3:
                return a((g1.i0) obj);
            case 4:
                return b((i1.k) obj);
            case 5:
                return b((i1.k) obj);
            case 6:
                return b((i1.k) obj);
            case 7:
                return b((i1.k) obj);
            case NezukoMenu.$stable /* 8 */:
                return b((i1.k) obj);
            case 9:
                return b((i1.k) obj);
            case 10:
                return b((i1.k) obj);
            case 11:
                return b((i1.k) obj);
            case 12:
                return a((g1.i0) obj);
            case 13:
                return a((g1.i0) obj);
            case 14:
                return c((y6.e) obj);
            case 15:
                return c((y6.e) obj);
            case 16:
                return a((g1.i0) obj);
            case 17:
                recovered.v4.DiDalamnyaXLong.m((q1.r) obj, "it");
                q1.a0 a0Var = new q1.a0();
                new AtomicReference(null);
                return a0Var;
            case 18:
                recovered.v4.DiDalamnyaXLong.m(obj, "it");
                return Boolean.valueOf(j1.g(obj));
            default:
                recovered.a2.StringBuilderConstraintLayoutCompose.v(obj);
                recovered.v4.DiDalamnyaXLong.m(null, "$this$null");
                return lVar;
        }
    }
}

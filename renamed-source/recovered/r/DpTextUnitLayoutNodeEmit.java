// [reconstructed] Original obfuscated name: r.y1
// [reconstructed] Recovered name: recovered.r.DpTextUnitLayoutNodeEmit (confidence: Tinggi (bucket))
// [reconstructed] Evidence: string `Only Sp can convert to Px`, `DpSize is unspecified`, `invalid weight 1.0; must be greater than zero`; `y1.p()/q()`=fillMaxWidth/Height pola
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.r;

import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class DpTextUnitLayoutNodeEmit {
    public static v1.p a(v1.p pVar, v1.p pVar2) {
        recovered.v4.DiDalamnyaXLong.m(pVar2, "other");
        boolean z = pVar2 instanceof v1.b;
        if (!z || !(pVar instanceof v1.b)) {
            if (!z || (pVar instanceof v1.b)) {
                return (z || !(pVar instanceof v1.b)) ? pVar2.e(new v1.o(pVar, 1)) : pVar;
            }
            return pVar2;
        }
        v1.b bVar = (v1.b) pVar2;
        float fC = pVar2.c();
        v1.o oVar = new v1.o(pVar, 0);
        if (Float.isNaN(fC)) {
            fC = ((Number) oVar.invoke()).floatValue();
        }
        return new v1.b(bVar.f9093a, fC);
    }

    public static int b(float f9, androidx.compose.ui.unit.Density bVar) {
        float fR = bVar.r(f9);
        if (Float.isInfinite(fR)) {
            return Integer.MAX_VALUE;
        }
        return recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.X(fR);
    }

    public static v1.p c(v1.p pVar, kotlin.jvm.functions.Function0 aVar) {
        return !recovered.v4.DiDalamnyaXLong.c(pVar, v1.n.f9113a) ? pVar : (v1.p) aVar.invoke();
    }

    public static float d(long j5, androidx.compose.ui.unit.Density bVar) {
        if (!w1.k.a(w1.j.b(j5), 4294967296L)) {
            throw new IllegalStateException("Only Sp can convert to Px".toString());
        }
        return bVar.getDensity() * bVar.k() * w1.j.c(j5);
    }

    public static long e(long j5, androidx.compose.ui.unit.Density bVar) {
        long j9 = w1.f.f9607b;
        if (j5 == j9) {
            return r0.f.f7802c;
        }
        if (j5 == j9) {
            throw new IllegalStateException("DpSize is unspecified".toString());
        }
        float fR = bVar.r(Float.intBitsToFloat((int) (j5 >> 32)));
        if (j5 != j9) {
            return recovered.s7.KBCoroutinesJobChannel.i(fR, bVar.r(Float.intBitsToFloat((int) (j5 & 4294967295L))));
        }
        throw new IllegalStateException("DpSize is unspecified".toString());
    }

    public static void f(s0.p pVar, s0.x xVar) {
        pVar.p(xVar, 1);
    }

    public static /* synthetic */ long g(int i9) {
        if (i9 == 1) {
            return 0L;
        }
        if (i9 == 2) {
            return 1L;
        }
        if (i9 == 3) {
            return 2L;
        }
        if (i9 == 4) {
            return 3L;
        }
        if (i9 == 5) {
            return 4L;
        }
        throw null;
    }

    public static c0.g2 h(androidx.compose.runtime.ComposerImpl d0Var, androidx.compose.ui.platform.ViewConfiguration h2Var, recovered.g1.SetterLayoutNodeMerged jVar, androidx.compose.runtime.ComposerImpl d0Var2) {
        recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.G(d0Var, h2Var, jVar);
        d0Var.p();
        return new c0.g2(d0Var2);
    }

    public static String i(StringBuilder sb, int i9, char c9) {
        sb.append(i9);
        sb.append(c9);
        return sb.toString();
    }

    public static /* synthetic */ Iterator j() {
        try {
            return Arrays.asList(new t7.b()).iterator();
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static void k(int i9, int i10, int i11, int i12, int i13) {
        recovered.q4.KBComposeRuntimeAndroidX.f(i9);
        recovered.q4.KBComposeRuntimeAndroidX.f(i10);
        recovered.q4.KBComposeRuntimeAndroidX.f(i11);
        recovered.q4.KBComposeRuntimeAndroidX.f(i12);
        recovered.q4.KBComposeRuntimeAndroidX.f(i13);
    }

    public static void l(int i9, androidx.compose.runtime.internal.ComposableLambdaImpl bVar, c0.g2 g2Var, androidx.compose.runtime.ComposerImpl d0Var, int i10) {
        bVar.invoke(g2Var, d0Var, Integer.valueOf(i9));
        d0Var.U(i10);
    }

    public static /* synthetic */ void m(int i9, String str) {
        if (i9 != 0) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(recovered.v4.DiDalamnyaXLong.A(str));
        recovered.v4.DiDalamnyaXLong.i0(recovered.v4.DiDalamnyaXLong.class.getName(), nullPointerException);
        throw nullPointerException;
    }

    public static void n(long j5, StringBuilder sb, String str) {
        sb.append((Object) recovered.s0.AndroidxComposeUiGraphics.i(j5));
        sb.append(str);
    }

    public static /* synthetic */ Iterator o() {
        try {
            return Arrays.asList(new t7.a()).iterator();
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static androidx.compose.ui.Modifier p() {
        if (1.0f > 0.0d) {
            return new recovered.u.LayoutWeightImpl(true);
        }
        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
    }

    public static androidx.compose.ui.Modifier q() {
        if (1.0f > 0.0d) {
            return new recovered.u.LayoutWeightImpl(true);
        }
        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
    }
}

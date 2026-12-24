// [reconstructed] Original obfuscated name: u.j0
// [reconstructed] Recovered name: recovered.u.RowKt (confidence: Tinggi (bucket))
// [reconstructed] Evidence: string `horizontalArrangement`; `j0.a(arrangement, alignment, composer)->MeasurePolicy`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.u;

/* JADX INFO: loaded from: classes.dex */
public abstract class RowKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f8885a;

    static {
        c cVar = h.f8865a;
        f8885a = recovered.q4.KBComposeRuntimeAndroidX.u0(1, t.f8926u, 0, new y(androidx.compose.ui.Alignment_Companion.f6626x));
    }

    public static final androidx.compose.ui.layout.MeasurePolicy a(d dVar, androidx.compose.ui.Alignment_Vertical fVar, androidx.compose.runtime.Composer mVar) {
        androidx.compose.ui.layout.MeasurePolicy vVar;
        recovered.v4.DiDalamnyaXLong.m(dVar, "horizontalArrangement");
        androidx.compose.runtime.ComposerImpl d0Var = (androidx.compose.runtime.ComposerImpl) mVar;
        d0Var.U(-837807694);
        if (recovered.v4.DiDalamnyaXLong.c(dVar, h.f8865a) && recovered.v4.DiDalamnyaXLong.c(fVar, androidx.compose.ui.Alignment_Companion.f6626x)) {
            vVar = f8885a;
        } else {
            d0Var.U(511388516);
            boolean zE = d0Var.e(dVar) | d0Var.e(fVar);
            Object objA = d0Var.A();
            if (zE || objA == recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s) {
                objA = recovered.q4.KBComposeRuntimeAndroidX.u0(1, new u(1, dVar), dVar.a(), new y(fVar));
                d0Var.e0(objA);
            }
            d0Var.q(false);
            vVar = (androidx.compose.ui.layout.MeasurePolicy) objA;
        }
        d0Var.q(false);
        return vVar;
    }
}

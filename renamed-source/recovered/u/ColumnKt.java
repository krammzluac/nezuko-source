// [reconstructed] Original obfuscated name: u.v
// [reconstructed] Recovered name: recovered.u.ColumnKt (confidence: Sedang (bucket))
// [reconstructed] Evidence: `u.v.a(arrangement, composer)->MeasurePolicy`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.u;

/* JADX INFO: loaded from: classes.dex */
public abstract class ColumnKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f8930a;

    static {
        c cVar = h.f8865a;
        f8930a = recovered.q4.KBComposeRuntimeAndroidX.u0(2, t.f8925t, 0, new y());
    }

    public static final androidx.compose.ui.layout.MeasurePolicy a(f fVar, androidx.compose.runtime.Composer mVar) {
        androidx.compose.ui.layout.MeasurePolicy vVar;
        n0.e eVar = androidx.compose.ui.Alignment_Companion.z;
        androidx.compose.runtime.ComposerImpl d0Var = (androidx.compose.runtime.ComposerImpl) mVar;
        d0Var.U(1089876336);
        int i9 = 0;
        if (recovered.v4.DiDalamnyaXLong.c(fVar, h.f8866b) && recovered.v4.DiDalamnyaXLong.c(eVar, eVar)) {
            vVar = f8930a;
        } else {
            d0Var.U(511388516);
            boolean zE = d0Var.e(eVar) | d0Var.e(fVar);
            Object objA = d0Var.A();
            if (zE || objA == recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s) {
                objA = recovered.q4.KBComposeRuntimeAndroidX.u0(2, new u(i9, fVar), fVar.a(), new y());
                d0Var.e0(objA);
            }
            d0Var.q(false);
            vVar = (androidx.compose.ui.layout.MeasurePolicy) objA;
        }
        d0Var.q(false);
        return vVar;
    }
}

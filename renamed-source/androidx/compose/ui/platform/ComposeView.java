// [reconstructed] Original obfuscated name: androidx.compose.ui.platform.e1
// [reconstructed] Recovered name: androidx.compose.ui.platform.ComposeView (confidence: Tinggi)
// [reconstructed] Evidence: extends AbstractComposeView; `setContent(Function2)`, `getShouldCreateCompositionOnAttachedToWindow()`; field `composeView` NezukoMenu
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.compose.ui.platform;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public final class ComposeView extends a {
    public final androidx.compose.runtime.ParcelableSnapshotMutableState A;
    public boolean B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposeView(Activity activity) {
        super(activity, null, 0);
        recovered.v4.DiDalamnyaXLong.m(activity, "context");
        setClipChildren(false);
        setClipToPadding(false);
        i.f fVar = new i.f(3, this);
        addOnAttachStateChangeListener(fVar);
        n1 n1Var = new n1();
        recovered.a6.OkHttpHeadersComposeText.x(this).f10574a.add(n1Var);
        this.f906w = new v.o(this, fVar, n1Var, 4);
        this.A = recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.z(null, androidx.compose.runtime.StructuralEqualityPolicy.f2645a);
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }

    @Override // androidx.compose.ui.platform.a
    public final void a(androidx.compose.runtime.Composer mVar, int i9) {
        androidx.compose.runtime.ComposerImpl d0Var = (androidx.compose.runtime.ComposerImpl) mVar;
        d0Var.V(420213850);
        kotlin.jvm.functions.Function2 eVar = (kotlin.jvm.functions.Function2) this.A.getValue();
        if (eVar != null) {
            eVar.invoke(d0Var, 0);
        }
        androidx.compose.runtime.RecomposeScopeImpl u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new u.i(i9, 2, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return e1.class.getName();
    }

    @Override // androidx.compose.ui.platform.a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.B;
    }

    public final void setContent(kotlin.jvm.functions.Function2 eVar) {
        recovered.v4.DiDalamnyaXLong.m(eVar, "content");
        this.B = true;
        this.A.a(eVar);
        if (isAttachedToWindow()) {
            if (this.f905v == null && !isAttachedToWindow()) {
                throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.".toString());
            }
            c();
        }
    }
}

// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import android.R;
import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import recovered.c0.AndroidxComposeRuntimeCompositionLocalKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutableStateImpl;
import androidx.compose.runtime.StructuralEqualityPolicy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import recovered.v4.DiDalamnyaXLong;

/* JADX INFO: loaded from: classes.dex */
public final class NezukoMenu {
    public static final int $stable = 8;
    private final Activity activity;
    private e1 composeView;
    private final j1 currentState;
    private final j1 isVisibleState;
    private NezukoMenuListener listener;

    public NezukoMenu(Activity activity, NezukoMenuListener nezukoMenuListener) {
        androidx.appcompat.app.AppCompatDialog(activity, "activity");
        this.activity = activity;
        this.listener = nezukoMenuListener;
        Boolean bool = Boolean.FALSE;
        v2 v2Var = v2.f2645a;
        this.isVisibleState = e0.z(bool, v2Var);
        this.currentState = e0.z(new NezukoSettingsState(0, false, false, false, false, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 4095, null), v2Var);
        activity.runOnUiThread(new a(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(NezukoMenu nezukoMenu) {
        androidx.appcompat.app.AppCompatDialog(nezukoMenu, "this$0");
        e1 e1Var = new e1(nezukoMenu.activity);
        e1Vaandroidx.compose.foundation.BorderStrokeetContent(recovered.q4.KBComposeRuntimeAndroidX.D(new NezukoMenu$1$1$1(nezukoMenu), true, -1925833287));
        nezukoMenrecovered.u.ArrangementStartomposeView = e1Var;
        ((ViewGroup) nezukoMenu.activity.findViewById(R.id.content)).addView(nezukoMenrecovered.u.ArrangementStartomposeView, new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hide$lambda$3(NezukoMenu nezukoMenu) {
        androidx.appcompat.app.AppCompatDialog(nezukoMenu, "this$0");
        ((n2) nezukoMenu.isVisibleState).a(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$2(NezukoMenu nezukoMenu) {
        androidx.appcompat.app.AppCompatDialog(nezukoMenu, "this$0");
        ((n2) nezukoMenu.isVisibleState).a(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toggle$lambda$4(NezukoMenu nezukoMenu) {
        androidx.appcompat.app.AppCompatDialog(nezukoMenu, "this$0");
        j1 j1Var = nezukoMenu.isVisibleState;
        ((n2) j1Var).a(Boolean.valueOf(!((Boolean) ((n2) j1Var).getValue()).booleanValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateSettings$lambda$5(NezukoMenu nezukoMenu, int i9, boolean z, boolean z8, boolean z9, boolean z10, boolean z11, float f9, float f10, float f11, float f12, float f13, int i10) {
        androidx.appcompat.app.AppCompatDialog(nezukoMenu, "this$0");
        ((n2) nezukoMenrecovered.u.ArrangementStarturrentState).a(new NezukoSettingsState(i9, z, z8, z9, z10, z11, f9, f10, f11, f12, f13, i10));
    }

    public final j1 getCurrentState() {
        return this.currentState;
    }

    public final void hide() {
        this.activity.runOnUiThread(new a(this, 3));
    }

    public final boolean isVisible() {
        return ((Boolean) ((n2) this.isVisibleState).getValue()).booleanValue();
    }

    public final void show() {
        this.activity.runOnUiThread(new a(this, 0));
    }

    public final void toggle() {
        this.activity.runOnUiThread(new a(this, 1));
    }

    public final void updateSettings(final int i9, final boolean z, final boolean z8, final boolean z9, final boolean z10, final boolean z11, final float f9, final float f10, final float f11, final float f12, final float f13, final int i10) {
        this.activity.runOnUiThread(new Runnable() { // from class: com.nezukosamp.game.ui.widgets.nezukomenu.b
            @Override // java.lang.Runnable
            public final void run() {
                NezukoMenu.updateSettings$lambda$5(this.f3527s, i9, z, z8, z9, z10, z11, f9, f10, f11, f12, f13, i10);
            }
        });
    }

    public /* synthetic */ NezukoMenu(Activity activity, NezukoMenuListener nezukoMenuListener, int i9, e eVar) {
        this(activity, (i9 & 2) != 0 ? null : nezukoMenuListener);
    }
}

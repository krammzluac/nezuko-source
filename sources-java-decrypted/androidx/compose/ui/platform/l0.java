package androidx.compose.ui.platform;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l0 f1034a = new l0();

    public final void a(View view, int i9, boolean z) {
        v4.d.m(view, "view");
        view.setFocusable(i9);
        view.setDefaultFocusHighlightEnabled(z);
    }
}

package androidx.compose.ui.platform;

import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final class f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f3 f987a = new f3();

    public final void a(AndroidComposeView androidComposeView) {
        v4.d.m(androidComposeView, "ownerView");
        ViewParent parent = androidComposeView.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(androidComposeView, androidComposeView);
        }
    }
}

package androidx.compose.ui.platform;

import android.view.RenderNode;

/* JADX INFO: loaded from: classes.dex */
public final class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a2 f913a = new a2();

    public final void a(RenderNode renderNode) {
        v4.d.m(renderNode, "renderNode");
        renderNode.discardDisplayList();
    }
}

package androidx.compose.ui.platform;

import android.view.RenderNode;

/* JADX INFO: loaded from: classes.dex */
public final class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z1 f1158a = new z1();

    public final void a(RenderNode renderNode) {
        v4.d.m(renderNode, "renderNode");
        renderNode.destroyDisplayListData();
    }
}

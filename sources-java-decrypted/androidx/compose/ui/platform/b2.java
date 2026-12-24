package androidx.compose.ui.platform;

import android.view.RenderNode;

/* JADX INFO: loaded from: classes.dex */
public final class b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b2 f924a = new b2();

    public final int a(RenderNode renderNode) {
        v4.d.m(renderNode, "renderNode");
        return renderNode.getAmbientShadowColor();
    }

    public final int b(RenderNode renderNode) {
        v4.d.m(renderNode, "renderNode");
        return renderNode.getSpotShadowColor();
    }

    public final void c(RenderNode renderNode, int i9) {
        v4.d.m(renderNode, "renderNode");
        renderNode.setAmbientShadowColor(i9);
    }

    public final void d(RenderNode renderNode, int i9) {
        v4.d.m(renderNode, "renderNode");
        renderNode.setSpotShadowColor(i9);
    }
}

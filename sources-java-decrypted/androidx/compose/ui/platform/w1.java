package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class w1 implements g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RenderNode f1134a = v1.g();

    public w1(AndroidComposeView androidComposeView) {
    }

    @Override // androidx.compose.ui.platform.g1
    public final void A(boolean z) {
        this.f1134a.setClipToBounds(z);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void B(Outline outline) {
        this.f1134a.setOutline(outline);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void C(int i9) {
        this.f1134a.setSpotShadowColor(i9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final boolean D(int i9, int i10, int i11, int i12) {
        return this.f1134a.setPosition(i9, i10, i11, i12);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void E(float f9) {
        this.f1134a.setScaleX(f9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void F(float f9) {
        this.f1134a.setRotationX(f9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final boolean G() {
        return this.f1134a.setHasOverlappingRendering(true);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void H(Matrix matrix) {
        v4.d.m(matrix, "matrix");
        this.f1134a.getMatrix(matrix);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void I() {
        this.f1134a.discardDisplayList();
    }

    @Override // androidx.compose.ui.platform.g1
    public final float J() {
        return this.f1134a.getElevation();
    }

    @Override // androidx.compose.ui.platform.g1
    public final void K(d.g0 g0Var, s0.x xVar, i7.c cVar) {
        v4.d.m(g0Var, "canvasHolder");
        RenderNode renderNode = this.f1134a;
        RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
        v4.d.l(recordingCanvasBeginRecording, "renderNode.beginRecording()");
        s0.b bVar = (s0.b) g0Var.f3661t;
        Canvas canvas = bVar.f8356a;
        bVar.getClass();
        bVar.f8356a = recordingCanvasBeginRecording;
        s0.b bVar2 = (s0.b) g0Var.f3661t;
        if (xVar != null) {
            bVar2.e();
            bVar2.p(xVar, 1);
        }
        cVar.invoke(bVar2);
        if (xVar != null) {
            bVar2.a();
        }
        ((s0.b) g0Var.f3661t).r(canvas);
        renderNode.endRecording();
    }

    @Override // androidx.compose.ui.platform.g1
    public final void L(int i9) {
        this.f1134a.setAmbientShadowColor(i9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final int a() {
        return this.f1134a.getWidth();
    }

    @Override // androidx.compose.ui.platform.g1
    public final int b() {
        return this.f1134a.getHeight();
    }

    @Override // androidx.compose.ui.platform.g1
    public final float c() {
        return this.f1134a.getAlpha();
    }

    @Override // androidx.compose.ui.platform.g1
    public final void d(float f9) {
        this.f1134a.setRotationY(f9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void e(float f9) {
        this.f1134a.setPivotY(f9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void f(float f9) {
        this.f1134a.setTranslationX(f9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void g(float f9) {
        this.f1134a.setAlpha(f9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void h(float f9) {
        this.f1134a.setScaleY(f9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void i(float f9) {
        this.f1134a.setElevation(f9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void j(int i9) {
        this.f1134a.offsetLeftAndRight(i9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final int k() {
        return this.f1134a.getBottom();
    }

    @Override // androidx.compose.ui.platform.g1
    public final int l() {
        return this.f1134a.getRight();
    }

    @Override // androidx.compose.ui.platform.g1
    public final boolean m() {
        return this.f1134a.getClipToOutline();
    }

    @Override // androidx.compose.ui.platform.g1
    public final void n(int i9) {
        this.f1134a.offsetTopAndBottom(i9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final boolean o() {
        return this.f1134a.getClipToBounds();
    }

    @Override // androidx.compose.ui.platform.g1
    public final void p() {
        if (Build.VERSION.SDK_INT >= 31) {
            x1.f1138a.a(this.f1134a, null);
        }
    }

    @Override // androidx.compose.ui.platform.g1
    public final void q(Canvas canvas) {
        canvas.drawRenderNode(this.f1134a);
    }

    @Override // androidx.compose.ui.platform.g1
    public final int r() {
        return this.f1134a.getTop();
    }

    @Override // androidx.compose.ui.platform.g1
    public final int s() {
        return this.f1134a.getLeft();
    }

    @Override // androidx.compose.ui.platform.g1
    public final void t(boolean z) {
        this.f1134a.setClipToOutline(z);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void u(int i9) {
        boolean zB = s0.z.b(i9, 1);
        RenderNode renderNode = this.f1134a;
        if (zB) {
            renderNode.setUseCompositingLayer(true, null);
            renderNode.setHasOverlappingRendering(true);
        } else if (s0.z.b(i9, 2)) {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // androidx.compose.ui.platform.g1
    public final void v(float f9) {
        this.f1134a.setRotationZ(f9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void w(float f9) {
        this.f1134a.setPivotX(f9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void x(float f9) {
        this.f1134a.setTranslationY(f9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void y(float f9) {
        this.f1134a.setCameraDistance(f9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final boolean z() {
        return this.f1134a.hasDisplayList();
    }
}

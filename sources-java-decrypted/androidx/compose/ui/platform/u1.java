package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;

/* JADX INFO: loaded from: classes.dex */
public final class u1 implements g1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f1120g = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RenderNode f1121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1126f;

    public u1(AndroidComposeView androidComposeView) {
        RenderNode renderNodeCreate = RenderNode.create("Compose", androidComposeView);
        v4.d.l(renderNodeCreate, "create(\"Compose\", ownerView)");
        this.f1121a = renderNodeCreate;
        if (f1120g) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 28) {
                b2 b2Var = b2.f924a;
                b2Var.c(renderNodeCreate, b2Var.a(renderNodeCreate));
                b2Var.d(renderNodeCreate, b2Var.b(renderNodeCreate));
            }
            if (i9 >= 24) {
                a2.f913a.a(renderNodeCreate);
            } else {
                z1.f1158a.a(renderNodeCreate);
            }
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
            f1120g = false;
        }
    }

    @Override // androidx.compose.ui.platform.g1
    public final void A(boolean z) {
        this.f1126f = z;
        this.f1121a.setClipToBounds(z);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void B(Outline outline) {
        this.f1121a.setOutline(outline);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void C(int i9) {
        if (Build.VERSION.SDK_INT >= 28) {
            b2.f924a.d(this.f1121a, i9);
        }
    }

    @Override // androidx.compose.ui.platform.g1
    public final boolean D(int i9, int i10, int i11, int i12) {
        this.f1122b = i9;
        this.f1123c = i10;
        this.f1124d = i11;
        this.f1125e = i12;
        return this.f1121a.setLeftTopRightBottom(i9, i10, i11, i12);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void E(float f9) {
        this.f1121a.setScaleX(f9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void F(float f9) {
        this.f1121a.setRotationX(f9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final boolean G() {
        return this.f1121a.setHasOverlappingRendering(true);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void H(Matrix matrix) {
        v4.d.m(matrix, "matrix");
        this.f1121a.getMatrix(matrix);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void I() {
        int i9 = Build.VERSION.SDK_INT;
        RenderNode renderNode = this.f1121a;
        if (i9 >= 24) {
            a2.f913a.a(renderNode);
        } else {
            z1.f1158a.a(renderNode);
        }
    }

    @Override // androidx.compose.ui.platform.g1
    public final float J() {
        return this.f1121a.getElevation();
    }

    @Override // androidx.compose.ui.platform.g1
    public final void K(d.g0 g0Var, s0.x xVar, i7.c cVar) {
        v4.d.m(g0Var, "canvasHolder");
        int iA = a();
        int iB = b();
        RenderNode renderNode = this.f1121a;
        DisplayListCanvas displayListCanvasStart = renderNode.start(iA, iB);
        v4.d.l(displayListCanvasStart, "renderNode.start(width, height)");
        Canvas canvasQ = g0Var.v().q();
        g0Var.v().r((Canvas) displayListCanvasStart);
        s0.b bVarV = g0Var.v();
        if (xVar != null) {
            bVarV.e();
            r.y1.f(bVarV, xVar);
        }
        cVar.invoke(bVarV);
        if (xVar != null) {
            bVarV.a();
        }
        g0Var.v().r(canvasQ);
        renderNode.end(displayListCanvasStart);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void L(int i9) {
        if (Build.VERSION.SDK_INT >= 28) {
            b2.f924a.c(this.f1121a, i9);
        }
    }

    @Override // androidx.compose.ui.platform.g1
    public final int a() {
        return this.f1124d - this.f1122b;
    }

    @Override // androidx.compose.ui.platform.g1
    public final int b() {
        return this.f1125e - this.f1123c;
    }

    @Override // androidx.compose.ui.platform.g1
    public final float c() {
        return this.f1121a.getAlpha();
    }

    @Override // androidx.compose.ui.platform.g1
    public final void d(float f9) {
        this.f1121a.setRotationY(f9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void e(float f9) {
        this.f1121a.setPivotY(f9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void f(float f9) {
        this.f1121a.setTranslationX(f9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void g(float f9) {
        this.f1121a.setAlpha(f9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void h(float f9) {
        this.f1121a.setScaleY(f9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void i(float f9) {
        this.f1121a.setElevation(f9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void j(int i9) {
        this.f1122b += i9;
        this.f1124d += i9;
        this.f1121a.offsetLeftAndRight(i9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final int k() {
        return this.f1125e;
    }

    @Override // androidx.compose.ui.platform.g1
    public final int l() {
        return this.f1124d;
    }

    @Override // androidx.compose.ui.platform.g1
    public final boolean m() {
        return this.f1121a.getClipToOutline();
    }

    @Override // androidx.compose.ui.platform.g1
    public final void n(int i9) {
        this.f1123c += i9;
        this.f1125e += i9;
        this.f1121a.offsetTopAndBottom(i9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final boolean o() {
        return this.f1126f;
    }

    @Override // androidx.compose.ui.platform.g1
    public final void p() {
    }

    @Override // androidx.compose.ui.platform.g1
    public final void q(Canvas canvas) {
        ((DisplayListCanvas) canvas).drawRenderNode(this.f1121a);
    }

    @Override // androidx.compose.ui.platform.g1
    public final int r() {
        return this.f1123c;
    }

    @Override // androidx.compose.ui.platform.g1
    public final int s() {
        return this.f1122b;
    }

    @Override // androidx.compose.ui.platform.g1
    public final void t(boolean z) {
        this.f1121a.setClipToOutline(z);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void u(int i9) {
        boolean zB = s0.z.b(i9, 1);
        RenderNode renderNode = this.f1121a;
        if (zB) {
            renderNode.setLayerType(2);
        } else {
            boolean zB2 = s0.z.b(i9, 2);
            renderNode.setLayerType(0);
            if (zB2) {
                renderNode.setHasOverlappingRendering(false);
                return;
            }
        }
        renderNode.setHasOverlappingRendering(true);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void v(float f9) {
        this.f1121a.setRotation(f9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void w(float f9) {
        this.f1121a.setPivotX(f9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void x(float f9) {
        this.f1121a.setTranslationY(f9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final void y(float f9) {
        this.f1121a.setCameraDistance(-f9);
    }

    @Override // androidx.compose.ui.platform.g1
    public final boolean z() {
        return this.f1121a.isValid();
    }
}

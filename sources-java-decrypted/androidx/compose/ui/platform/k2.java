package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class k2 extends View implements g1.g1 {
    public static final i2 G = new i2();
    public static Method H;
    public static Field I;
    public static boolean J;
    public static boolean K;
    public boolean A;
    public final d.g0 B;
    public final r1 C;
    public long D;
    public boolean E;
    public final long F;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AndroidComposeView f1027s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final k1 f1028t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public i7.c f1029u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public i7.a f1030v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final t1 f1031w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1032x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Rect f1033y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(AndroidComposeView androidComposeView, k1 k1Var, i7.c cVar, r.j0 j0Var) {
        super(androidComposeView.getContext());
        v4.d.m(cVar, "drawBlock");
        this.f1027s = androidComposeView;
        this.f1028t = k1Var;
        this.f1029u = cVar;
        this.f1030v = j0Var;
        this.f1031w = new t1(androidComposeView.getDensity());
        this.B = new d.g0(9, (a2.a) null);
        this.C = new r1(c1.f933v);
        this.D = s0.j0.f8386b;
        this.E = true;
        setWillNotDraw(false);
        k1Var.addView(this);
        this.F = View.generateViewId();
    }

    private final s0.x getManualClipPath() {
        if (getClipToOutline()) {
            t1 t1Var = this.f1031w;
            if (!(!t1Var.f1106i)) {
                t1Var.e();
                return t1Var.f1104g;
            }
        }
        return null;
    }

    private final void setInvalidated(boolean z) {
        if (z != this.z) {
            this.z = z;
            this.f1027s.t(this, z);
        }
    }

    @Override // g1.g1
    public final void a(float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, long j5, s0.d0 d0Var, boolean z, long j9, long j10, int i9, w1.i iVar, w1.b bVar) {
        i7.a aVar;
        v4.d.m(d0Var, "shape");
        v4.d.m(iVar, "layoutDirection");
        v4.d.m(bVar, "density");
        this.D = j5;
        setScaleX(f9);
        setScaleY(f10);
        setAlpha(f11);
        setTranslationX(f12);
        setTranslationY(f13);
        setElevation(f14);
        setRotation(f17);
        setRotationX(f15);
        setRotationY(f16);
        long j11 = this.D;
        int i10 = s0.j0.f8387c;
        setPivotX(Float.intBitsToFloat((int) (j11 >> 32)) * getWidth());
        setPivotY(Float.intBitsToFloat((int) (this.D & 4294967295L)) * getHeight());
        setCameraDistancePx(f18);
        r.l0 l0Var = s0.z.f8414a;
        boolean z8 = false;
        this.f1032x = z && d0Var == l0Var;
        k();
        boolean z9 = getManualClipPath() != null;
        setClipToOutline(z && d0Var != l0Var);
        boolean zD = this.f1031w.d(d0Var, getAlpha(), getClipToOutline(), getElevation(), iVar, bVar);
        setOutlineProvider(this.f1031w.b() != null ? G : null);
        boolean z10 = getManualClipPath() != null;
        if (z9 != z10 || (z10 && zD)) {
            invalidate();
        }
        if (!this.A && getElevation() > 0.0f && (aVar = this.f1030v) != null) {
            aVar.invoke();
        }
        this.C.c();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 28) {
            n2 n2Var = n2.f1052a;
            n2Var.a(this, androidx.compose.ui.graphics.a.l(j9));
            n2Var.b(this, androidx.compose.ui.graphics.a.l(j10));
        }
        if (i11 >= 31) {
            o2.f1060a.a(this, null);
        }
        if (!s0.z.b(i9, 1)) {
            boolean zB = s0.z.b(i9, 2);
            setLayerType(0, null);
            if (!zB) {
            }
            this.E = z8;
        }
        setLayerType(2, null);
        z8 = true;
        this.E = z8;
    }

    @Override // g1.g1
    public final void b(r.j0 j0Var, i7.c cVar) {
        v4.d.m(cVar, "drawBlock");
        if (Build.VERSION.SDK_INT >= 23 || K) {
            this.f1028t.addView(this);
        } else {
            setVisibility(0);
        }
        this.f1032x = false;
        this.A = false;
        this.D = s0.j0.f8386b;
        this.f1029u = cVar;
        this.f1030v = j0Var;
    }

    @Override // g1.g1
    public final void c() {
        setInvalidated(false);
        AndroidComposeView androidComposeView = this.f1027s;
        androidComposeView.L = true;
        this.f1029u = null;
        this.f1030v = null;
        boolean zA = androidComposeView.A(this);
        if (Build.VERSION.SDK_INT >= 23 || K || !zA) {
            this.f1028t.removeViewInLayout(this);
        } else {
            setVisibility(8);
        }
    }

    @Override // g1.g1
    public final void d(s0.p pVar) {
        v4.d.m(pVar, "canvas");
        boolean z = getElevation() > 0.0f;
        this.A = z;
        if (z) {
            pVar.m();
        }
        this.f1028t.a(pVar, this, getDrawingTime());
        if (this.A) {
            pVar.g();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        v4.d.m(canvas, "canvas");
        boolean z = false;
        setInvalidated(false);
        d.g0 g0Var = this.B;
        Object obj = g0Var.f3661t;
        Canvas canvas2 = ((s0.b) obj).f8356a;
        s0.b bVar = (s0.b) obj;
        bVar.getClass();
        bVar.f8356a = canvas;
        s0.b bVar2 = (s0.b) g0Var.f3661t;
        if (getManualClipPath() != null || !canvas.isHardwareAccelerated()) {
            bVar2.e();
            this.f1031w.a(bVar2);
            z = true;
        }
        i7.c cVar = this.f1029u;
        if (cVar != null) {
            cVar.invoke(bVar2);
        }
        if (z) {
            bVar2.a();
        }
        ((s0.b) g0Var.f3661t).r(canvas2);
    }

    @Override // g1.g1
    public final void e(long j5) {
        int i9 = w1.g.f9610c;
        int i10 = (int) (j5 >> 32);
        int left = getLeft();
        r1 r1Var = this.C;
        if (i10 != left) {
            offsetLeftAndRight(i10 - getLeft());
            r1Var.c();
        }
        int i11 = (int) (j5 & 4294967295L);
        if (i11 != getTop()) {
            offsetTopAndBottom(i11 - getTop());
            r1Var.c();
        }
    }

    @Override // g1.g1
    public final void f() {
        if (!this.z || K) {
            return;
        }
        setInvalidated(false);
        n1.b(this);
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // g1.g1
    public final void g(r0.b bVar, boolean z) {
        r1 r1Var = this.C;
        if (!z) {
            s0.z.e(r1Var.b(this), bVar);
            return;
        }
        float[] fArrA = r1Var.a(this);
        if (fArrA != null) {
            s0.z.e(fArrA, bVar);
            return;
        }
        bVar.f7779a = 0.0f;
        bVar.f7780b = 0.0f;
        bVar.f7781c = 0.0f;
        bVar.f7782d = 0.0f;
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    public final k1 getContainer() {
        return this.f1028t;
    }

    public long getLayerId() {
        return this.F;
    }

    public final AndroidComposeView getOwnerView() {
        return this.f1027s;
    }

    public long getOwnerViewId() {
        if (Build.VERSION.SDK_INT >= 29) {
            return j2.a(this.f1027s);
        }
        return -1L;
    }

    @Override // g1.g1
    public final void h(long j5) {
        int i9 = (int) (j5 >> 32);
        int i10 = (int) (j5 & 4294967295L);
        if (i9 == getWidth() && i10 == getHeight()) {
            return;
        }
        long j9 = this.D;
        int i11 = s0.j0.f8387c;
        float f9 = i9;
        setPivotX(Float.intBitsToFloat((int) (j9 >> 32)) * f9);
        float f10 = i10;
        setPivotY(Float.intBitsToFloat((int) (4294967295L & this.D)) * f10);
        long jI = s7.z.i(f9, f10);
        t1 t1Var = this.f1031w;
        if (!r0.f.a(t1Var.f1101d, jI)) {
            t1Var.f1101d = jI;
            t1Var.f1105h = true;
        }
        setOutlineProvider(t1Var.b() != null ? G : null);
        layout(getLeft(), getTop(), getLeft() + i9, getTop() + i10);
        k();
        this.C.c();
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.E;
    }

    @Override // g1.g1
    public final long i(boolean z, long j5) {
        r1 r1Var = this.C;
        if (!z) {
            return s0.z.d(r1Var.b(this), j5);
        }
        float[] fArrA = r1Var.a(this);
        if (fArrA != null) {
            return s0.z.d(fArrA, j5);
        }
        int i9 = r0.c.f7786e;
        return r0.c.f7784c;
    }

    @Override // android.view.View, g1.g1
    public final void invalidate() {
        if (this.z) {
            return;
        }
        setInvalidated(true);
        super.invalidate();
        this.f1027s.invalidate();
    }

    @Override // g1.g1
    public final boolean j(long j5) {
        float fC = r0.c.c(j5);
        float fD = r0.c.d(j5);
        if (this.f1032x) {
            return 0.0f <= fC && fC < ((float) getWidth()) && 0.0f <= fD && fD < ((float) getHeight());
        }
        if (getClipToOutline()) {
            return this.f1031w.c(j5);
        }
        return true;
    }

    public final void k() {
        Rect rect;
        if (this.f1032x) {
            Rect rect2 = this.f1033y;
            if (rect2 == null) {
                this.f1033y = new Rect(0, 0, getWidth(), getHeight());
            } else {
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.f1033y;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
    }

    public final void setCameraDistancePx(float f9) {
        setCameraDistance(f9 * getResources().getDisplayMetrics().densityDpi);
    }
}

package androidx.recyclerview.widget;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class q extends o0 implements u0 {
    public static final int[] C = {R.attr.state_pressed};
    public static final int[] D = new int[0];
    public int A;
    public final m B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StateListDrawable f1849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Drawable f1850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final StateListDrawable f1853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f1854h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1855i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1856j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1857k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1858l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f1859m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1860n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1861o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f1862p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RecyclerView f1865s;
    public final ValueAnimator z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1863q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1864r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1866t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1867u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1868v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1869w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int[] f1870x = new int[2];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int[] f1871y = new int[2];

    public q(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i9, int i10, int i11) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.z = valueAnimatorOfFloat;
        this.A = 0;
        m mVar = new m(0, this);
        this.B = mVar;
        n nVar = new n(this);
        this.f1849c = stateListDrawable;
        this.f1850d = drawable;
        this.f1853g = stateListDrawable2;
        this.f1854h = drawable2;
        this.f1851e = Math.max(i9, stateListDrawable.getIntrinsicWidth());
        this.f1852f = Math.max(i9, drawable.getIntrinsicWidth());
        this.f1855i = Math.max(i9, stateListDrawable2.getIntrinsicWidth());
        this.f1856j = Math.max(i9, drawable2.getIntrinsicWidth());
        this.f1847a = i10;
        this.f1848b = i11;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new o(this));
        valueAnimatorOfFloat.addUpdateListener(new p(this));
        RecyclerView recyclerView2 = this.f1865s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            r0 r0Var = recyclerView2.E;
            if (r0Var != null) {
                r0Var.c("Cannot remove item decoration during a scroll  or layout");
            }
            ArrayList arrayList = recyclerView2.F;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                recyclerView2.setWillNotDraw(recyclerView2.getOverScrollMode() == 2);
            }
            recyclerView2.O();
            recyclerView2.requestLayout();
            RecyclerView recyclerView3 = this.f1865s;
            recyclerView3.G.remove(this);
            if (recyclerView3.H == this) {
                recyclerView3.H = null;
            }
            ArrayList arrayList2 = this.f1865s.f1663y0;
            if (arrayList2 != null) {
                arrayList2.remove(nVar);
            }
            this.f1865s.removeCallbacks(mVar);
        }
        this.f1865s = recyclerView;
        if (recyclerView != null) {
            recyclerView.g(this);
            this.f1865s.G.add(this);
            this.f1865s.h(nVar);
        }
    }

    public static int f(float f9, float f10, int[] iArr, int i9, int i10, int i11) {
        int i12 = iArr[1] - iArr[0];
        if (i12 == 0) {
            return 0;
        }
        int i13 = i9 - i11;
        int i14 = (int) (((f10 - f9) / i12) * i13);
        int i15 = i10 + i14;
        if (i15 >= i13 || i15 < 0) {
            return 0;
        }
        return i14;
    }

    @Override // androidx.recyclerview.widget.o0
    public final void c(Canvas canvas, RecyclerView recyclerView) {
        int i9;
        if (this.f1863q != this.f1865s.getWidth() || this.f1864r != this.f1865s.getHeight()) {
            this.f1863q = this.f1865s.getWidth();
            this.f1864r = this.f1865s.getHeight();
            g(0);
            return;
        }
        if (this.A != 0) {
            if (this.f1866t) {
                int i10 = this.f1863q;
                int i11 = this.f1851e;
                int i12 = i10 - i11;
                int i13 = this.f1858l;
                int i14 = this.f1857k;
                int i15 = i13 - (i14 / 2);
                StateListDrawable stateListDrawable = this.f1849c;
                stateListDrawable.setBounds(0, 0, i11, i14);
                int i16 = this.f1864r;
                int i17 = this.f1852f;
                Drawable drawable = this.f1850d;
                drawable.setBounds(0, 0, i17, i16);
                RecyclerView recyclerView2 = this.f1865s;
                WeakHashMap weakHashMap = r2.y0.f7923a;
                if (r2.i0.d(recyclerView2) == 1) {
                    drawable.draw(canvas);
                    canvas.translate(i11, i15);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(1.0f, 1.0f);
                    i9 = -i11;
                } else {
                    canvas.translate(i12, 0.0f);
                    drawable.draw(canvas);
                    canvas.translate(0.0f, i15);
                    stateListDrawable.draw(canvas);
                    i9 = -i12;
                }
                canvas.translate(i9, -i15);
            }
            if (this.f1867u) {
                int i18 = this.f1864r;
                int i19 = this.f1855i;
                int i20 = i18 - i19;
                int i21 = this.f1861o;
                int i22 = this.f1860n;
                int i23 = i21 - (i22 / 2);
                StateListDrawable stateListDrawable2 = this.f1853g;
                stateListDrawable2.setBounds(0, 0, i22, i19);
                int i24 = this.f1863q;
                int i25 = this.f1856j;
                Drawable drawable2 = this.f1854h;
                drawable2.setBounds(0, 0, i24, i25);
                canvas.translate(0.0f, i20);
                drawable2.draw(canvas);
                canvas.translate(i23, 0.0f);
                stateListDrawable2.draw(canvas);
                canvas.translate(-i23, -i20);
            }
        }
    }

    public final boolean d(float f9, float f10) {
        if (f10 >= this.f1864r - this.f1855i) {
            int i9 = this.f1861o;
            int i10 = this.f1860n;
            if (f9 >= i9 - (i10 / 2) && f9 <= (i10 / 2) + i9) {
                return true;
            }
        }
        return false;
    }

    public final boolean e(float f9, float f10) {
        RecyclerView recyclerView = this.f1865s;
        WeakHashMap weakHashMap = r2.y0.f7923a;
        boolean z = r2.i0.d(recyclerView) == 1;
        int i9 = this.f1851e;
        if (z) {
            if (f9 > i9 / 2) {
                return false;
            }
        } else if (f9 < this.f1863q - i9) {
            return false;
        }
        int i10 = this.f1858l;
        int i11 = this.f1857k / 2;
        return f10 >= ((float) (i10 - i11)) && f10 <= ((float) (i11 + i10));
    }

    public final void g(int i9) {
        RecyclerView recyclerView;
        int i10;
        m mVar = this.B;
        StateListDrawable stateListDrawable = this.f1849c;
        if (i9 == 2 && this.f1868v != 2) {
            stateListDrawable.setState(C);
            this.f1865s.removeCallbacks(mVar);
        }
        if (i9 == 0) {
            this.f1865s.invalidate();
        } else {
            h();
        }
        if (this.f1868v != 2 || i9 == 2) {
            if (i9 == 1) {
                this.f1865s.removeCallbacks(mVar);
                recyclerView = this.f1865s;
                i10 = 1500;
            }
            this.f1868v = i9;
        }
        stateListDrawable.setState(D);
        this.f1865s.removeCallbacks(mVar);
        recyclerView = this.f1865s;
        i10 = 1200;
        recyclerView.postDelayed(mVar, i10);
        this.f1868v = i9;
    }

    public final void h() {
        int i9 = this.A;
        ValueAnimator valueAnimator = this.z;
        if (i9 != 0) {
            if (i9 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.A = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }
}

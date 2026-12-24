package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1679a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RecyclerView f1680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r0 f1681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f1684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c1 f1685g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1686h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearInterpolator f1687i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DecelerateInterpolator f1688j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PointF f1689k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DisplayMetrics f1690l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1691m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f1692n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1693o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1694p;

    public a0(Context context) {
        c1 c1Var = new c1();
        c1Var.f1713d = -1;
        c1Var.f1715f = false;
        c1Var.f1716g = 0;
        c1Var.f1710a = 0;
        c1Var.f1711b = 0;
        c1Var.f1712c = Integer.MIN_VALUE;
        c1Var.f1714e = null;
        this.f1685g = c1Var;
        this.f1687i = new LinearInterpolator();
        this.f1688j = new DecelerateInterpolator();
        this.f1691m = false;
        this.f1693o = 0;
        this.f1694p = 0;
        this.f1690l = context.getResources().getDisplayMetrics();
    }

    public static int a(int i9, int i10, int i11, int i12, int i13) {
        if (i13 == -1) {
            return i11 - i9;
        }
        if (i13 != 0) {
            if (i13 == 1) {
                return i12 - i10;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i14 = i11 - i9;
        if (i14 > 0) {
            return i14;
        }
        int i15 = i12 - i10;
        if (i15 < 0) {
            return i15;
        }
        return 0;
    }

    public int b(View view, int i9) {
        r0 r0Var = this.f1681c;
        if (r0Var == null || !r0Var.d()) {
            return 0;
        }
        s0 s0Var = (s0) view.getLayoutParams();
        return a((view.getLeft() - ((s0) view.getLayoutParams()).f1906b.left) - ((ViewGroup.MarginLayoutParams) s0Var).leftMargin, view.getRight() + ((s0) view.getLayoutParams()).f1906b.right + ((ViewGroup.MarginLayoutParams) s0Var).rightMargin, r0Var.C(), r0Var.f1898n - r0Var.D(), i9);
    }

    public float c(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int d(int i9) {
        float fAbs = Math.abs(i9);
        if (!this.f1691m) {
            this.f1692n = c(this.f1690l);
            this.f1691m = true;
        }
        return (int) Math.ceil(fAbs * this.f1692n);
    }

    public PointF e(int i9) {
        Object obj = this.f1681c;
        if (obj instanceof d1) {
            return ((d1) obj).a(i9);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + d1.class.getCanonicalName());
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0101  */
    public final void f(int i9, int i10) {
        PointF pointFE;
        RecyclerView recyclerView = this.f1680b;
        if (this.f1679a == -1 || recyclerView == null) {
            h();
        }
        if (this.f1682d && this.f1684f == null && this.f1681c != null && (pointFE = e(this.f1679a)) != null) {
            float f9 = pointFE.x;
            if (f9 != 0.0f || pointFE.y != 0.0f) {
                recyclerView.a0((int) Math.signum(f9), (int) Math.signum(pointFE.y), null);
            }
        }
        this.f1682d = false;
        View view = this.f1684f;
        c1 c1Var = this.f1685g;
        if (view != null) {
            this.f1680b.getClass();
            h1 h1VarI = RecyclerView.I(view);
            if ((h1VarI != null ? h1VarI.getLayoutPosition() : -1) == this.f1679a) {
                g(this.f1684f, recyclerView.f1659w0, c1Var);
                c1Var.a(recyclerView);
                h();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f1684f = null;
            }
        }
        if (this.f1683e) {
            e1 e1Var = recyclerView.f1659w0;
            if (this.f1680b.E.v() == 0) {
                h();
            } else {
                int i11 = this.f1693o;
                int i12 = i11 - i9;
                if (i11 * i12 <= 0) {
                    i12 = 0;
                }
                this.f1693o = i12;
                int i13 = this.f1694p;
                int i14 = i13 - i10;
                if (i13 * i14 <= 0) {
                    i14 = 0;
                }
                this.f1694p = i14;
                if (i12 == 0 && i14 == 0) {
                    PointF pointFE2 = e(this.f1679a);
                    if (pointFE2 != null) {
                        float f10 = pointFE2.x;
                        if (f10 == 0.0f && pointFE2.y == 0.0f) {
                            c1Var.f1713d = this.f1679a;
                            h();
                        } else {
                            float f11 = pointFE2.y;
                            float fSqrt = (float) Math.sqrt((f11 * f11) + (f10 * f10));
                            float f12 = pointFE2.x / fSqrt;
                            pointFE2.x = f12;
                            float f13 = pointFE2.y / fSqrt;
                            pointFE2.y = f13;
                            this.f1689k = pointFE2;
                            this.f1693o = (int) (f12 * 10000.0f);
                            this.f1694p = (int) (f13 * 10000.0f);
                            int iD = d(10000);
                            int i15 = (int) (this.f1693o * 1.2f);
                            int i16 = (int) (this.f1694p * 1.2f);
                            LinearInterpolator linearInterpolator = this.f1687i;
                            c1Var.f1710a = i15;
                            c1Var.f1711b = i16;
                            c1Var.f1712c = (int) (iD * 1.2f);
                            c1Var.f1714e = linearInterpolator;
                            c1Var.f1715f = true;
                        }
                    } else {
                        c1Var.f1713d = this.f1679a;
                        h();
                    }
                }
            }
            boolean z = c1Var.f1713d >= 0;
            c1Var.a(recyclerView);
            if (z && this.f1683e) {
                this.f1682d = true;
                recyclerView.f1653t0.a();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    /* JADX WARN: Code duplicated, block: B:18:0x0029  */
    public void g(View view, e1 e1Var, c1 c1Var) {
        int i9;
        PointF pointF = this.f1689k;
        int i10 = -1;
        int iA = 0;
        if (pointF != null) {
            float f9 = pointF.x;
            if (f9 == 0.0f) {
                i9 = 0;
            } else {
                i9 = f9 > 0.0f ? 1 : -1;
            }
        } else {
            i9 = 0;
        }
        int iB = b(view, i9);
        PointF pointF2 = this.f1689k;
        if (pointF2 != null) {
            float f10 = pointF2.y;
            if (f10 == 0.0f) {
                i10 = 0;
            } else if (f10 > 0.0f) {
                i10 = 1;
            }
        } else {
            i10 = 0;
        }
        r0 r0Var = this.f1681c;
        if (r0Var != null && r0Var.e()) {
            s0 s0Var = (s0) view.getLayoutParams();
            iA = a((view.getTop() - ((s0) view.getLayoutParams()).f1906b.top) - ((ViewGroup.MarginLayoutParams) s0Var).topMargin, view.getBottom() + ((s0) view.getLayoutParams()).f1906b.bottom + ((ViewGroup.MarginLayoutParams) s0Var).bottomMargin, r0Var.E(), r0Var.f1899o - r0Var.B(), i10);
        }
        int iCeil = (int) Math.ceil(((double) d((int) Math.sqrt((iA * iA) + (iB * iB)))) / 0.3356d);
        if (iCeil > 0) {
            DecelerateInterpolator decelerateInterpolator = this.f1688j;
            c1Var.f1710a = -iB;
            c1Var.f1711b = -iA;
            c1Var.f1712c = iCeil;
            c1Var.f1714e = decelerateInterpolator;
            c1Var.f1715f = true;
        }
    }

    public final void h() {
        if (this.f1683e) {
            this.f1683e = false;
            this.f1694p = 0;
            this.f1693o = 0;
            this.f1689k = null;
            this.f1680b.f1659w0.f1729a = -1;
            this.f1684f = null;
            this.f1679a = -1;
            this.f1682d = false;
            r0 r0Var = this.f1681c;
            if (r0Var.f1889e == this) {
                r0Var.f1889e = null;
            }
            this.f1681c = null;
            this.f1680b = null;
        }
    }
}

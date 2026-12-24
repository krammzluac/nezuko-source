package androidx.recyclerview.widget;

import android.os.Build;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class g1 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1756s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1757t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public OverScroller f1758u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Interpolator f1759v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1760w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1761x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1762y;

    public g1(RecyclerView recyclerView) {
        this.f1762y = recyclerView;
        z2.d dVar = RecyclerView.R0;
        this.f1759v = dVar;
        this.f1760w = false;
        this.f1761x = false;
        this.f1758u = new OverScroller(recyclerView.getContext(), dVar);
    }

    public final void a() {
        if (this.f1760w) {
            this.f1761x = true;
            return;
        }
        RecyclerView recyclerView = this.f1762y;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = r2.y0.f7923a;
        r2.h0.m(recyclerView, this);
    }

    public final void b(int i9, int i10, int i11, Interpolator interpolator) {
        int iRound;
        RecyclerView recyclerView = this.f1762y;
        if (i11 == Integer.MIN_VALUE) {
            int iAbs = Math.abs(i9);
            int iAbs2 = Math.abs(i10);
            boolean z = iAbs > iAbs2;
            int iSqrt = (int) Math.sqrt(0);
            int iSqrt2 = (int) Math.sqrt((i10 * i10) + (i9 * i9));
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            int i12 = width / 2;
            float f9 = width;
            float f10 = i12;
            float fSin = (((float) Math.sin((Math.min(1.0f, (iSqrt2 * 1.0f) / f9) - 0.5f) * 0.47123894f)) * f10) + f10;
            if (iSqrt > 0) {
                iRound = Math.round(Math.abs(fSin / iSqrt) * 1000.0f) * 4;
            } else {
                if (!z) {
                    iAbs = iAbs2;
                }
                iRound = (int) (((iAbs / f9) + 1.0f) * 300.0f);
            }
            i11 = Math.min(iRound, 2000);
        }
        int i13 = i11;
        if (interpolator == null) {
            interpolator = RecyclerView.R0;
        }
        if (this.f1759v != interpolator) {
            this.f1759v = interpolator;
            this.f1758u = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.f1757t = 0;
        this.f1756s = 0;
        recyclerView.setScrollState(2);
        this.f1758u.startScroll(0, 0, i9, i10, i13);
        if (Build.VERSION.SDK_INT < 23) {
            this.f1758u.computeScrollOffset();
        }
        a();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        RecyclerView recyclerView = this.f1762y;
        if (recyclerView.E == null) {
            recyclerView.removeCallbacks(this);
            this.f1758u.abortAnimation();
            return;
        }
        this.f1761x = false;
        this.f1760w = true;
        recyclerView.m();
        OverScroller overScroller = this.f1758u;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i14 = currX - this.f1756s;
            int i15 = currY - this.f1757t;
            this.f1756s = currX;
            this.f1757t = currY;
            int[] iArr = recyclerView.I0;
            iArr[0] = 0;
            iArr[1] = 0;
            boolean zR = recyclerView.r(i14, i15, 1, iArr, null);
            int[] iArr2 = recyclerView.I0;
            if (zR) {
                i14 -= iArr2[0];
                i15 -= iArr2[1];
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.l(i14, i15);
            }
            if (recyclerView.D != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
                recyclerView.a0(i14, i15, iArr2);
                int i16 = iArr2[0];
                int i17 = iArr2[1];
                int i18 = i14 - i16;
                int i19 = i15 - i17;
                a0 a0Var = recyclerView.E.f1889e;
                if (a0Var != null && !a0Var.f1682d && a0Var.f1683e) {
                    int iB = recyclerView.f1659w0.b();
                    if (iB == 0) {
                        a0Var.h();
                    } else {
                        if (a0Var.f1679a >= iB) {
                            a0Var.f1679a = iB - 1;
                        }
                        a0Var.f(i16, i17);
                    }
                }
                i12 = i16;
                i9 = i18;
                i10 = i19;
                i11 = i17;
            } else {
                i9 = i14;
                i10 = i15;
                i11 = 0;
                i12 = 0;
            }
            if (!recyclerView.F.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr3 = recyclerView.I0;
            iArr3[0] = 0;
            iArr3[1] = 0;
            int i20 = i11;
            recyclerView.s(i12, i11, i9, i10, null, 1, iArr3);
            int i21 = i9 - iArr2[0];
            int i22 = i10 - iArr2[1];
            if (i12 != 0 || i20 != 0) {
                recyclerView.t(i12, i20);
            }
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i21 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i22 != 0));
            a0 a0Var2 = recyclerView.E.f1889e;
            if ((a0Var2 == null || !a0Var2.f1682d) && z) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    if (i21 < 0) {
                        i13 = -currVelocity;
                    } else {
                        i13 = i21 > 0 ? currVelocity : 0;
                    }
                    if (i22 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i22 <= 0) {
                        currVelocity = 0;
                    }
                    if (i13 < 0) {
                        recyclerView.v();
                        if (recyclerView.f1632a0.isFinished()) {
                            recyclerView.f1632a0.onAbsorb(-i13);
                        }
                    } else if (i13 > 0) {
                        recyclerView.w();
                        if (recyclerView.f1634c0.isFinished()) {
                            recyclerView.f1634c0.onAbsorb(i13);
                        }
                    }
                    if (currVelocity < 0) {
                        recyclerView.x();
                        if (recyclerView.f1633b0.isFinished()) {
                            recyclerView.f1633b0.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        recyclerView.u();
                        if (recyclerView.f1635d0.isFinished()) {
                            recyclerView.f1635d0.onAbsorb(currVelocity);
                        }
                    }
                    if (i13 != 0 || currVelocity != 0) {
                        WeakHashMap weakHashMap = r2.y0.f7923a;
                        r2.h0.k(recyclerView);
                    }
                }
                if (RecyclerView.P0) {
                    r rVar = recyclerView.f1657v0;
                    int[] iArr4 = rVar.f1884d;
                    if (iArr4 != null) {
                        Arrays.fill(iArr4, -1);
                    }
                    rVar.f1883c = 0;
                }
            } else {
                a();
                t tVar = recyclerView.f1655u0;
                if (tVar != null) {
                    tVar.a(recyclerView, i12, i20);
                }
            }
        }
        a0 a0Var3 = recyclerView.E.f1889e;
        if (a0Var3 != null && a0Var3.f1682d) {
            a0Var3.f(0, 0);
        }
        this.f1760w = false;
        if (!this.f1761x) {
            recyclerView.setScrollState(0);
            recyclerView.f0(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap2 = r2.y0.f7923a;
            r2.h0.m(recyclerView, this);
        }
    }
}

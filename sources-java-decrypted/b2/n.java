package b2;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import d2.r;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f2292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f2293h;

    public n(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.f2293h = constraintLayout;
        this.f2292g = constraintLayout2;
    }

    public static boolean a(int i9, int i10, int i11) {
        if (i9 == i10) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i9);
        View.MeasureSpec.getSize(i9);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode2 == 1073741824) {
            return (mode == Integer.MIN_VALUE || mode == 0) && i11 == size;
        }
        return false;
    }

    public final void b(a2.e eVar, b bVar) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int iMax;
        int i9;
        int iMakeMeasureSpec3;
        boolean z;
        int measuredWidth;
        int i10;
        if (eVar == null) {
            return;
        }
        int baseline = 0;
        if (eVar.f178f0 == 8) {
            bVar.f2251e = 0;
            bVar.f2252f = 0;
        } else {
            if (eVar.S == null) {
                return;
            }
            int i11 = bVar.f2247a;
            int i12 = bVar.f2248b;
            int iO = bVar.f2249c;
            int iL = bVar.f2250d;
            int i13 = this.f2286a + this.f2287b;
            int i14 = this.f2288c;
            View view = (View) eVar.f176e0;
            int iE = q.i.e(i11);
            a2.d dVar = eVar.J;
            a2.d dVar2 = eVar.H;
            if (iE == 0) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iO, 1073741824);
            } else if (iE == 1) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f2290e, i14, -2);
            } else if (iE == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f2290e, i14, -2);
                boolean z8 = eVar.f198q == 1;
                int i15 = bVar.f2256j;
                if (i15 == 1 || i15 == 2) {
                    boolean z9 = view.getMeasuredHeight() == eVar.l();
                    if (bVar.f2256j == 2 || !z8 || ((z8 && z9) || eVar.y())) {
                        iO = eVar.o();
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iO, 1073741824);
                    }
                }
            } else if (iE != 3) {
                iMakeMeasureSpec = 0;
            } else {
                int i16 = this.f2290e;
                int i17 = dVar2 != null ? dVar2.f164g : 0;
                if (dVar != null) {
                    i17 += dVar.f164g;
                }
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(i16, i14 + i17, -1);
            }
            int iE2 = q.i.e(i12);
            if (iE2 == 0) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iL, 1073741824);
            } else if (iE2 == 1) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f2291f, i13, -2);
            } else if (iE2 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f2291f, i13, -2);
                boolean z10 = eVar.f199r == 1;
                int i18 = bVar.f2256j;
                if (i18 == 1 || i18 == 2) {
                    boolean z11 = view.getMeasuredWidth() == eVar.o();
                    if (bVar.f2256j == 2 || !z10 || ((z10 && z11) || eVar.z())) {
                        iL = eVar.l();
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iL, 1073741824);
                    }
                }
            } else if (iE2 != 3) {
                iMakeMeasureSpec2 = 0;
            } else {
                int i19 = this.f2291f;
                int i20 = dVar2 != null ? eVar.I.f164g : 0;
                if (dVar != null) {
                    i20 += eVar.K.f164g;
                }
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i19, i13 + i20, -1);
            }
            a2.f fVar = (a2.f) eVar.S;
            Object obj = this.f2293h;
            if (fVar != null && a2.l.b(((ConstraintLayout) obj).A, 256) && view.getMeasuredWidth() == eVar.o() && view.getMeasuredWidth() < fVar.o() && view.getMeasuredHeight() == eVar.l() && view.getMeasuredHeight() < fVar.l() && view.getBaseline() == eVar.Z && !eVar.x() && a(eVar.F, iMakeMeasureSpec, eVar.o()) && a(eVar.G, iMakeMeasureSpec2, eVar.l())) {
                bVar.f2251e = eVar.o();
                bVar.f2252f = eVar.l();
                bVar.f2253g = eVar.Z;
                return;
            }
            boolean z12 = i11 == 3;
            boolean z13 = i12 == 3;
            boolean z14 = i12 == 4 || i12 == 1;
            boolean z15 = i11 == 4 || i11 == 1;
            boolean z16 = z12 && eVar.V > 0.0f;
            boolean z17 = z13 && eVar.V > 0.0f;
            if (view == null) {
                return;
            }
            d2.d dVar3 = (d2.d) view.getLayoutParams();
            int i21 = bVar.f2256j;
            if (i21 != 1 && i21 != 2 && z12 && eVar.f198q == 0 && z13 && eVar.f199r == 0) {
                z = false;
                measuredWidth = 0;
                i10 = -1;
                baseline = 0;
                iMax = 0;
            } else {
                if ((view instanceof r) && (eVar instanceof a2.h)) {
                    ((r) view).j((a2.h) eVar, iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                eVar.F = iMakeMeasureSpec;
                eVar.G = iMakeMeasureSpec2;
                eVar.f179g = false;
                int measuredWidth2 = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                int baseline2 = view.getBaseline();
                int i22 = eVar.f201t;
                int iMax2 = i22 > 0 ? Math.max(i22, measuredWidth2) : measuredWidth2;
                int i23 = eVar.f202u;
                if (i23 > 0) {
                    iMax2 = Math.min(i23, iMax2);
                }
                int i24 = eVar.f204w;
                iMax = i24 > 0 ? Math.max(i24, measuredHeight) : measuredHeight;
                int i25 = iMakeMeasureSpec;
                int i26 = eVar.f205x;
                if (i26 > 0) {
                    iMax = Math.min(i26, iMax);
                }
                if (!a2.l.b(((ConstraintLayout) obj).A, 1)) {
                    if (z16 && z14) {
                        iMax2 = (int) ((iMax * eVar.V) + 0.5f);
                    } else if (z17 && z15) {
                        iMax = (int) ((iMax2 / eVar.V) + 0.5f);
                    }
                }
                if (measuredWidth2 == iMax2 && measuredHeight == iMax) {
                    baseline = baseline2;
                    measuredWidth = iMax2;
                    z = false;
                } else {
                    if (measuredWidth2 != iMax2) {
                        i9 = 1073741824;
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824);
                    } else {
                        i9 = 1073741824;
                        iMakeMeasureSpec3 = i25;
                    }
                    if (measuredHeight != iMax) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax, i9);
                    }
                    view.measure(iMakeMeasureSpec3, iMakeMeasureSpec2);
                    eVar.F = iMakeMeasureSpec3;
                    eVar.G = iMakeMeasureSpec2;
                    z = false;
                    eVar.f179g = false;
                    measuredWidth = view.getMeasuredWidth();
                    int measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    iMax = measuredHeight2;
                }
                i10 = -1;
            }
            boolean z18 = baseline != i10;
            if (measuredWidth != bVar.f2249c || iMax != bVar.f2250d) {
                z = true;
            }
            bVar.f2255i = z;
            boolean z19 = dVar3.f3831b0 ? true : z18;
            if (z19 && baseline != -1 && eVar.Z != baseline) {
                bVar.f2255i = true;
            }
            bVar.f2251e = measuredWidth;
            bVar.f2252f = iMax;
            bVar.f2254h = z19;
        }
        bVar.f2253g = baseline;
    }

    public n(o oVar, a2.e eVar, y1.d dVar, int i9) {
        this.f2293h = oVar;
        this.f2292g = new WeakReference(eVar);
        a2.d dVar2 = eVar.H;
        dVar.getClass();
        this.f2286a = y1.d.n(dVar2);
        this.f2287b = y1.d.n(eVar.I);
        this.f2288c = y1.d.n(eVar.J);
        this.f2289d = y1.d.n(eVar.K);
        this.f2290e = y1.d.n(eVar.L);
        this.f2291f = i9;
    }
}

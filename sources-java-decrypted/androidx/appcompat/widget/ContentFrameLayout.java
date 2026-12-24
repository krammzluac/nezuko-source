package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import d.c0;
import d.t;
import i.o;
import j.h;
import j.m;
import j.o1;
import j.p1;
import j.z3;
import r2.i1;

/* JADX INFO: loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public TypedValue f645s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public TypedValue f646t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public TypedValue f647u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public TypedValue f648v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public TypedValue f649w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public TypedValue f650x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Rect f651y;
    public o1 z;

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f651y = new Rect();
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f649w == null) {
            this.f649w = new TypedValue();
        }
        return this.f649w;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f650x == null) {
            this.f650x = new TypedValue();
        }
        return this.f650x;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f647u == null) {
            this.f647u = new TypedValue();
        }
        return this.f647u;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f648v == null) {
            this.f648v = new TypedValue();
        }
        return this.f648v;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f645s == null) {
            this.f645s = new TypedValue();
        }
        return this.f645s;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f646t == null) {
            this.f646t = new TypedValue();
        }
        return this.f646t;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        o1 o1Var = this.z;
        if (o1Var != null) {
            o1Var.getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        m mVar;
        super.onDetachedFromWindow();
        o1 o1Var = this.z;
        if (o1Var != null) {
            c0 c0Var = ((t) o1Var).f3771t;
            p1 p1Var = c0Var.C;
            if (p1Var != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) p1Var;
                actionBarOverlayLayout.k();
                ActionMenuView actionMenuView = ((z3) actionBarOverlayLayout.f638w).f5594a.f694s;
                if (actionMenuView != null && (mVar = actionMenuView.L) != null) {
                    mVar.i();
                    h hVar = mVar.L;
                    if (hVar != null && hVar.b()) {
                        hVar.f5031j.dismiss();
                    }
                }
            }
            if (c0Var.H != null) {
                c0Var.f3631w.getDecorView().removeCallbacks(c0Var.I);
                if (c0Var.H.isShowing()) {
                    try {
                        c0Var.H.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                c0Var.H = null;
            }
            i1 i1Var = c0Var.J;
            if (i1Var != null) {
                i1Var.b();
            }
            o oVar = c0Var.y(0).f3600h;
            if (oVar != null) {
                oVar.c(true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:38:0x009d  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00de  */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        int iMakeMeasureSpec;
        boolean z;
        int iMakeMeasureSpec2;
        int i11;
        int i12;
        float fraction;
        int i13;
        int i14;
        float fraction2;
        int i15;
        int i16;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z8 = true;
        boolean z9 = displayMetrics.widthPixels < displayMetrics.heightPixels;
        int mode = View.MeasureSpec.getMode(i9);
        int mode2 = View.MeasureSpec.getMode(i10);
        Rect rect = this.f651y;
        if (mode != Integer.MIN_VALUE) {
            iMakeMeasureSpec = i9;
            z = false;
        } else {
            TypedValue typedValue = z9 ? this.f648v : this.f647u;
            if (typedValue == null || (i15 = typedValue.type) == 0) {
                iMakeMeasureSpec = i9;
                z = false;
            } else {
                if (i15 == 5) {
                    fraction3 = typedValue.getDimension(displayMetrics);
                } else {
                    if (i15 == 6) {
                        int i17 = displayMetrics.widthPixels;
                        fraction3 = typedValue.getFraction(i17, i17);
                    } else {
                        i16 = 0;
                    }
                    if (i16 > 0) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(i16 - (rect.left + rect.right), View.MeasureSpec.getSize(i9)), 1073741824);
                        z = true;
                    } else {
                        iMakeMeasureSpec = i9;
                        z = false;
                    }
                }
                i16 = (int) fraction3;
                if (i16 > 0) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(i16 - (rect.left + rect.right), View.MeasureSpec.getSize(i9)), 1073741824);
                    z = true;
                } else {
                    iMakeMeasureSpec = i9;
                    z = false;
                }
            }
        }
        if (mode2 != Integer.MIN_VALUE) {
            iMakeMeasureSpec2 = i10;
        } else {
            TypedValue typedValue2 = z9 ? this.f649w : this.f650x;
            if (typedValue2 == null || (i13 = typedValue2.type) == 0) {
                iMakeMeasureSpec2 = i10;
            } else {
                if (i13 == 5) {
                    fraction2 = typedValue2.getDimension(displayMetrics);
                } else {
                    if (i13 == 6) {
                        int i18 = displayMetrics.heightPixels;
                        fraction2 = typedValue2.getFraction(i18, i18);
                    } else {
                        i14 = 0;
                    }
                    if (i14 > 0) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.min(i14 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i10)), 1073741824);
                    } else {
                        iMakeMeasureSpec2 = i10;
                    }
                }
                i14 = (int) fraction2;
                if (i14 > 0) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.min(i14 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i10)), 1073741824);
                } else {
                    iMakeMeasureSpec2 = i10;
                }
            }
        }
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
        int measuredWidth = getMeasuredWidth();
        int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        if (z || mode != Integer.MIN_VALUE) {
            z8 = false;
        } else {
            TypedValue typedValue3 = z9 ? this.f646t : this.f645s;
            if (typedValue3 == null || (i11 = typedValue3.type) == 0) {
                z8 = false;
            } else {
                if (i11 == 5) {
                    fraction = typedValue3.getDimension(displayMetrics);
                } else {
                    if (i11 == 6) {
                        int i19 = displayMetrics.widthPixels;
                        fraction = typedValue3.getFraction(i19, i19);
                    } else {
                        i12 = 0;
                    }
                    if (i12 > 0) {
                        i12 -= rect.left + rect.right;
                    }
                    if (measuredWidth < i12) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
                    } else {
                        z8 = false;
                    }
                }
                i12 = (int) fraction;
                if (i12 > 0) {
                    i12 -= rect.left + rect.right;
                }
                if (measuredWidth < i12) {
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
                } else {
                    z8 = false;
                }
            }
        }
        if (z8) {
            super.onMeasure(iMakeMeasureSpec3, iMakeMeasureSpec2);
        }
    }

    public void setAttachListener(o1 o1Var) {
        this.z = o1Var;
    }
}

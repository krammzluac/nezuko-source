package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import d.g0;
import i.b0;
import i.e0;
import i.n;
import i.o;
import i.q;
import j.b2;
import j.c2;
import j.g4;
import j.h;
import j.l;
import j.m;
import j.p;
import s5.e;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends c2 implements n, e0 {
    public o H;
    public Context I;
    public int J;
    public boolean K;
    public m L;
    public b0 M;
    public i.m N;
    public boolean O;
    public int P;
    public final int Q;
    public final int R;
    public p S;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setBaselineAligned(false);
        float f9 = context.getResources().getDisplayMetrics().density;
        this.Q = (int) (56.0f * f9);
        this.R = (int) (f9 * 4.0f);
        this.I = context;
        this.J = 0;
    }

    public static j.o l() {
        j.o oVar = new j.o(-2, -2);
        oVar.f5429a = false;
        ((LinearLayout.LayoutParams) oVar).gravity = 16;
        return oVar;
    }

    public static j.o m(ViewGroup.LayoutParams layoutParams) {
        j.o oVar;
        if (layoutParams == null) {
            return l();
        }
        if (layoutParams instanceof j.o) {
            j.o oVar2 = (j.o) layoutParams;
            oVar = new j.o(oVar2);
            oVar.f5429a = oVar2.f5429a;
        } else {
            oVar = new j.o(layoutParams);
        }
        if (((LinearLayout.LayoutParams) oVar).gravity <= 0) {
            ((LinearLayout.LayoutParams) oVar).gravity = 16;
        }
        return oVar;
    }

    @Override // i.n
    public final boolean a(q qVar) {
        return this.H.q(qVar, null, 0);
    }

    @Override // i.e0
    public final void c(o oVar) {
        this.H = oVar;
    }

    @Override // j.c2, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof j.o;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // j.c2, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return l();
    }

    @Override // j.c2, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new j.o(getContext(), attributeSet);
    }

    public Menu getMenu() {
        if (this.H == null) {
            Context context = getContext();
            o oVar = new o(context);
            this.H = oVar;
            oVar.f5081e = new g0(5, this);
            m mVar = new m(context);
            this.L = mVar;
            mVar.D = true;
            mVar.E = true;
            b0 eVar = this.M;
            if (eVar == null) {
                eVar = new e(3);
            }
            mVar.f5409w = eVar;
            this.H.b(mVar, this.I);
            m mVar2 = this.L;
            mVar2.z = this;
            this.H = mVar2.f5407u;
        }
        return this.H;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        m mVar = this.L;
        l lVar = mVar.A;
        if (lVar != null) {
            return lVar.getDrawable();
        }
        if (mVar.C) {
            return mVar.B;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.J;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // j.c2
    /* JADX INFO: renamed from: h */
    public final /* bridge */ /* synthetic */ b2 generateDefaultLayoutParams() {
        return l();
    }

    @Override // j.c2
    /* JADX INFO: renamed from: i */
    public final b2 generateLayoutParams(AttributeSet attributeSet) {
        return new j.o(getContext(), attributeSet);
    }

    @Override // j.c2
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ b2 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m(layoutParams);
    }

    public final boolean n(int i9) {
        boolean zA = false;
        if (i9 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i9 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i9);
        if (i9 < getChildCount() && (childAt instanceof j.n)) {
            zA = ((j.n) childAt).a();
        }
        return (i9 <= 0 || !(childAt2 instanceof j.n)) ? zA : zA | ((j.n) childAt2).b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m mVar = this.L;
        if (mVar != null) {
            mVar.h();
            if (this.L.k()) {
                this.L.i();
                this.L.l();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m mVar = this.L;
        if (mVar != null) {
            mVar.i();
            h hVar = mVar.L;
            if (hVar == null || !hVar.b()) {
                return;
            }
            hVar.f5031j.dismiss();
        }
    }

    @Override // j.c2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        int width;
        int paddingLeft;
        if (!this.O) {
            super.onLayout(z, i9, i10, i11, i12);
            return;
        }
        int childCount = getChildCount();
        int i13 = (i12 - i10) / 2;
        int dividerWidth = getDividerWidth();
        int i14 = i11 - i9;
        int paddingRight = (i14 - getPaddingRight()) - getPaddingLeft();
        boolean zA = g4.a(this);
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                j.o oVar = (j.o) childAt.getLayoutParams();
                if (oVar.f5429a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (n(i17)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zA) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) oVar).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) oVar).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i18 = i13 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i18, width, measuredHeight + i18);
                    paddingRight -= measuredWidth;
                    i15 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) oVar).leftMargin) + ((LinearLayout.LayoutParams) oVar).rightMargin;
                    n(i17);
                    i16++;
                }
            }
        }
        if (childCount == 1 && i15 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i19 = (i14 / 2) - (measuredWidth2 / 2);
            int i20 = i13 - (measuredHeight2 / 2);
            childAt2.layout(i19, i20, measuredWidth2 + i19, measuredHeight2 + i20);
            return;
        }
        int i21 = i16 - (i15 ^ 1);
        int iMax = Math.max(0, i21 > 0 ? paddingRight / i21 : 0);
        if (zA) {
            int width2 = getWidth() - getPaddingRight();
            for (int i22 = 0; i22 < childCount; i22++) {
                View childAt3 = getChildAt(i22);
                j.o oVar2 = (j.o) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !oVar2.f5429a) {
                    int i23 = width2 - ((LinearLayout.LayoutParams) oVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i24 = i13 - (measuredHeight3 / 2);
                    childAt3.layout(i23 - measuredWidth3, i24, i23, measuredHeight3 + i24);
                    width2 = i23 - ((measuredWidth3 + ((LinearLayout.LayoutParams) oVar2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i25 = 0; i25 < childCount; i25++) {
            View childAt4 = getChildAt(i25);
            j.o oVar3 = (j.o) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !oVar3.f5429a) {
                int i26 = paddingLeft2 + ((LinearLayout.LayoutParams) oVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i27 = i13 - (measuredHeight4 / 2);
                childAt4.layout(i26, i27, i26 + measuredWidth4, measuredHeight4 + i27);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) oVar3).rightMargin + iMax + i26;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v26 */
    @Override // j.c2, android.view.View
    public final void onMeasure(int i9, int i10) {
        int i11;
        int i12;
        boolean z;
        int i13;
        int i14;
        ?? r8;
        int i15;
        o oVar;
        boolean z8 = this.O;
        boolean z9 = View.MeasureSpec.getMode(i9) == 1073741824;
        this.O = z9;
        if (z8 != z9) {
            this.P = 0;
        }
        int size = View.MeasureSpec.getSize(i9);
        if (this.O && (oVar = this.H) != null && size != this.P) {
            this.P = size;
            oVar.p(true);
        }
        int childCount = getChildCount();
        if (!this.O || childCount <= 0) {
            for (int i16 = 0; i16 < childCount; i16++) {
                j.o oVar2 = (j.o) getChildAt(i16).getLayoutParams();
                ((LinearLayout.LayoutParams) oVar2).rightMargin = 0;
                ((LinearLayout.LayoutParams) oVar2).leftMargin = 0;
            }
            super.onMeasure(i9, i10);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i9);
        int size3 = View.MeasureSpec.getSize(i10);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, paddingBottom, -2);
        int i17 = size2 - paddingRight;
        int i18 = this.Q;
        int i19 = i17 / i18;
        int i20 = i17 % i18;
        if (i19 == 0) {
            setMeasuredDimension(i17, 0);
            return;
        }
        int i21 = (i20 / i19) + i18;
        int childCount2 = getChildCount();
        int i22 = 0;
        int iMax = 0;
        int i23 = 0;
        boolean z10 = false;
        long j5 = 0;
        int i24 = 0;
        int iMax2 = 0;
        while (true) {
            i11 = this.R;
            if (i23 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i23);
            int i25 = size3;
            if (childAt.getVisibility() != 8) {
                boolean z11 = childAt instanceof ActionMenuItemView;
                int i26 = i22 + 1;
                if (z11) {
                    childAt.setPadding(i11, 0, i11, 0);
                }
                j.o oVar3 = (j.o) childAt.getLayoutParams();
                oVar3.f5434f = false;
                oVar3.f5431c = 0;
                oVar3.f5430b = 0;
                oVar3.f5432d = false;
                ((LinearLayout.LayoutParams) oVar3).leftMargin = 0;
                ((LinearLayout.LayoutParams) oVar3).rightMargin = 0;
                oVar3.f5433e = z11 && (TextUtils.isEmpty(((ActionMenuItemView) childAt).getText()) ^ true);
                int i27 = oVar3.f5429a ? 1 : i19;
                j.o oVar4 = (j.o) childAt.getLayoutParams();
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - paddingBottom, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z11 ? (ActionMenuItemView) childAt : null;
                boolean z12 = actionMenuItemView != null && (TextUtils.isEmpty(actionMenuItemView.getText()) ^ true);
                if (i27 <= 0 || (z12 && i27 < 2)) {
                    i15 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i27 * i21, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i15 = measuredWidth / i21;
                    if (measuredWidth % i21 != 0) {
                        i15++;
                    }
                    if (z12 && i15 < 2) {
                        i15 = 2;
                    }
                }
                oVar4.f5432d = !oVar4.f5429a && z12;
                oVar4.f5430b = i15;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i15 * i21, 1073741824), iMakeMeasureSpec);
                iMax = Math.max(iMax, i15);
                if (oVar3.f5432d) {
                    i24++;
                }
                if (oVar3.f5429a) {
                    z10 = true;
                }
                i19 -= i15;
                iMax2 = Math.max(iMax2, childAt.getMeasuredHeight());
                if (i15 == 1) {
                    j5 |= (long) (1 << i23);
                }
                i22 = i26;
            }
            i23++;
            size3 = i25;
            paddingBottom = paddingBottom;
            i17 = i17;
        }
        int i28 = i17;
        int i29 = size3;
        int i30 = iMax2;
        boolean z13 = z10 && i22 == 2;
        boolean z14 = false;
        while (true) {
            if (i24 <= 0 || i19 <= 0) {
                i12 = i30;
                z = z14;
                break;
            }
            int i31 = Integer.MAX_VALUE;
            int i32 = 0;
            int i33 = 0;
            long j9 = 0;
            while (i33 < childCount2) {
                int i34 = i30;
                j.o oVar5 = (j.o) getChildAt(i33).getLayoutParams();
                boolean z15 = z14;
                if (oVar5.f5432d) {
                    int i35 = oVar5.f5430b;
                    if (i35 < i31) {
                        j9 = 1 << i33;
                        i31 = i35;
                        i32 = 1;
                    } else if (i35 == i31) {
                        i32++;
                        j9 |= 1 << i33;
                    }
                }
                i33++;
                z14 = z15;
                i30 = i34;
            }
            i12 = i30;
            z = z14;
            j5 |= j9;
            if (i32 > i19) {
                break;
            }
            int i36 = i31 + 1;
            int i37 = 0;
            while (i37 < childCount2) {
                View childAt2 = getChildAt(i37);
                j.o oVar6 = (j.o) childAt2.getLayoutParams();
                int i38 = mode;
                int i39 = childMeasureSpec;
                int i40 = childCount2;
                long j10 = 1 << i37;
                if ((j9 & j10) != 0) {
                    if (z13 && oVar6.f5433e) {
                        r8 = 1;
                        r8 = 1;
                        if (i19 == 1) {
                            childAt2.setPadding(i11 + i21, 0, i11, 0);
                        }
                    } else {
                        r8 = 1;
                    }
                    oVar6.f5430b += r8;
                    oVar6.f5434f = r8;
                    i19--;
                } else if (oVar6.f5430b == i36) {
                    j5 |= j10;
                }
                i37++;
                childMeasureSpec = i39;
                mode = i38;
                childCount2 = i40;
            }
            i30 = i12;
            z14 = true;
        }
        int i41 = childMeasureSpec;
        int i42 = childCount2;
        boolean z16 = !z10 && i22 == 1;
        if (i19 <= 0 || j5 == 0 || (i19 >= i22 - 1 && !z16 && iMax <= 1)) {
            i13 = i42;
        } else {
            float fBitCount = Long.bitCount(j5);
            if (!z16) {
                if ((j5 & 1) != 0 && !((j.o) getChildAt(0).getLayoutParams()).f5433e) {
                    fBitCount -= 0.5f;
                }
                int i43 = i42 - 1;
                if ((j5 & ((long) (1 << i43))) != 0 && !((j.o) getChildAt(i43).getLayoutParams()).f5433e) {
                    fBitCount -= 0.5f;
                }
            }
            int i44 = fBitCount > 0.0f ? (int) ((i19 * i21) / fBitCount) : 0;
            i13 = i42;
            for (int i45 = 0; i45 < i13; i45++) {
                if ((j5 & ((long) (1 << i45))) != 0) {
                    View childAt3 = getChildAt(i45);
                    j.o oVar7 = (j.o) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        oVar7.f5431c = i44;
                        oVar7.f5434f = true;
                        if (i45 == 0 && !oVar7.f5433e) {
                            ((LinearLayout.LayoutParams) oVar7).leftMargin = (-i44) / 2;
                        }
                    } else if (oVar7.f5429a) {
                        oVar7.f5431c = i44;
                        oVar7.f5434f = true;
                        ((LinearLayout.LayoutParams) oVar7).rightMargin = (-i44) / 2;
                    } else {
                        if (i45 != 0) {
                            ((LinearLayout.LayoutParams) oVar7).leftMargin = i44 / 2;
                        }
                        if (i45 != i13 - 1) {
                            ((LinearLayout.LayoutParams) oVar7).rightMargin = i44 / 2;
                        }
                    }
                    z = true;
                }
            }
        }
        if (z) {
            int i46 = 0;
            while (i46 < i13) {
                View childAt4 = getChildAt(i46);
                j.o oVar8 = (j.o) childAt4.getLayoutParams();
                if (oVar8.f5434f) {
                    i14 = i41;
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((oVar8.f5430b * i21) + oVar8.f5431c, 1073741824), i14);
                } else {
                    i14 = i41;
                }
                i46++;
                i41 = i14;
            }
        }
        setMeasuredDimension(i28, mode != 1073741824 ? i12 : i29);
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.L.I = z;
    }

    public void setOnMenuItemClickListener(p pVar) {
        this.S = pVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        m mVar = this.L;
        l lVar = mVar.A;
        if (lVar != null) {
            lVar.setImageDrawable(drawable);
        } else {
            mVar.C = true;
            mVar.B = drawable;
        }
    }

    public void setOverflowReserved(boolean z) {
        this.K = z;
    }

    public void setPopupTheme(int i9) {
        if (this.J != i9) {
            this.J = i9;
            if (i9 == 0) {
                this.I = getContext();
            } else {
                this.I = new ContextThemeWrapper(getContext(), i9);
            }
        }
    }

    public void setPresenter(m mVar) {
        this.L = mVar;
        mVar.z = this;
        this.H = mVar.f5407u;
    }

    @Override // j.c2, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m(layoutParams);
    }
}

package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.f;
import com.nezukosamp.game.R;
import d.e;
import d.g0;
import h.l;
import i.b0;
import i.o;
import i.q;
import j.a0;
import j.c0;
import j.f1;
import j.g4;
import j.m;
import j.q1;
import j.v3;
import j.w2;
import j.w3;
import j.x3;
import j.y3;
import j.z3;
import j7.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import r2.h0;
import r2.i0;
import r2.n;
import r2.r;
import r2.t;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup implements n {
    public View A;
    public Context B;
    public int C;
    public int D;
    public int E;
    public final int F;
    public final int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public w2 L;
    public int M;
    public int N;
    public final int O;
    public CharSequence P;
    public CharSequence Q;
    public ColorStateList R;
    public ColorStateList S;
    public boolean T;
    public boolean U;
    public final ArrayList V;
    public final ArrayList W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int[] f682a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final r f683b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public ArrayList f684c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public x3 f685d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final g0 f686e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public z3 f687f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public m f688g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public v3 f689h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public b0 f690i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public i.m f691j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f692k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final f f693l0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ActionMenuView f694s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public f1 f695t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public f1 f696u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public a0 f697v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public c0 f698w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Drawable f699x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final CharSequence f700y;
    public a0 z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i9 = 0; i9 < menu.size(); i9++) {
            arrayList.add(menu.getItem(i9));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new l(getContext());
    }

    public static w3 h() {
        w3 w3Var = new w3(-2, -2);
        w3Var.f5559b = 0;
        w3Var.f3592a = 8388627;
        return w3Var;
    }

    public static w3 i(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof w3) {
            w3 w3Var = (w3) layoutParams;
            w3 w3Var2 = new w3(w3Var);
            w3Var2.f5559b = 0;
            w3Var2.f5559b = w3Var.f5559b;
            return w3Var2;
        }
        if (layoutParams instanceof d.a) {
            w3 w3Var3 = new w3((d.a) layoutParams);
            w3Var3.f5559b = 0;
            return w3Var3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            w3 w3Var4 = new w3(layoutParams);
            w3Var4.f5559b = 0;
            return w3Var4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        w3 w3Var5 = new w3(marginLayoutParams);
        w3Var5.f5559b = 0;
        ((ViewGroup.MarginLayoutParams) w3Var5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) w3Var5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) w3Var5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) w3Var5).bottomMargin = marginLayoutParams.bottomMargin;
        return w3Var5;
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return r2.m.b(marginLayoutParams) + r2.m.c(marginLayoutParams);
    }

    public static int m(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i9, ArrayList arrayList) {
        WeakHashMap weakHashMap = y0.f7923a;
        boolean z = i0.d(this) == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i9, i0.d(this));
        arrayList.clear();
        if (!z) {
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                w3 w3Var = (w3) childAt.getLayoutParams();
                if (w3Var.f5559b == 0 && v(childAt) && j(w3Var.f3592a) == absoluteGravity) {
                    arrayList.add(childAt);
                }
            }
            return;
        }
        for (int i11 = childCount - 1; i11 >= 0; i11--) {
            View childAt2 = getChildAt(i11);
            w3 w3Var2 = (w3) childAt2.getLayoutParams();
            if (w3Var2.f5559b == 0 && v(childAt2) && j(w3Var2.f3592a) == absoluteGravity) {
                arrayList.add(childAt2);
            }
        }
    }

    public final void b(View view, boolean z) {
        w3 w3VarI;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            w3VarI = h();
        } else {
            w3VarI = !checkLayoutParams(layoutParams) ? i(layoutParams) : (w3) layoutParams;
        }
        w3VarI.f5559b = 1;
        if (!z || this.A == null) {
            addView(view, w3VarI);
        } else {
            view.setLayoutParams(w3VarI);
            this.W.add(view);
        }
    }

    public final void c() {
        if (this.z == null) {
            a0 a0Var = new a0(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.z = a0Var;
            a0Var.setImageDrawable(this.f699x);
            this.z.setContentDescription(this.f700y);
            w3 w3VarH = h();
            w3VarH.f3592a = (this.F & 112) | 8388611;
            w3VarH.f5559b = 2;
            this.z.setLayoutParams(w3VarH);
            this.z.setOnClickListener(new d.d(1, this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof w3);
    }

    public final void d() {
        if (this.L == null) {
            w2 w2Var = new w2();
            w2Var.f5551a = 0;
            w2Var.f5552b = 0;
            w2Var.f5553c = Integer.MIN_VALUE;
            w2Var.f5554d = Integer.MIN_VALUE;
            w2Var.f5555e = 0;
            w2Var.f5556f = 0;
            w2Var.f5557g = false;
            w2Var.f5558h = false;
            this.L = w2Var;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.f694s;
        if (actionMenuView.H == null) {
            o oVar = (o) actionMenuView.getMenu();
            if (this.f689h0 == null) {
                this.f689h0 = new v3(this);
            }
            this.f694s.setExpandedActionViewsExclusive(true);
            oVar.b(this.f689h0, this.B);
        }
    }

    public final void f() {
        if (this.f694s == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f694s = actionMenuView;
            actionMenuView.setPopupTheme(this.C);
            this.f694s.setOnMenuItemClickListener(this.f686e0);
            ActionMenuView actionMenuView2 = this.f694s;
            b0 b0Var = this.f690i0;
            i.m mVar = this.f691j0;
            actionMenuView2.M = b0Var;
            actionMenuView2.N = mVar;
            w3 w3VarH = h();
            w3VarH.f3592a = (this.F & 112) | 8388613;
            this.f694s.setLayoutParams(w3VarH);
            b(this.f694s, false);
        }
    }

    public final void g() {
        if (this.f697v == null) {
            this.f697v = new a0(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            w3 w3VarH = h();
            w3VarH.f3592a = (this.F & 112) | 8388611;
            this.f697v.setLayoutParams(w3VarH);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        w3 w3Var = new w3(context, attributeSet);
        w3Var.f3592a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.a.f2354b);
        w3Var.f3592a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        w3Var.f5559b = 0;
        return w3Var;
    }

    public CharSequence getCollapseContentDescription() {
        a0 a0Var = this.z;
        if (a0Var != null) {
            return a0Var.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        a0 a0Var = this.z;
        if (a0Var != null) {
            return a0Var.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        w2 w2Var = this.L;
        if (w2Var != null) {
            return w2Var.f5557g ? w2Var.f5551a : w2Var.f5552b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i9 = this.N;
        return i9 != Integer.MIN_VALUE ? i9 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        w2 w2Var = this.L;
        if (w2Var != null) {
            return w2Var.f5551a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        w2 w2Var = this.L;
        if (w2Var != null) {
            return w2Var.f5552b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        w2 w2Var = this.L;
        if (w2Var != null) {
            return w2Var.f5557g ? w2Var.f5552b : w2Var.f5551a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i9 = this.M;
        return i9 != Integer.MIN_VALUE ? i9 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        o oVar;
        ActionMenuView actionMenuView = this.f694s;
        return (actionMenuView == null || (oVar = actionMenuView.H) == null || !oVar.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.N, 0));
    }

    public int getCurrentContentInsetLeft() {
        WeakHashMap weakHashMap = y0.f7923a;
        return i0.d(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        WeakHashMap weakHashMap = y0.f7923a;
        return i0.d(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.M, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        c0 c0Var = this.f698w;
        if (c0Var != null) {
            return c0Var.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        c0 c0Var = this.f698w;
        if (c0Var != null) {
            return c0Var.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.f694s.getMenu();
    }

    public View getNavButtonView() {
        return this.f697v;
    }

    public CharSequence getNavigationContentDescription() {
        a0 a0Var = this.f697v;
        if (a0Var != null) {
            return a0Var.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        a0 a0Var = this.f697v;
        if (a0Var != null) {
            return a0Var.getDrawable();
        }
        return null;
    }

    public m getOuterActionMenuPresenter() {
        return this.f688g0;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.f694s.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.B;
    }

    public int getPopupTheme() {
        return this.C;
    }

    public CharSequence getSubtitle() {
        return this.Q;
    }

    public final TextView getSubtitleTextView() {
        return this.f696u;
    }

    public CharSequence getTitle() {
        return this.P;
    }

    public int getTitleMarginBottom() {
        return this.K;
    }

    public int getTitleMarginEnd() {
        return this.I;
    }

    public int getTitleMarginStart() {
        return this.H;
    }

    public int getTitleMarginTop() {
        return this.J;
    }

    public final TextView getTitleTextView() {
        return this.f695t;
    }

    public q1 getWrapper() {
        if (this.f687f0 == null) {
            this.f687f0 = new z3(this, true);
        }
        return this.f687f0;
    }

    public final int j(int i9) {
        WeakHashMap weakHashMap = y0.f7923a;
        int iD = i0.d(this);
        int absoluteGravity = Gravity.getAbsoluteGravity(i9, iD) & 7;
        if (absoluteGravity == 1 || absoluteGravity == 3 || absoluteGravity == 5) {
            return absoluteGravity;
        }
        return iD == 1 ? 5 : 3;
    }

    public final int k(View view, int i9) {
        w3 w3Var = (w3) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i10 = i9 > 0 ? (measuredHeight - i9) / 2 : 0;
        int i11 = w3Var.f3592a & 112;
        if (i11 != 16 && i11 != 48 && i11 != 80) {
            i11 = this.O & 112;
        }
        if (i11 == 48) {
            return getPaddingTop() - i10;
        }
        if (i11 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) w3Var).bottomMargin) - i10;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i12 = ((ViewGroup.MarginLayoutParams) w3Var).topMargin;
        if (iMax < i12) {
            iMax = i12;
        } else {
            int i13 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i14 = ((ViewGroup.MarginLayoutParams) w3Var).bottomMargin;
            if (i13 < i14) {
                iMax = Math.max(0, iMax - (i14 - i13));
            }
        }
        return paddingTop + iMax;
    }

    public void n(int i9) {
        getMenuInflater().inflate(i9, getMenu());
    }

    public final void o() {
        Iterator it = this.f684c0.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        r rVar = this.f683b0;
        Iterator it2 = rVar.f7888b.iterator();
        while (it2.hasNext()) {
            ((androidx.fragment.app.c0) ((t) it2.next())).f1317a.j();
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f684c0 = currentMenuItems2;
        Iterator it3 = rVar.f7888b.iterator();
        while (it3.hasNext()) {
            ((androidx.fragment.app.c0) ((t) it3.next())).f1317a.s();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f693l0);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.U = false;
        }
        if (!this.U) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.U = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.U = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x022c  */
    /* JADX WARN: Code duplicated, block: B:102:0x024f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0252  */
    /* JADX WARN: Code duplicated, block: B:105:0x0274  */
    /* JADX WARN: Code duplicated, block: B:107:0x0277  */
    /* JADX WARN: Code duplicated, block: B:110:0x0289 A[LOOP:0: B:109:0x0287->B:110:0x0289, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x02a5 A[LOOP:1: B:112:0x02a3->B:113:0x02a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x02c4 A[LOOP:2: B:115:0x02c2->B:116:0x02c4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:120:0x0305 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x0307  */
    /* JADX WARN: Code duplicated, block: B:122:0x030b  */
    /* JADX WARN: Code duplicated, block: B:125:0x0312 A[LOOP:3: B:124:0x0310->B:125:0x0312, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:48:0x0114  */
    /* JADX WARN: Code duplicated, block: B:53:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0123  */
    /* JADX WARN: Code duplicated, block: B:55:0x0126  */
    /* JADX WARN: Code duplicated, block: B:57:0x012a  */
    /* JADX WARN: Code duplicated, block: B:58:0x012d  */
    /* JADX WARN: Code duplicated, block: B:61:0x013d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0145 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x015e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0162  */
    /* JADX WARN: Code duplicated, block: B:74:0x0171  */
    /* JADX WARN: Code duplicated, block: B:75:0x0173  */
    /* JADX WARN: Code duplicated, block: B:77:0x017e  */
    /* JADX WARN: Code duplicated, block: B:79:0x018a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0196  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:88:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:92:0x020a  */
    /* JADX WARN: Code duplicated, block: B:94:0x020d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0213 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0215  */
    /* JADX WARN: Code duplicated, block: B:98:0x0219  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        int iR;
        int iS;
        int iMax;
        int iMin;
        boolean zV;
        boolean zV2;
        int measuredHeight;
        f1 f1Var;
        f1 f1Var2;
        w3 w3Var;
        w3 w3Var2;
        boolean z8;
        int i13;
        int i14;
        int paddingTop;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int iMax2;
        int i21;
        int i22;
        int i23;
        int i24;
        ArrayList arrayList;
        int size;
        int iR2;
        int i25;
        int i26;
        int size2;
        int i27;
        int i28;
        int size3;
        int i29;
        int i30;
        int measuredWidth;
        int i31;
        int i32;
        int i33;
        int size4;
        c0 c0Var;
        View view;
        ActionMenuView actionMenuView;
        a0 a0Var;
        WeakHashMap weakHashMap = y0.f7923a;
        boolean z9 = i0.d(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i34 = width - paddingRight;
        int[] iArr = this.f682a0;
        iArr[1] = 0;
        iArr[0] = 0;
        int iD = h0.d(this);
        int iMin2 = iD >= 0 ? Math.min(iD, i12 - i10) : 0;
        if (v(this.f697v)) {
            a0 a0Var2 = this.f697v;
            if (z9) {
                iS = s(a0Var2, i34, iMin2, iArr);
                iR = paddingLeft;
            } else {
                iR = r(a0Var2, paddingLeft, iMin2, iArr);
            }
            if (v(this.z)) {
                a0Var = this.z;
                if (z9) {
                    iS = s(a0Var, iS, iMin2, iArr);
                } else {
                    iR = r(a0Var, iR, iMin2, iArr);
                }
            }
            if (v(this.f694s)) {
                actionMenuView = this.f694s;
                if (z9) {
                    iR = r(actionMenuView, iR, iMin2, iArr);
                } else {
                    iS = s(actionMenuView, iS, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iR);
            iArr[1] = Math.max(0, currentContentInsetRight - (i34 - iS));
            iMax = Math.max(iR, currentContentInsetLeft);
            iMin = Math.min(iS, i34 - currentContentInsetRight);
            if (v(this.A)) {
                view = this.A;
                if (z9) {
                    iMin = s(view, iMin, iMin2, iArr);
                } else {
                    iMax = r(view, iMax, iMin2, iArr);
                }
            }
            if (v(this.f698w)) {
                c0Var = this.f698w;
                if (z9) {
                    iMin = s(c0Var, iMin, iMin2, iArr);
                } else {
                    iMax = r(c0Var, iMax, iMin2, iArr);
                }
            }
            zV = v(this.f695t);
            zV2 = v(this.f696u);
            if (zV) {
                w3 w3Var3 = (w3) this.f695t.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) w3Var3).bottomMargin + this.f695t.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) w3Var3).topMargin;
            } else {
                measuredHeight = 0;
            }
            if (zV2) {
                w3 w3Var4 = (w3) this.f696u.getLayoutParams();
                measuredHeight += this.f696u.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) w3Var4).topMargin + ((ViewGroup.MarginLayoutParams) w3Var4).bottomMargin;
            }
            if (!zV || zV2) {
                if (zV) {
                    f1Var = this.f695t;
                } else {
                    f1Var = this.f696u;
                }
                if (zV2) {
                    f1Var2 = this.f696u;
                } else {
                    f1Var2 = this.f695t;
                }
                w3Var = (w3) f1Var.getLayoutParams();
                w3Var2 = (w3) f1Var2.getLayoutParams();
                z8 = (!zV && this.f695t.getMeasuredWidth() > 0) || (zV2 && this.f696u.getMeasuredWidth() > 0);
                i13 = this.O & 112;
                i14 = paddingLeft;
                if (i13 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) w3Var).topMargin + this.J;
                } else if (i13 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                    i21 = ((ViewGroup.MarginLayoutParams) w3Var).topMargin + this.J;
                    if (iMax2 < i21) {
                        iMax2 = i21;
                    } else {
                        i22 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                        i23 = ((ViewGroup.MarginLayoutParams) w3Var).bottomMargin;
                        i24 = this.K;
                        if (i22 < i23 + i24) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) w3Var2).bottomMargin + i24) - i22));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) w3Var2).bottomMargin) - this.K) - measuredHeight;
                }
                if (z9) {
                    if (z8) {
                        i18 = this.H;
                    } else {
                        i18 = 0;
                    }
                    int i35 = i18 - iArr[1];
                    iMin -= Math.max(0, i35);
                    iArr[1] = Math.max(0, -i35);
                    if (zV) {
                        w3 w3Var5 = (w3) this.f695t.getLayoutParams();
                        int measuredWidth2 = iMin - this.f695t.getMeasuredWidth();
                        int measuredHeight2 = this.f695t.getMeasuredHeight() + paddingTop;
                        this.f695t.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i19 = measuredWidth2 - this.I;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) w3Var5).bottomMargin;
                    } else {
                        i19 = iMin;
                    }
                    if (zV2) {
                        int i36 = paddingTop + ((ViewGroup.MarginLayoutParams) ((w3) this.f696u.getLayoutParams())).topMargin;
                        this.f696u.layout(iMin - this.f696u.getMeasuredWidth(), i36, iMin, this.f696u.getMeasuredHeight() + i36);
                        i20 = iMin - this.I;
                    } else {
                        i20 = iMin;
                    }
                    if (z8) {
                        iMin = Math.min(i19, i20);
                    }
                } else {
                    if (z8) {
                        i15 = this.H;
                    } else {
                        i15 = 0;
                    }
                    int i37 = i15 - iArr[0];
                    iMax += Math.max(0, i37);
                    iArr[0] = Math.max(0, -i37);
                    if (zV) {
                        w3 w3Var6 = (w3) this.f695t.getLayoutParams();
                        int measuredWidth3 = this.f695t.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f695t.getMeasuredHeight() + paddingTop;
                        this.f695t.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                        i16 = measuredWidth3 + this.I;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) w3Var6).bottomMargin;
                    } else {
                        i16 = iMax;
                    }
                    if (zV2) {
                        int i38 = paddingTop + ((ViewGroup.MarginLayoutParams) ((w3) this.f696u.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.f696u.getMeasuredWidth() + iMax;
                        this.f696u.layout(iMax, i38, measuredWidth4, this.f696u.getMeasuredHeight() + i38);
                        i17 = measuredWidth4 + this.I;
                    } else {
                        i17 = iMax;
                    }
                    if (z8) {
                        iMax = Math.max(i16, i17);
                    }
                }
            } else {
                i14 = paddingLeft;
                iMin2 = iMin2;
            }
            arrayList = this.V;
            a(3, arrayList);
            size = arrayList.size();
            iR2 = iMax;
            for (i25 = 0; i25 < size; i25++) {
                iR2 = r((View) arrayList.get(i25), iR2, iMin2, iArr);
            }
            i26 = iMin2;
            a(5, arrayList);
            size2 = arrayList.size();
            for (i27 = 0; i27 < size2; i27++) {
                iMin = s((View) arrayList.get(i27), iMin, i26, iArr);
            }
            a(1, arrayList);
            int i39 = iArr[0];
            i28 = iArr[1];
            size3 = arrayList.size();
            i29 = i39;
            i30 = 0;
            measuredWidth = 0;
            while (i30 < size3) {
                View view2 = (View) arrayList.get(i30);
                w3 w3Var7 = (w3) view2.getLayoutParams();
                int i40 = ((ViewGroup.MarginLayoutParams) w3Var7).leftMargin - i29;
                int i41 = ((ViewGroup.MarginLayoutParams) w3Var7).rightMargin - i28;
                int iMax3 = Math.max(0, i40);
                int iMax4 = Math.max(0, i41);
                int iMax5 = Math.max(0, -i40);
                int iMax6 = Math.max(0, -i41);
                measuredWidth += view2.getMeasuredWidth() + iMax3 + iMax4;
                i30++;
                i28 = iMax6;
                i29 = iMax5;
            }
            i32 = ((((width - i14) - paddingRight) / 2) + i14) - (measuredWidth / 2);
            i33 = measuredWidth + i32;
            if (i32 >= iR2) {
                if (i33 > iMin) {
                    iR2 = i32 - (i33 - iMin);
                } else {
                    iR2 = i32;
                }
            }
            size4 = arrayList.size();
            for (i31 = 0; i31 < size4; i31++) {
                iR2 = r((View) arrayList.get(i31), iR2, i26, iArr);
            }
            arrayList.clear();
        }
        iR = paddingLeft;
        iS = i34;
        if (v(this.z)) {
            a0Var = this.z;
            if (z9) {
                iS = s(a0Var, iS, iMin2, iArr);
            } else {
                iR = r(a0Var, iR, iMin2, iArr);
            }
        }
        if (v(this.f694s)) {
            actionMenuView = this.f694s;
            if (z9) {
                iR = r(actionMenuView, iR, iMin2, iArr);
            } else {
                iS = s(actionMenuView, iS, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iR);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i34 - iS));
        iMax = Math.max(iR, currentContentInsetLeft2);
        iMin = Math.min(iS, i34 - currentContentInsetRight2);
        if (v(this.A)) {
            view = this.A;
            if (z9) {
                iMin = s(view, iMin, iMin2, iArr);
            } else {
                iMax = r(view, iMax, iMin2, iArr);
            }
        }
        if (v(this.f698w)) {
            c0Var = this.f698w;
            if (z9) {
                iMin = s(c0Var, iMin, iMin2, iArr);
            } else {
                iMax = r(c0Var, iMax, iMin2, iArr);
            }
        }
        zV = v(this.f695t);
        zV2 = v(this.f696u);
        if (zV) {
            w3 w3Var8 = (w3) this.f695t.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) w3Var8).bottomMargin + this.f695t.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) w3Var8).topMargin;
        } else {
            measuredHeight = 0;
        }
        if (zV2) {
            w3 w3Var9 = (w3) this.f696u.getLayoutParams();
            measuredHeight += this.f696u.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) w3Var9).topMargin + ((ViewGroup.MarginLayoutParams) w3Var9).bottomMargin;
        }
        if (zV) {
            if (zV) {
                f1Var = this.f695t;
            } else {
                f1Var = this.f696u;
            }
            if (zV2) {
                f1Var2 = this.f696u;
            } else {
                f1Var2 = this.f695t;
            }
            w3Var = (w3) f1Var.getLayoutParams();
            w3Var2 = (w3) f1Var2.getLayoutParams();
            if (zV) {
            }
            i13 = this.O & 112;
            i14 = paddingLeft;
            if (i13 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) w3Var).topMargin + this.J;
            } else if (i13 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i21 = ((ViewGroup.MarginLayoutParams) w3Var).topMargin + this.J;
                if (iMax2 < i21) {
                    iMax2 = i21;
                } else {
                    i22 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    i23 = ((ViewGroup.MarginLayoutParams) w3Var).bottomMargin;
                    i24 = this.K;
                    if (i22 < i23 + i24) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) w3Var2).bottomMargin + i24) - i22));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) w3Var2).bottomMargin) - this.K) - measuredHeight;
            }
            if (z9) {
                if (z8) {
                    i18 = this.H;
                } else {
                    i18 = 0;
                }
                int i310 = i18 - iArr[1];
                iMin -= Math.max(0, i310);
                iArr[1] = Math.max(0, -i310);
                if (zV) {
                    w3 w3Var10 = (w3) this.f695t.getLayoutParams();
                    int measuredWidth5 = iMin - this.f695t.getMeasuredWidth();
                    int measuredHeight4 = this.f695t.getMeasuredHeight() + paddingTop;
                    this.f695t.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i19 = measuredWidth5 - this.I;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) w3Var10).bottomMargin;
                } else {
                    i19 = iMin;
                }
                if (zV2) {
                    int i311 = paddingTop + ((ViewGroup.MarginLayoutParams) ((w3) this.f696u.getLayoutParams())).topMargin;
                    this.f696u.layout(iMin - this.f696u.getMeasuredWidth(), i311, iMin, this.f696u.getMeasuredHeight() + i311);
                    i20 = iMin - this.I;
                } else {
                    i20 = iMin;
                }
                if (z8) {
                    iMin = Math.min(i19, i20);
                }
            } else {
                if (z8) {
                    i15 = this.H;
                } else {
                    i15 = 0;
                }
                int i312 = i15 - iArr[0];
                iMax += Math.max(0, i312);
                iArr[0] = Math.max(0, -i312);
                if (zV) {
                    w3 w3Var11 = (w3) this.f695t.getLayoutParams();
                    int measuredWidth6 = this.f695t.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f695t.getMeasuredHeight() + paddingTop;
                    this.f695t.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                    i16 = measuredWidth6 + this.I;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) w3Var11).bottomMargin;
                } else {
                    i16 = iMax;
                }
                if (zV2) {
                    int i313 = paddingTop + ((ViewGroup.MarginLayoutParams) ((w3) this.f696u.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.f696u.getMeasuredWidth() + iMax;
                    this.f696u.layout(iMax, i313, measuredWidth7, this.f696u.getMeasuredHeight() + i313);
                    i17 = measuredWidth7 + this.I;
                } else {
                    i17 = iMax;
                }
                if (z8) {
                    iMax = Math.max(i16, i17);
                }
            }
        } else {
            if (zV) {
                f1Var = this.f695t;
            } else {
                f1Var = this.f696u;
            }
            if (zV2) {
                f1Var2 = this.f696u;
            } else {
                f1Var2 = this.f695t;
            }
            w3Var = (w3) f1Var.getLayoutParams();
            w3Var2 = (w3) f1Var2.getLayoutParams();
            if (zV) {
            }
            i13 = this.O & 112;
            i14 = paddingLeft;
            if (i13 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) w3Var).topMargin + this.J;
            } else if (i13 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i21 = ((ViewGroup.MarginLayoutParams) w3Var).topMargin + this.J;
                if (iMax2 < i21) {
                    iMax2 = i21;
                } else {
                    i22 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    i23 = ((ViewGroup.MarginLayoutParams) w3Var).bottomMargin;
                    i24 = this.K;
                    if (i22 < i23 + i24) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) w3Var2).bottomMargin + i24) - i22));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) w3Var2).bottomMargin) - this.K) - measuredHeight;
            }
            if (z9) {
                if (z8) {
                    i18 = this.H;
                } else {
                    i18 = 0;
                }
                int i314 = i18 - iArr[1];
                iMin -= Math.max(0, i314);
                iArr[1] = Math.max(0, -i314);
                if (zV) {
                    w3 w3Var12 = (w3) this.f695t.getLayoutParams();
                    int measuredWidth8 = iMin - this.f695t.getMeasuredWidth();
                    int measuredHeight6 = this.f695t.getMeasuredHeight() + paddingTop;
                    this.f695t.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i19 = measuredWidth8 - this.I;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) w3Var12).bottomMargin;
                } else {
                    i19 = iMin;
                }
                if (zV2) {
                    int i315 = paddingTop + ((ViewGroup.MarginLayoutParams) ((w3) this.f696u.getLayoutParams())).topMargin;
                    this.f696u.layout(iMin - this.f696u.getMeasuredWidth(), i315, iMin, this.f696u.getMeasuredHeight() + i315);
                    i20 = iMin - this.I;
                } else {
                    i20 = iMin;
                }
                if (z8) {
                    iMin = Math.min(i19, i20);
                }
            } else {
                if (z8) {
                    i15 = this.H;
                } else {
                    i15 = 0;
                }
                int i316 = i15 - iArr[0];
                iMax += Math.max(0, i316);
                iArr[0] = Math.max(0, -i316);
                if (zV) {
                    w3 w3Var13 = (w3) this.f695t.getLayoutParams();
                    int measuredWidth9 = this.f695t.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f695t.getMeasuredHeight() + paddingTop;
                    this.f695t.layout(iMax, paddingTop, measuredWidth9, measuredHeight7);
                    i16 = measuredWidth9 + this.I;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) w3Var13).bottomMargin;
                } else {
                    i16 = iMax;
                }
                if (zV2) {
                    int i317 = paddingTop + ((ViewGroup.MarginLayoutParams) ((w3) this.f696u.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.f696u.getMeasuredWidth() + iMax;
                    this.f696u.layout(iMax, i317, measuredWidth10, this.f696u.getMeasuredHeight() + i317);
                    i17 = measuredWidth10 + this.I;
                } else {
                    i17 = iMax;
                }
                if (z8) {
                    iMax = Math.max(i16, i17);
                }
            }
        }
        arrayList = this.V;
        a(3, arrayList);
        size = arrayList.size();
        iR2 = iMax;
        while (i25 < size) {
            iR2 = r((View) arrayList.get(i25), iR2, iMin2, iArr);
        }
        i26 = iMin2;
        a(5, arrayList);
        size2 = arrayList.size();
        while (i27 < size2) {
            iMin = s((View) arrayList.get(i27), iMin, i26, iArr);
        }
        a(1, arrayList);
        int i318 = iArr[0];
        i28 = iArr[1];
        size3 = arrayList.size();
        i29 = i318;
        i30 = 0;
        measuredWidth = 0;
        while (i30 < size3) {
            View view3 = (View) arrayList.get(i30);
            w3 w3Var14 = (w3) view3.getLayoutParams();
            int i42 = ((ViewGroup.MarginLayoutParams) w3Var14).leftMargin - i29;
            int i43 = ((ViewGroup.MarginLayoutParams) w3Var14).rightMargin - i28;
            int iMax7 = Math.max(0, i42);
            int iMax8 = Math.max(0, i43);
            int iMax9 = Math.max(0, -i42);
            int iMax10 = Math.max(0, -i43);
            measuredWidth += view3.getMeasuredWidth() + iMax7 + iMax8;
            i30++;
            i28 = iMax10;
            i29 = iMax9;
        }
        i32 = ((((width - i14) - paddingRight) / 2) + i14) - (measuredWidth / 2);
        i33 = measuredWidth + i32;
        if (i32 >= iR2) {
            if (i33 > iMin) {
                iR2 = i32 - (i33 - iMin);
            } else {
                iR2 = i32;
            }
        }
        size4 = arrayList.size();
        while (i31 < size4) {
            iR2 = r((View) arrayList.get(i31), iR2, i26, iArr);
        }
        arrayList.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        int iL;
        int iMax;
        int iCombineMeasuredStates;
        int iL2;
        int iCombineMeasuredStates2;
        int iMax2;
        int iM;
        boolean zA = g4.a(this);
        int i11 = !zA ? 1 : 0;
        int i12 = 0;
        if (v(this.f697v)) {
            u(this.f697v, i9, 0, i10, this.G);
            iL = l(this.f697v) + this.f697v.getMeasuredWidth();
            iMax = Math.max(0, m(this.f697v) + this.f697v.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f697v.getMeasuredState());
        } else {
            iL = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (v(this.z)) {
            u(this.z, i9, 0, i10, this.G);
            iL = l(this.z) + this.z.getMeasuredWidth();
            iMax = Math.max(iMax, m(this.z) + this.z.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.z.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iL);
        int iMax4 = Math.max(0, currentContentInsetStart - iL);
        int[] iArr = this.f682a0;
        iArr[zA ? 1 : 0] = iMax4;
        if (v(this.f694s)) {
            u(this.f694s, i9, iMax3, i10, this.G);
            iL2 = l(this.f694s) + this.f694s.getMeasuredWidth();
            iMax = Math.max(iMax, m(this.f694s) + this.f694s.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f694s.getMeasuredState());
        } else {
            iL2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = Math.max(currentContentInsetEnd, iL2) + iMax3;
        iArr[i11] = Math.max(0, currentContentInsetEnd - iL2);
        if (v(this.A)) {
            iMax5 += t(this.A, i9, iMax5, i10, 0, iArr);
            iMax = Math.max(iMax, m(this.A) + this.A.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.A.getMeasuredState());
        }
        if (v(this.f698w)) {
            iMax5 += t(this.f698w, i9, iMax5, i10, 0, iArr);
            iMax = Math.max(iMax, m(this.f698w) + this.f698w.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f698w.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (((w3) childAt.getLayoutParams()).f5559b == 0 && v(childAt)) {
                iMax5 += t(childAt, i9, iMax5, i10, 0, iArr);
                iMax = Math.max(iMax, m(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i14 = this.J + this.K;
        int i15 = this.H + this.I;
        if (v(this.f695t)) {
            t(this.f695t, i9, iMax5 + i15, i10, i14, iArr);
            int iL3 = l(this.f695t) + this.f695t.getMeasuredWidth();
            iM = m(this.f695t) + this.f695t.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f695t.getMeasuredState());
            iMax2 = iL3;
        } else {
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
            iM = 0;
        }
        if (v(this.f696u)) {
            iMax2 = Math.max(iMax2, t(this.f696u, i9, iMax5 + i15, i10, iM + i14, iArr));
            iM += m(this.f696u) + this.f696u.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f696u.getMeasuredState());
        }
        int iMax6 = Math.max(iMax, iM);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax6;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + iMax5 + iMax2, getSuggestedMinimumWidth()), i9, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i10, iCombineMeasuredStates2 << 16);
        if (!this.f692k0) {
            i12 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i16 = 0; i16 < childCount2; i16++) {
            View childAt2 = getChildAt(i16);
            if (v(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i12 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i12);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof y3)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        y3 y3Var = (y3) parcelable;
        super.onRestoreInstanceState(y3Var.f10743s);
        ActionMenuView actionMenuView = this.f694s;
        o oVar = actionMenuView != null ? actionMenuView.H : null;
        int i9 = y3Var.f5586u;
        if (i9 != 0 && this.f689h0 != null && oVar != null && (menuItemFindItem = oVar.findItem(i9)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (y3Var.f5587v) {
            f fVar = this.f693l0;
            removeCallbacks(fVar);
            post(fVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i9) {
        int i10;
        super.onRtlPropertiesChanged(i9);
        d();
        w2 w2Var = this.L;
        boolean z = i9 == 1;
        if (z == w2Var.f5557g) {
            return;
        }
        w2Var.f5557g = z;
        if (!w2Var.f5558h) {
            w2Var.f5551a = w2Var.f5555e;
            w2Var.f5552b = w2Var.f5556f;
            return;
        }
        if (z) {
            int i11 = w2Var.f5554d;
            if (i11 == Integer.MIN_VALUE) {
                i11 = w2Var.f5555e;
            }
            w2Var.f5551a = i11;
            i10 = w2Var.f5553c;
            if (i10 == Integer.MIN_VALUE) {
                i10 = w2Var.f5556f;
            }
        } else {
            int i12 = w2Var.f5553c;
            if (i12 == Integer.MIN_VALUE) {
                i12 = w2Var.f5555e;
            }
            w2Var.f5551a = i12;
            i10 = w2Var.f5554d;
            if (i10 == Integer.MIN_VALUE) {
                i10 = w2Var.f5556f;
            }
        }
        w2Var.f5552b = i10;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        q qVar;
        y3 y3Var = new y3(super.onSaveInstanceState());
        v3 v3Var = this.f689h0;
        if (v3Var != null && (qVar = v3Var.f5540t) != null) {
            y3Var.f5586u = qVar.f5104a;
        }
        y3Var.f5587v = q();
        return y3Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.T = false;
        }
        if (!this.T) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.T = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.T = false;
        }
        return true;
    }

    public final boolean p(View view) {
        return view.getParent() == this || this.W.contains(view);
    }

    public final boolean q() {
        m mVar;
        ActionMenuView actionMenuView = this.f694s;
        return (actionMenuView == null || (mVar = actionMenuView.L) == null || !mVar.k()) ? false : true;
    }

    public final int r(View view, int i9, int i10, int[] iArr) {
        w3 w3Var = (w3) view.getLayoutParams();
        int i11 = ((ViewGroup.MarginLayoutParams) w3Var).leftMargin - iArr[0];
        int iMax = Math.max(0, i11) + i9;
        iArr[0] = Math.max(0, -i11);
        int iK = k(view, i10);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iK, iMax + measuredWidth, view.getMeasuredHeight() + iK);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) w3Var).rightMargin + iMax;
    }

    public final int s(View view, int i9, int i10, int[] iArr) {
        w3 w3Var = (w3) view.getLayoutParams();
        int i11 = ((ViewGroup.MarginLayoutParams) w3Var).rightMargin - iArr[1];
        int iMax = i9 - Math.max(0, i11);
        iArr[1] = Math.max(0, -i11);
        int iK = k(view, i10);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iK, iMax, view.getMeasuredHeight() + iK);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) w3Var).leftMargin);
    }

    public void setCollapseContentDescription(int i9) {
        setCollapseContentDescription(i9 != 0 ? getContext().getText(i9) : null);
    }

    public void setCollapseIcon(int i9) {
        setCollapseIcon(h.n(getContext(), i9));
    }

    public void setCollapsible(boolean z) {
        this.f692k0 = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i9) {
        if (i9 < 0) {
            i9 = Integer.MIN_VALUE;
        }
        if (i9 != this.N) {
            this.N = i9;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i9) {
        if (i9 < 0) {
            i9 = Integer.MIN_VALUE;
        }
        if (i9 != this.M) {
            this.M = i9;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i9) {
        setLogo(h.n(getContext(), i9));
    }

    public void setLogoDescription(int i9) {
        setLogoDescription(getContext().getText(i9));
    }

    public void setNavigationContentDescription(int i9) {
        setNavigationContentDescription(i9 != 0 ? getContext().getText(i9) : null);
    }

    public void setNavigationIcon(int i9) {
        setNavigationIcon(h.n(getContext(), i9));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.f697v.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(x3 x3Var) {
        this.f685d0 = x3Var;
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.f694s.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i9) {
        if (this.C != i9) {
            this.C = i9;
            if (i9 == 0) {
                this.B = getContext();
            } else {
                this.B = new ContextThemeWrapper(getContext(), i9);
            }
        }
    }

    public void setSubtitle(int i9) {
        setSubtitle(getContext().getText(i9));
    }

    public void setSubtitleTextColor(int i9) {
        setSubtitleTextColor(ColorStateList.valueOf(i9));
    }

    public void setTitle(int i9) {
        setTitle(getContext().getText(i9));
    }

    public void setTitleMarginBottom(int i9) {
        this.K = i9;
        requestLayout();
    }

    public void setTitleMarginEnd(int i9) {
        this.I = i9;
        requestLayout();
    }

    public void setTitleMarginStart(int i9) {
        this.H = i9;
        requestLayout();
    }

    public void setTitleMarginTop(int i9) {
        this.J = i9;
        requestLayout();
    }

    public void setTitleTextColor(int i9) {
        setTitleTextColor(ColorStateList.valueOf(i9));
    }

    public final int t(View view, int i9, int i10, int i11, int i12, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i13 = marginLayoutParams.leftMargin - iArr[0];
        int i14 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i14) + Math.max(0, i13);
        iArr[0] = Math.max(0, -i13);
        iArr[1] = Math.max(0, -i14);
        view.measure(ViewGroup.getChildMeasureSpec(i9, getPaddingRight() + getPaddingLeft() + iMax + i10, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i11, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i12, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void u(View view, int i9, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i9, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i10, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i11, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i12 >= 0) {
            if (mode != 0) {
                i12 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i12);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean v(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public final boolean w() {
        m mVar;
        ActionMenuView actionMenuView = this.f694s;
        return (actionMenuView == null || (mVar = actionMenuView.L) == null || !mVar.l()) ? false : true;
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.O = 8388627;
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.f682a0 = new int[2];
        int i10 = 4;
        this.f683b0 = new r(new androidx.activity.b(i10, this));
        this.f684c0 = new ArrayList();
        this.f686e0 = new g0(6, this);
        this.f693l0 = new f(i10, this);
        Context context2 = getContext();
        int[] iArr = c.a.f2377y;
        e eVarY = e.y(context2, attributeSet, iArr, R.attr.toolbarStyle);
        y0.o(this, context, iArr, attributeSet, (TypedArray) eVarY.f3640u, R.attr.toolbarStyle);
        this.D = eVarY.s(28, 0);
        this.E = eVarY.s(19, 0);
        this.O = ((TypedArray) eVarY.f3640u).getInteger(0, 8388627);
        this.F = ((TypedArray) eVarY.f3640u).getInteger(2, 48);
        int iK = eVarY.k(22, 0);
        iK = eVarY.v(27) ? eVarY.k(27, iK) : iK;
        this.K = iK;
        this.J = iK;
        this.I = iK;
        this.H = iK;
        int iK2 = eVarY.k(25, -1);
        if (iK2 >= 0) {
            this.H = iK2;
        }
        int iK3 = eVarY.k(24, -1);
        if (iK3 >= 0) {
            this.I = iK3;
        }
        int iK4 = eVarY.k(26, -1);
        if (iK4 >= 0) {
            this.J = iK4;
        }
        int iK5 = eVarY.k(23, -1);
        if (iK5 >= 0) {
            this.K = iK5;
        }
        this.G = eVarY.l(13, -1);
        int iK6 = eVarY.k(9, Integer.MIN_VALUE);
        int iK7 = eVarY.k(5, Integer.MIN_VALUE);
        int iL = eVarY.l(7, 0);
        int iL2 = eVarY.l(8, 0);
        d();
        w2 w2Var = this.L;
        w2Var.f5558h = false;
        if (iL != Integer.MIN_VALUE) {
            w2Var.f5555e = iL;
            w2Var.f5551a = iL;
        }
        if (iL2 != Integer.MIN_VALUE) {
            w2Var.f5556f = iL2;
            w2Var.f5552b = iL2;
        }
        if (iK6 != Integer.MIN_VALUE || iK7 != Integer.MIN_VALUE) {
            w2Var.a(iK6, iK7);
        }
        this.M = eVarY.k(10, Integer.MIN_VALUE);
        this.N = eVarY.k(6, Integer.MIN_VALUE);
        this.f699x = eVarY.m(4);
        this.f700y = eVarY.u(3);
        CharSequence charSequenceU = eVarY.u(21);
        if (!TextUtils.isEmpty(charSequenceU)) {
            setTitle(charSequenceU);
        }
        CharSequence charSequenceU2 = eVarY.u(18);
        if (!TextUtils.isEmpty(charSequenceU2)) {
            setSubtitle(charSequenceU2);
        }
        this.B = getContext();
        setPopupTheme(eVarY.s(17, 0));
        Drawable drawableM = eVarY.m(16);
        if (drawableM != null) {
            setNavigationIcon(drawableM);
        }
        CharSequence charSequenceU3 = eVarY.u(15);
        if (!TextUtils.isEmpty(charSequenceU3)) {
            setNavigationContentDescription(charSequenceU3);
        }
        Drawable drawableM2 = eVarY.m(11);
        if (drawableM2 != null) {
            setLogo(drawableM2);
        }
        CharSequence charSequenceU4 = eVarY.u(12);
        if (!TextUtils.isEmpty(charSequenceU4)) {
            setLogoDescription(charSequenceU4);
        }
        if (eVarY.v(29)) {
            setTitleTextColor(eVarY.j(29));
        }
        if (eVarY.v(20)) {
            setSubtitleTextColor(eVarY.j(20));
        }
        if (eVarY.v(14)) {
            n(eVarY.s(14, 0));
        }
        eVarY.z();
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        a0 a0Var = this.z;
        if (a0Var != null) {
            a0Var.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.z.setImageDrawable(drawable);
        } else {
            a0 a0Var = this.z;
            if (a0Var != null) {
                a0Var.setImageDrawable(this.f699x);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f698w == null) {
                this.f698w = new c0(getContext(), null, 0);
            }
            if (!p(this.f698w)) {
                b(this.f698w, true);
            }
        } else {
            c0 c0Var = this.f698w;
            if (c0Var != null && p(c0Var)) {
                removeView(this.f698w);
                this.W.remove(this.f698w);
            }
        }
        c0 c0Var2 = this.f698w;
        if (c0Var2 != null) {
            c0Var2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f698w == null) {
            this.f698w = new c0(getContext(), null, 0);
        }
        c0 c0Var = this.f698w;
        if (c0Var != null) {
            c0Var.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        a0 a0Var = this.f697v;
        if (a0Var != null) {
            a0Var.setContentDescription(charSequence);
            q4.a.A0(this.f697v, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!p(this.f697v)) {
                b(this.f697v, true);
            }
        } else {
            a0 a0Var = this.f697v;
            if (a0Var != null && p(a0Var)) {
                removeView(this.f697v);
                this.W.remove(this.f697v);
            }
        }
        a0 a0Var2 = this.f697v;
        if (a0Var2 != null) {
            a0Var2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            f1 f1Var = this.f696u;
            if (f1Var != null && p(f1Var)) {
                removeView(this.f696u);
                this.W.remove(this.f696u);
            }
        } else {
            if (this.f696u == null) {
                Context context = getContext();
                f1 f1Var2 = new f1(context, null);
                this.f696u = f1Var2;
                f1Var2.setSingleLine();
                this.f696u.setEllipsize(TextUtils.TruncateAt.END);
                int i9 = this.E;
                if (i9 != 0) {
                    this.f696u.setTextAppearance(context, i9);
                }
                ColorStateList colorStateList = this.S;
                if (colorStateList != null) {
                    this.f696u.setTextColor(colorStateList);
                }
            }
            if (!p(this.f696u)) {
                b(this.f696u, true);
            }
        }
        f1 f1Var3 = this.f696u;
        if (f1Var3 != null) {
            f1Var3.setText(charSequence);
        }
        this.Q = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.S = colorStateList;
        f1 f1Var = this.f696u;
        if (f1Var != null) {
            f1Var.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            f1 f1Var = this.f695t;
            if (f1Var != null && p(f1Var)) {
                removeView(this.f695t);
                this.W.remove(this.f695t);
            }
        } else {
            if (this.f695t == null) {
                Context context = getContext();
                f1 f1Var2 = new f1(context, null);
                this.f695t = f1Var2;
                f1Var2.setSingleLine();
                this.f695t.setEllipsize(TextUtils.TruncateAt.END);
                int i9 = this.D;
                if (i9 != 0) {
                    this.f695t.setTextAppearance(context, i9);
                }
                ColorStateList colorStateList = this.R;
                if (colorStateList != null) {
                    this.f695t.setTextColor(colorStateList);
                }
            }
            if (!p(this.f695t)) {
                b(this.f695t, true);
            }
        }
        f1 f1Var3 = this.f695t;
        if (f1Var3 != null) {
            f1Var3.setText(charSequence);
        }
        this.P = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.R = colorStateList;
        f1 f1Var = this.f695t;
        if (f1Var != null) {
            f1Var.setTextColor(colorStateList);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }
}

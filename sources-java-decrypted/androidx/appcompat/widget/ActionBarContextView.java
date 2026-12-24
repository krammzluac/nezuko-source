package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.nezukosamp.game.R;
import i.e0;
import i.o;
import j.g4;
import j.m;
import j7.h;
import java.util.WeakHashMap;
import r2.h0;
import r2.i1;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends ViewGroup {
    public CharSequence A;
    public CharSequence B;
    public View C;
    public View D;
    public View E;
    public LinearLayout F;
    public TextView G;
    public TextView H;
    public final int I;
    public final int J;
    public boolean K;
    public final int L;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final j.a f627s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Context f628t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ActionMenuView f629u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public m f630v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f631w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public i1 f632x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f633y;
    public boolean z;

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        int resourceId;
        super(context, attributeSet, R.attr.actionModeStyle);
        this.f627s = new j.a(this);
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f628t = context;
        } else {
            this.f628t = new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.a.f2356d, R.attr.actionModeStyle, 0);
        Drawable drawable = (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(0) : h.n(context, resourceId);
        WeakHashMap weakHashMap = y0.f7923a;
        h0.q(this, drawable);
        this.I = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.J = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.f631w = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
        this.L = typedArrayObtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static int f(View view, int i9, int i10) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i9, Integer.MIN_VALUE), i10);
        return Math.max(0, i9 - view.getMeasuredWidth());
    }

    public static int j(View view, int i9, int i10, int i11, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i12 = ((i11 - measuredHeight) / 2) + i10;
        if (z) {
            view.layout(i9 - measuredWidth, i12, i9, measuredHeight + i12);
        } else {
            view.layout(i9, i12, i9 + measuredWidth, measuredHeight + i12);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0073  */
    /* JADX WARN: Code duplicated, block: B:21:0x008b  */
    public final void c(h.c cVar) {
        View viewInflate;
        m mVar;
        m mVar2;
        e0 e0Var;
        e0 e0Var2;
        j.h hVar;
        View view = this.C;
        if (view != null) {
            if (view.getParent() == null) {
                viewInflate = this.C;
            }
            View viewFindViewById = this.C.findViewById(R.id.action_mode_close_button);
            this.D = viewFindViewById;
            viewFindViewById.setOnClickListener(new j.c(this, cVar));
            o oVarD = cVar.d();
            mVar = this.f630v;
            if (mVar != null) {
                mVar.i();
                hVar = mVar.L;
                if (hVar != null && hVar.b()) {
                    hVar.f5031j.dismiss();
                }
            }
            m mVar3 = new m(getContext());
            this.f630v = mVar3;
            mVar3.D = true;
            mVar3.E = true;
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
            oVarD.b(this.f630v, this.f628t);
            mVar2 = this.f630v;
            e0Var = mVar2.z;
            if (e0Var == null) {
                e0 e0Var3 = (e0) mVar2.f5408v.inflate(mVar2.f5410x, (ViewGroup) this, false);
                mVar2.z = e0Var3;
                e0Var3.c(mVar2.f5407u);
                mVar2.h();
            }
            e0Var2 = mVar2.z;
            if (e0Var != e0Var2) {
                ((ActionMenuView) e0Var2).setPresenter(mVar2);
            }
            ActionMenuView actionMenuView = (ActionMenuView) e0Var2;
            this.f629u = actionMenuView;
            WeakHashMap weakHashMap = y0.f7923a;
            h0.q(actionMenuView, null);
            addView(this.f629u, layoutParams);
        }
        viewInflate = LayoutInflater.from(getContext()).inflate(this.L, (ViewGroup) this, false);
        this.C = viewInflate;
        addView(viewInflate);
        View viewFindViewById2 = this.C.findViewById(R.id.action_mode_close_button);
        this.D = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new j.c(this, cVar));
        o oVarD2 = cVar.d();
        mVar = this.f630v;
        if (mVar != null) {
            mVar.i();
            hVar = mVar.L;
            if (hVar != null) {
                hVar.f5031j.dismiss();
            }
        }
        m mVar4 = new m(getContext());
        this.f630v = mVar4;
        mVar4.D = true;
        mVar4.E = true;
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-2, -1);
        oVarD2.b(this.f630v, this.f628t);
        mVar2 = this.f630v;
        e0Var = mVar2.z;
        if (e0Var == null) {
            e0 e0Var4 = (e0) mVar2.f5408v.inflate(mVar2.f5410x, (ViewGroup) this, false);
            mVar2.z = e0Var4;
            e0Var4.c(mVar2.f5407u);
            mVar2.h();
        }
        e0Var2 = mVar2.z;
        if (e0Var != e0Var2) {
            ((ActionMenuView) e0Var2).setPresenter(mVar2);
        }
        ActionMenuView actionMenuView2 = (ActionMenuView) e0Var2;
        this.f629u = actionMenuView2;
        WeakHashMap weakHashMap2 = y0.f7923a;
        h0.q(actionMenuView2, null);
        addView(this.f629u, layoutParams2);
    }

    public final void d() {
        if (this.F == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.F = linearLayout;
            this.G = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.H = (TextView) this.F.findViewById(R.id.action_bar_subtitle);
            int i9 = this.I;
            if (i9 != 0) {
                this.G.setTextAppearance(getContext(), i9);
            }
            int i10 = this.J;
            if (i10 != 0) {
                this.H.setTextAppearance(getContext(), i10);
            }
        }
        this.G.setText(this.A);
        this.H.setText(this.B);
        boolean z = !TextUtils.isEmpty(this.A);
        boolean z8 = !TextUtils.isEmpty(this.B);
        this.H.setVisibility(z8 ? 0 : 8);
        this.F.setVisibility((z || z8) ? 0 : 8);
        if (this.F.getParent() == null) {
            addView(this.F);
        }
    }

    public final void e() {
        removeAllViews();
        this.E = null;
        this.f629u = null;
        this.f630v = null;
        View view = this.D;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final void onConfigurationChanged(Configuration configuration) {
        int i9;
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, c.a.f2353a, R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        m mVar = this.f630v;
        if (mVar != null) {
            Configuration configuration2 = mVar.f5406t.getResources().getConfiguration();
            int i10 = configuration2.screenWidthDp;
            int i11 = configuration2.screenHeightDp;
            if (configuration2.smallestScreenWidthDp > 600 || i10 > 600 || ((i10 > 960 && i11 > 720) || (i10 > 720 && i11 > 960))) {
                i9 = 5;
            } else if (i10 >= 500 || ((i10 > 640 && i11 > 480) || (i10 > 480 && i11 > 640))) {
                i9 = 4;
            } else {
                i9 = i10 >= 360 ? 3 : 2;
            }
            mVar.H = i9;
            o oVar = mVar.f5407u;
            if (oVar != null) {
                oVar.p(true);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.f632x != null ? this.f627s.f5271b : getVisibility();
    }

    public int getContentHeight() {
        return this.f631w;
    }

    public CharSequence getSubtitle() {
        return this.B;
    }

    public CharSequence getTitle() {
        return this.A;
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.z = false;
        }
        if (!this.z) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.z = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.z = false;
        }
        return true;
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f633y = false;
        }
        if (!this.f633y) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f633y = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f633y = false;
        }
        return true;
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i9) {
        if (i9 != getVisibility()) {
            i1 i1Var = this.f632x;
            if (i1Var != null) {
                i1Var.b();
            }
            super.setVisibility(i9);
        }
    }

    public final i1 l(long j5, int i9) {
        i1 i1Var = this.f632x;
        if (i1Var != null) {
            i1Var.b();
        }
        j.a aVar = this.f627s;
        if (i9 != 0) {
            i1 i1VarA = y0.a(this);
            i1VarA.a(0.0f);
            i1VarA.c(j5);
            aVar.f5272c.f632x = i1VarA;
            aVar.f5271b = i9;
            i1VarA.d(aVar);
            return i1VarA;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        i1 i1VarA2 = y0.a(this);
        i1VarA2.a(1.0f);
        i1VarA2.c(j5);
        aVar.f5272c.f632x = i1VarA2;
        aVar.f5271b = i9;
        i1VarA2.d(aVar);
        return i1VarA2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m mVar = this.f630v;
        if (mVar != null) {
            mVar.i();
            j.h hVar = this.f630v.L;
            if (hVar == null || !hVar.b()) {
                return;
            }
            hVar.f5031j.dismiss();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        boolean zA = g4.a(this);
        int paddingRight = zA ? (i11 - i9) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i12 - i10) - getPaddingTop()) - getPaddingBottom();
        View view = this.C;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.C.getLayoutParams();
            int i13 = zA ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i14 = zA ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i15 = zA ? paddingRight - i13 : paddingRight + i13;
            int iJ = j(this.C, i15, paddingTop, paddingTop2, zA) + i15;
            paddingRight = zA ? iJ - i14 : iJ + i14;
        }
        LinearLayout linearLayout = this.F;
        if (linearLayout != null && this.E == null && linearLayout.getVisibility() != 8) {
            paddingRight += j(this.F, paddingRight, paddingTop, paddingTop2, zA);
        }
        View view2 = this.E;
        if (view2 != null) {
            j(view2, paddingRight, paddingTop, paddingTop2, zA);
        }
        int paddingLeft = zA ? getPaddingLeft() : (i11 - i9) - getPaddingRight();
        ActionMenuView actionMenuView = this.f629u;
        if (actionMenuView != null) {
            j(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zA);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        if (View.MeasureSpec.getMode(i9) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i10) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i9);
        int size2 = this.f631w;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i10);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.C;
        if (view != null) {
            int iF = f(view, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.C.getLayoutParams();
            paddingLeft = iF - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f629u;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = f(this.f629u, paddingLeft, iMakeMeasureSpec);
        }
        LinearLayout linearLayout = this.F;
        if (linearLayout != null && this.E == null) {
            if (this.K) {
                this.F.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.F.getMeasuredWidth();
                boolean z = measuredWidth <= paddingLeft;
                if (z) {
                    paddingLeft -= measuredWidth;
                }
                this.F.setVisibility(z ? 0 : 8);
            } else {
                paddingLeft = f(linearLayout, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view2 = this.E;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i11 = layoutParams.width;
            int i12 = i11 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i11 >= 0) {
                paddingLeft = Math.min(i11, paddingLeft);
            }
            int i13 = layoutParams.height;
            int i14 = i13 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i13 >= 0) {
                iMin = Math.min(i13, iMin);
            }
            this.E.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i12), View.MeasureSpec.makeMeasureSpec(iMin, i14));
        }
        if (this.f631w <= 0) {
            int childCount = getChildCount();
            size2 = 0;
            for (int i15 = 0; i15 < childCount; i15++) {
                int measuredHeight = getChildAt(i15).getMeasuredHeight() + paddingBottom;
                if (measuredHeight > size2) {
                    size2 = measuredHeight;
                }
            }
        }
        setMeasuredDimension(size, size2);
    }

    public void setContentHeight(int i9) {
        this.f631w = i9;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.E;
        if (view2 != null) {
            removeView(view2);
        }
        this.E = view;
        if (view != null && (linearLayout = this.F) != null) {
            removeView(linearLayout);
            this.F = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.B = charSequence;
        d();
    }

    public void setTitle(CharSequence charSequence) {
        this.A = charSequence;
        d();
        y0.q(this, charSequence);
    }

    public void setTitleOptional(boolean z) {
        if (z != this.K) {
            requestLayout();
        }
        this.K = z;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}

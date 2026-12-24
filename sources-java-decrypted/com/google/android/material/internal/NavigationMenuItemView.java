package com.google.android.material.internal;

import a5.a;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import i.d0;
import i.q;
import j.b2;
import j2.i;
import j2.p;
import java.util.WeakHashMap;
import l2.b;
import m5.d;
import r2.h0;
import r2.y0;
import s4.h;

/* JADX INFO: loaded from: classes.dex */
public class NavigationMenuItemView extends d implements d0 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final int[] f3402a0 = {R.attr.state_checked};
    public int N;
    public boolean O;
    public boolean P;
    public final CheckedTextView Q;
    public FrameLayout R;
    public q S;
    public ColorStateList T;
    public boolean U;
    public Drawable V;
    public final a W;

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar = new a(3, this);
        this.W = aVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(com.nezukosamp.game.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(com.nezukosamp.game.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(com.nezukosamp.game.R.id.design_menu_item_text);
        this.Q = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        y0.p(checkedTextView, aVar);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.R == null) {
                this.R = (FrameLayout) ((ViewStub) findViewById(com.nezukosamp.game.R.id.design_menu_item_action_area_stub)).inflate();
            }
            this.R.removeAllViews();
            this.R.addView(view);
        }
    }

    @Override // i.d0
    public final void e(q qVar) {
        b2 b2Var;
        int i9;
        StateListDrawable stateListDrawable;
        this.S = qVar;
        int i10 = qVar.f5104a;
        if (i10 > 0) {
            setId(i10);
        }
        setVisibility(qVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(com.nezukosamp.game.R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(f3402a0, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            WeakHashMap weakHashMap = y0.f7923a;
            h0.q(this, stateListDrawable);
        }
        setCheckable(qVar.isCheckable());
        setChecked(qVar.isChecked());
        setEnabled(qVar.isEnabled());
        setTitle(qVar.f5108e);
        setIcon(qVar.getIcon());
        setActionView(qVar.getActionView());
        setContentDescription(qVar.f5120q);
        q4.a.A0(this, qVar.f5121r);
        q qVar2 = this.S;
        CharSequence charSequence = qVar2.f5108e;
        CheckedTextView checkedTextView = this.Q;
        if (charSequence == null && qVar2.getIcon() == null && this.S.getActionView() != null) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.R;
            if (frameLayout == null) {
                return;
            }
            b2Var = (b2) frameLayout.getLayoutParams();
            i9 = -1;
        } else {
            checkedTextView.setVisibility(0);
            FrameLayout frameLayout2 = this.R;
            if (frameLayout2 == null) {
                return;
            }
            b2Var = (b2) frameLayout2.getLayoutParams();
            i9 = -2;
        }
        ((LinearLayout.LayoutParams) b2Var).width = i9;
        this.R.setLayoutParams(b2Var);
    }

    @Override // i.d0
    public q getItemData() {
        return this.S;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i9) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i9 + 1);
        q qVar = this.S;
        if (qVar != null && qVar.isCheckable() && this.S.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3402a0);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.P != z) {
            this.P = z;
            this.W.h(this.Q, 2048);
        }
    }

    public void setChecked(boolean z) {
        refreshDrawableState();
        CheckedTextView checkedTextView = this.Q;
        checkedTextView.setChecked(z);
        checkedTextView.setTypeface(checkedTextView.getTypeface(), z ? 1 : 0);
    }

    public void setHorizontalPadding(int i9) {
        setPadding(i9, getPaddingTop(), i9, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.U) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = h.s0(drawable).mutate();
                b.h(drawable, this.T);
            }
            int i9 = this.N;
            drawable.setBounds(0, 0, i9, i9);
        } else if (this.O) {
            if (this.V == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = p.f5652a;
                Drawable drawableA = i.a(resources, com.nezukosamp.game.R.drawable.navigation_empty_icon, theme);
                this.V = drawableA;
                if (drawableA != null) {
                    int i10 = this.N;
                    drawableA.setBounds(0, 0, i10, i10);
                }
            }
            drawable = this.V;
        }
        v2.q.e(this.Q, drawable, null, null, null);
    }

    public void setIconPadding(int i9) {
        this.Q.setCompoundDrawablePadding(i9);
    }

    public void setIconSize(int i9) {
        this.N = i9;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.T = colorStateList;
        this.U = colorStateList != null;
        q qVar = this.S;
        if (qVar != null) {
            setIcon(qVar.getIcon());
        }
    }

    public void setMaxLines(int i9) {
        this.Q.setMaxLines(i9);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.O = z;
    }

    public void setTextAppearance(int i9) {
        q4.a.z0(this.Q, i9);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.Q.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.Q.setText(charSequence);
    }
}

package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import d5.a;
import d5.c;
import j.s;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import l2.b;
import m5.k;
import r2.i0;
import r2.y0;
import s4.h;
import s5.j;
import s5.v;
import v2.q;
import v4.d;
import w4.c6;
import y3.z;

/* JADX INFO: loaded from: classes.dex */
public class MaterialButton extends s implements Checkable, v {
    public static final int[] J = {R.attr.state_checkable};
    public static final int[] K = {R.attr.state_checked};
    public Drawable A;
    public String B;
    public int C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public int I;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final c f3306v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final LinkedHashSet f3307w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public a f3308x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public PorterDuff.Mode f3309y;
    public ColorStateList z;

    public MaterialButton(Context context, AttributeSet attributeSet) {
        super(w5.a.a(context, attributeSet, com.nezukosamp.game.R.attr.materialButtonStyle, com.nezukosamp.game.R.style.Widget_MaterialComponents_Button), attributeSet, com.nezukosamp.game.R.attr.materialButtonStyle);
        this.f3307w = new LinkedHashSet();
        this.G = false;
        this.H = false;
        Context context2 = getContext();
        TypedArray typedArrayE = k.e(context2, attributeSet, y4.a.f10830l, com.nezukosamp.game.R.attr.materialButtonStyle, com.nezukosamp.game.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.F = typedArrayE.getDimensionPixelSize(12, 0);
        int i9 = typedArrayE.getInt(15, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f3309y = d.Z(i9, mode);
        this.z = c6.l(getContext(), typedArrayE, 14);
        this.A = c6.p(getContext(), typedArrayE, 10);
        this.I = typedArrayE.getInteger(11, 1);
        this.C = typedArrayE.getDimensionPixelSize(13, 0);
        c cVar = new c(this, s5.k.b(context2, attributeSet, com.nezukosamp.game.R.attr.materialButtonStyle, com.nezukosamp.game.R.style.Widget_MaterialComponents_Button).a());
        this.f3306v = cVar;
        cVar.f3993c = typedArrayE.getDimensionPixelOffset(1, 0);
        cVar.f3994d = typedArrayE.getDimensionPixelOffset(2, 0);
        cVar.f3995e = typedArrayE.getDimensionPixelOffset(3, 0);
        cVar.f3996f = typedArrayE.getDimensionPixelOffset(4, 0);
        if (typedArrayE.hasValue(8)) {
            int dimensionPixelSize = typedArrayE.getDimensionPixelSize(8, -1);
            cVar.f3997g = dimensionPixelSize;
            float f9 = dimensionPixelSize;
            j jVarE = cVar.f3992b.e();
            jVarE.f8539e = new s5.a(f9);
            jVarE.f8540f = new s5.a(f9);
            jVarE.f8541g = new s5.a(f9);
            jVarE.f8542h = new s5.a(f9);
            cVar.c(jVarE.a());
            cVar.f4006p = true;
        }
        cVar.f3998h = typedArrayE.getDimensionPixelSize(20, 0);
        cVar.f3999i = d.Z(typedArrayE.getInt(7, -1), mode);
        cVar.f4000j = c6.l(getContext(), typedArrayE, 6);
        cVar.f4001k = c6.l(getContext(), typedArrayE, 19);
        cVar.f4002l = c6.l(getContext(), typedArrayE, 16);
        cVar.f4007q = typedArrayE.getBoolean(5, false);
        cVar.f4010t = typedArrayE.getDimensionPixelSize(9, 0);
        cVar.f4008r = typedArrayE.getBoolean(21, true);
        WeakHashMap weakHashMap = y0.f7923a;
        int iF = i0.f(this);
        int paddingTop = getPaddingTop();
        int iE = i0.e(this);
        int paddingBottom = getPaddingBottom();
        if (typedArrayE.hasValue(0)) {
            cVar.f4005o = true;
            setSupportBackgroundTintList(cVar.f4000j);
            setSupportBackgroundTintMode(cVar.f3999i);
        } else {
            cVar.e();
        }
        i0.k(this, iF + cVar.f3993c, paddingTop + cVar.f3995e, iE + cVar.f3994d, paddingBottom + cVar.f3996f);
        typedArrayE.recycle();
        setCompoundDrawablePadding(this.F);
        d(this.A != null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i9 = 0; i9 < lineCount; i9++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i9));
        }
        return (int) Math.ceil(fMax);
    }

    public final boolean a() {
        c cVar = this.f3306v;
        return cVar != null && cVar.f4007q;
    }

    public final boolean b() {
        c cVar = this.f3306v;
        return (cVar == null || cVar.f4005o) ? false : true;
    }

    public final void c() {
        int i9 = this.I;
        boolean z = true;
        if (i9 != 1 && i9 != 2) {
            z = false;
        }
        if (z) {
            q.e(this, this.A, null, null, null);
            return;
        }
        if (i9 == 3 || i9 == 4) {
            q.e(this, null, null, this.A, null);
        } else if (i9 == 16 || i9 == 32) {
            q.e(this, null, this.A, null, null);
        }
    }

    public final void d(boolean z) {
        Drawable drawable = this.A;
        if (drawable != null) {
            Drawable drawableMutate = h.s0(drawable).mutate();
            this.A = drawableMutate;
            b.h(drawableMutate, this.z);
            PorterDuff.Mode mode = this.f3309y;
            if (mode != null) {
                b.i(this.A, mode);
            }
            int intrinsicWidth = this.C;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.A.getIntrinsicWidth();
            }
            int intrinsicHeight = this.C;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.A.getIntrinsicHeight();
            }
            Drawable drawable2 = this.A;
            int i9 = this.D;
            int i10 = this.E;
            drawable2.setBounds(i9, i10, intrinsicWidth + i9, intrinsicHeight + i10);
            this.A.setVisible(true, z);
        }
        if (z) {
            c();
            return;
        }
        Drawable[] drawableArrA = q.a(this);
        Drawable drawable3 = drawableArrA[0];
        Drawable drawable4 = drawableArrA[1];
        Drawable drawable5 = drawableArrA[2];
        int i11 = this.I;
        if (((i11 == 1 || i11 == 2) && drawable3 != this.A) || (((i11 == 3 || i11 == 4) && drawable5 != this.A) || ((i11 == 16 || i11 == 32) && drawable4 != this.A))) {
            c();
        }
    }

    public final void e(int i9, int i10) {
        if (this.A == null || getLayout() == null) {
            return;
        }
        int i11 = this.I;
        if (!(i11 == 1 || i11 == 2) && i11 != 3 && i11 != 4) {
            if (i11 == 16 || i11 == 32) {
                this.D = 0;
                if (i11 == 16) {
                    this.E = 0;
                    d(false);
                    return;
                }
                int intrinsicHeight = this.C;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.A.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i10 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.F) - getPaddingBottom()) / 2);
                if (this.E != iMax) {
                    this.E = iMax;
                    d(false);
                }
                return;
            }
            return;
        }
        this.E = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i12 = this.I;
        if (i12 == 1 || i12 == 3 || ((i12 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i12 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.D = 0;
            d(false);
            return;
        }
        int intrinsicWidth = this.C;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.A.getIntrinsicWidth();
        }
        int textLayoutWidth = i9 - getTextLayoutWidth();
        WeakHashMap weakHashMap = y0.f7923a;
        int iE = (((textLayoutWidth - i0.e(this)) - intrinsicWidth) - this.F) - i0.f(this);
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            iE /= 2;
        }
        if ((i0.d(this) == 1) != (this.I == 4)) {
            iE = -iE;
        }
        if (this.D != iE) {
            this.D = iE;
            d(false);
        }
    }

    public String getA11yClassName() {
        if (TextUtils.isEmpty(this.B)) {
            return (a() ? CompoundButton.class : Button.class).getName();
        }
        return this.B;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (b()) {
            return this.f3306v.f3997g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.A;
    }

    public int getIconGravity() {
        return this.I;
    }

    public int getIconPadding() {
        return this.F;
    }

    public int getIconSize() {
        return this.C;
    }

    public ColorStateList getIconTint() {
        return this.z;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f3309y;
    }

    public int getInsetBottom() {
        return this.f3306v.f3996f;
    }

    public int getInsetTop() {
        return this.f3306v.f3995e;
    }

    public ColorStateList getRippleColor() {
        if (b()) {
            return this.f3306v.f4002l;
        }
        return null;
    }

    public s5.k getShapeAppearanceModel() {
        if (b()) {
            return this.f3306v.f3992b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (b()) {
            return this.f3306v.f4001k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (b()) {
            return this.f3306v.f3998h;
        }
        return 0;
    }

    @Override // j.s
    public ColorStateList getSupportBackgroundTintList() {
        return b() ? this.f3306v.f4000j : super.getSupportBackgroundTintList();
    }

    @Override // j.s
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return b() ? this.f3306v.f3999i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.G;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (b()) {
            c6.v(this, this.f3306v.b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i9) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i9 + 2);
        if (a()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, J);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, K);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // j.s, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // j.s, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // j.s, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        c cVar;
        super.onLayout(z, i9, i10, i11, i12);
        if (Build.VERSION.SDK_INT == 21 && (cVar = this.f3306v) != null) {
            int i13 = i12 - i10;
            int i14 = i11 - i9;
            Drawable drawable = cVar.f4003m;
            if (drawable != null) {
                drawable.setBounds(cVar.f3993c, cVar.f3995e, i14 - cVar.f3994d, i13 - cVar.f3996f);
            }
        }
        e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof d5.b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        d5.b bVar = (d5.b) parcelable;
        super.onRestoreInstanceState(bVar.f10743s);
        setChecked(bVar.f3988u);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        d5.b bVar = new d5.b(super.onSaveInstanceState());
        bVar.f3988u = this.G;
        return bVar;
    }

    @Override // j.s, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
        super.onTextChanged(charSequence, i9, i10, i11);
        e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.f3306v.f4008r) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.A != null) {
            if (this.A.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.B = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i9) {
        if (!b()) {
            super.setBackgroundColor(i9);
            return;
        }
        c cVar = this.f3306v;
        if (cVar.b(false) != null) {
            cVar.b(false).setTint(i9);
        }
    }

    @Override // j.s, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (b()) {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            c cVar = this.f3306v;
            cVar.f4005o = true;
            ColorStateList colorStateList = cVar.f4000j;
            MaterialButton materialButton = cVar.f3991a;
            materialButton.setSupportBackgroundTintList(colorStateList);
            materialButton.setSupportBackgroundTintMode(cVar.f3999i);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // j.s, android.view.View
    public void setBackgroundResource(int i9) {
        setBackgroundDrawable(i9 != 0 ? j7.h.n(getContext(), i9) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (b()) {
            this.f3306v.f4007q = z;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (a() && isEnabled() && this.G != z) {
            this.G = z;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
                boolean z8 = this.G;
                if (!materialButtonToggleGroup.f3315x) {
                    materialButtonToggleGroup.b(getId(), z8);
                }
            }
            if (this.H) {
                return;
            }
            this.H = true;
            Iterator it = this.f3307w.iterator();
            if (it.hasNext()) {
                a2.a.v(it.next());
                throw null;
            }
            this.H = false;
        }
    }

    public void setCornerRadius(int i9) {
        if (b()) {
            c cVar = this.f3306v;
            if (cVar.f4006p && cVar.f3997g == i9) {
                return;
            }
            cVar.f3997g = i9;
            cVar.f4006p = true;
            float f9 = i9;
            j jVarE = cVar.f3992b.e();
            jVarE.f8539e = new s5.a(f9);
            jVarE.f8540f = new s5.a(f9);
            jVarE.f8541g = new s5.a(f9);
            jVarE.f8542h = new s5.a(f9);
            cVar.c(jVarE.a());
        }
    }

    public void setCornerRadiusResource(int i9) {
        if (b()) {
            setCornerRadius(getResources().getDimensionPixelSize(i9));
        }
    }

    @Override // android.view.View
    public void setElevation(float f9) {
        super.setElevation(f9);
        if (b()) {
            this.f3306v.b(false).l(f9);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.A != drawable) {
            this.A = drawable;
            d(true);
            e(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i9) {
        if (this.I != i9) {
            this.I = i9;
            e(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i9) {
        if (this.F != i9) {
            this.F = i9;
            setCompoundDrawablePadding(i9);
        }
    }

    public void setIconResource(int i9) {
        setIcon(i9 != 0 ? j7.h.n(getContext(), i9) : null);
    }

    public void setIconSize(int i9) {
        if (i9 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.C != i9) {
            this.C = i9;
            d(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.z != colorStateList) {
            this.z = colorStateList;
            d(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f3309y != mode) {
            this.f3309y = mode;
            d(false);
        }
    }

    public void setIconTintResource(int i9) {
        setIconTint(i2.h.c(getContext(), i9));
    }

    public void setInsetBottom(int i9) {
        c cVar = this.f3306v;
        cVar.d(cVar.f3995e, i9);
    }

    public void setInsetTop(int i9) {
        c cVar = this.f3306v;
        cVar.d(i9, cVar.f3996f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(a aVar) {
        this.f3308x = aVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        a aVar = this.f3308x;
        if (aVar != null) {
            ((MaterialButtonToggleGroup) ((z) aVar).f10818t).invalidate();
        }
        super.setPressed(z);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (b()) {
            c cVar = this.f3306v;
            if (cVar.f4002l != colorStateList) {
                cVar.f4002l = colorStateList;
                boolean z = c.f3989u;
                MaterialButton materialButton = cVar.f3991a;
                if (z && (materialButton.getBackground() instanceof RippleDrawable)) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(q5.d.a(colorStateList));
                } else {
                    if (z || !(materialButton.getBackground() instanceof q5.b)) {
                        return;
                    }
                    ((q5.b) materialButton.getBackground()).setTintList(q5.d.a(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i9) {
        if (b()) {
            setRippleColor(i2.h.c(getContext(), i9));
        }
    }

    @Override // s5.v
    public void setShapeAppearanceModel(s5.k kVar) {
        if (!b()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f3306v.c(kVar);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (b()) {
            c cVar = this.f3306v;
            cVar.f4004n = z;
            cVar.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (b()) {
            c cVar = this.f3306v;
            if (cVar.f4001k != colorStateList) {
                cVar.f4001k = colorStateList;
                cVar.f();
            }
        }
    }

    public void setStrokeColorResource(int i9) {
        if (b()) {
            setStrokeColor(i2.h.c(getContext(), i9));
        }
    }

    public void setStrokeWidth(int i9) {
        if (b()) {
            c cVar = this.f3306v;
            if (cVar.f3998h != i9) {
                cVar.f3998h = i9;
                cVar.f();
            }
        }
    }

    public void setStrokeWidthResource(int i9) {
        if (b()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i9));
        }
    }

    @Override // j.s
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!b()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        c cVar = this.f3306v;
        if (cVar.f4000j != colorStateList) {
            cVar.f4000j = colorStateList;
            if (cVar.b(false) != null) {
                b.h(cVar.b(false), cVar.f4000j);
            }
        }
    }

    @Override // j.s
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!b()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        c cVar = this.f3306v;
        if (cVar.f3999i != mode) {
            cVar.f3999i = mode;
            if (cVar.b(false) == null || cVar.f3999i == null) {
                return;
            }
            b.i(cVar.b(false), cVar.f3999i);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i9) {
        super.setTextAlignment(i9);
        e(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z) {
        this.f3306v.f4008r = z;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.G);
    }
}

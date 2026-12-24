package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import e5.d;
import j7.h;
import l2.b;
import m5.k;
import n.a;
import s5.f;
import s5.g;
import s5.j;
import s5.v;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public class MaterialCardView extends a implements Checkable, v {
    public static final int[] D = {R.attr.state_checkable};
    public static final int[] E = {R.attr.state_checked};
    public static final int[] F = {com.nezukosamp.game.R.attr.state_dragged};
    public final boolean A;
    public boolean B;
    public boolean C;
    public final d z;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public MaterialCardView(Context context, AttributeSet attributeSet) {
        super(w5.a.a(context, attributeSet, com.nezukosamp.game.R.attr.materialCardViewStyle, com.nezukosamp.game.R.style.Widget_MaterialComponents_CardView), attributeSet);
        this.B = false;
        this.C = false;
        this.A = true;
        TypedArray typedArrayE = k.e(getContext(), attributeSet, y4.a.f10834p, com.nezukosamp.game.R.attr.materialCardViewStyle, com.nezukosamp.game.R.style.Widget_MaterialComponents_CardView, new int[0]);
        d dVar = new d(this, attributeSet);
        this.z = dVar;
        ColorStateList cardBackgroundColor = super.getCardBackgroundColor();
        g gVar = dVar.f4191c;
        gVar.m(cardBackgroundColor);
        dVar.f4190b.set(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        dVar.j();
        MaterialCardView materialCardView = dVar.f4189a;
        ColorStateList colorStateListL = c6.l(materialCardView.getContext(), typedArrayE, 11);
        dVar.f4202n = colorStateListL;
        if (colorStateListL == null) {
            dVar.f4202n = ColorStateList.valueOf(-1);
        }
        dVar.f4196h = typedArrayE.getDimensionPixelSize(12, 0);
        boolean z = typedArrayE.getBoolean(0, false);
        dVar.f4207s = z;
        materialCardView.setLongClickable(z);
        dVar.f4200l = c6.l(materialCardView.getContext(), typedArrayE, 6);
        dVar.g(c6.p(materialCardView.getContext(), typedArrayE, 2));
        dVar.f4194f = typedArrayE.getDimensionPixelSize(5, 0);
        dVar.f4193e = typedArrayE.getDimensionPixelSize(4, 0);
        dVar.f4195g = typedArrayE.getInteger(3, 8388661);
        ColorStateList colorStateListL2 = c6.l(materialCardView.getContext(), typedArrayE, 7);
        dVar.f4199k = colorStateListL2;
        if (colorStateListL2 == null) {
            dVar.f4199k = ColorStateList.valueOf(i8.d.A(materialCardView, com.nezukosamp.game.R.attr.colorControlHighlight));
        }
        ColorStateList colorStateListL3 = c6.l(materialCardView.getContext(), typedArrayE, 1);
        g gVar2 = dVar.f4192d;
        gVar2.m(colorStateListL3 == null ? ColorStateList.valueOf(0) : colorStateListL3);
        int[] iArr = q5.d.f7451a;
        RippleDrawable rippleDrawable = dVar.f4203o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(dVar.f4199k);
        }
        gVar.l(materialCardView.getCardElevation());
        float f9 = dVar.f4196h;
        ColorStateList colorStateList = dVar.f4202n;
        gVar2.f8527s.f8516k = f9;
        gVar2.invalidateSelf();
        f fVar = gVar2.f8527s;
        if (fVar.f8509d != colorStateList) {
            fVar.f8509d = colorStateList;
            gVar2.onStateChange(gVar2.getState());
        }
        materialCardView.setBackgroundInternal(dVar.d(gVar));
        Drawable drawableC = materialCardView.isClickable() ? dVar.c() : gVar2;
        dVar.f4197i = drawableC;
        materialCardView.setForeground(dVar.d(drawableC));
        typedArrayE.recycle();
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.z.f4191c.getBounds());
        return rectF;
    }

    public final void b() {
        d dVar;
        RippleDrawable rippleDrawable;
        if (Build.VERSION.SDK_INT <= 26 || (rippleDrawable = (dVar = this.z).f4203o) == null) {
            return;
        }
        Rect bounds = rippleDrawable.getBounds();
        int i9 = bounds.bottom;
        dVar.f4203o.setBounds(bounds.left, bounds.top, bounds.right, i9 - 1);
        dVar.f4203o.setBounds(bounds.left, bounds.top, bounds.right, i9);
    }

    @Override // n.a
    public ColorStateList getCardBackgroundColor() {
        return this.z.f4191c.f8527s.f8508c;
    }

    public ColorStateList getCardForegroundColor() {
        return this.z.f4192d.f8527s.f8508c;
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.z.f4198j;
    }

    public int getCheckedIconGravity() {
        return this.z.f4195g;
    }

    public int getCheckedIconMargin() {
        return this.z.f4193e;
    }

    public int getCheckedIconSize() {
        return this.z.f4194f;
    }

    public ColorStateList getCheckedIconTint() {
        return this.z.f4200l;
    }

    @Override // n.a
    public int getContentPaddingBottom() {
        return this.z.f4190b.bottom;
    }

    @Override // n.a
    public int getContentPaddingLeft() {
        return this.z.f4190b.left;
    }

    @Override // n.a
    public int getContentPaddingRight() {
        return this.z.f4190b.right;
    }

    @Override // n.a
    public int getContentPaddingTop() {
        return this.z.f4190b.top;
    }

    public float getProgress() {
        return this.z.f4191c.f8527s.f8515j;
    }

    @Override // n.a
    public float getRadius() {
        return this.z.f4191c.h();
    }

    public ColorStateList getRippleColor() {
        return this.z.f4199k;
    }

    public s5.k getShapeAppearanceModel() {
        return this.z.f4201m;
    }

    @Deprecated
    public int getStrokeColor() {
        ColorStateList colorStateList = this.z.f4202n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.z.f4202n;
    }

    public int getStrokeWidth() {
        return this.z.f4196h;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.B;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c6.v(this, this.z.f4191c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i9) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i9 + 3);
        d dVar = this.z;
        if (dVar != null && dVar.f4207s) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, D);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, E);
        }
        if (this.C) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, F);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        d dVar = this.z;
        accessibilityNodeInfo.setCheckable(dVar != null && dVar.f4207s);
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // n.a, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        this.z.e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.A) {
            d dVar = this.z;
            if (!dVar.f4206r) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                dVar.f4206r = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // n.a
    public void setCardBackgroundColor(int i9) {
        this.z.f4191c.m(ColorStateList.valueOf(i9));
    }

    @Override // n.a
    public void setCardElevation(float f9) {
        super.setCardElevation(f9);
        d dVar = this.z;
        dVar.f4191c.l(dVar.f4189a.getCardElevation());
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        g gVar = this.z.f4192d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        gVar.m(colorStateList);
    }

    public void setCheckable(boolean z) {
        this.z.f4207s = z;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.B != z) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.z.g(drawable);
    }

    public void setCheckedIconGravity(int i9) {
        d dVar = this.z;
        if (dVar.f4195g != i9) {
            dVar.f4195g = i9;
            MaterialCardView materialCardView = dVar.f4189a;
            dVar.e(materialCardView.getMeasuredWidth(), materialCardView.getMeasuredHeight());
        }
    }

    public void setCheckedIconMargin(int i9) {
        this.z.f4193e = i9;
    }

    public void setCheckedIconMarginResource(int i9) {
        if (i9 != -1) {
            this.z.f4193e = getResources().getDimensionPixelSize(i9);
        }
    }

    public void setCheckedIconResource(int i9) {
        this.z.g(h.n(getContext(), i9));
    }

    public void setCheckedIconSize(int i9) {
        this.z.f4194f = i9;
    }

    public void setCheckedIconSizeResource(int i9) {
        if (i9 != 0) {
            this.z.f4194f = getResources().getDimensionPixelSize(i9);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        d dVar = this.z;
        dVar.f4200l = colorStateList;
        Drawable drawable = dVar.f4198j;
        if (drawable != null) {
            b.h(drawable, colorStateList);
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        d dVar = this.z;
        if (dVar != null) {
            Drawable drawable = dVar.f4197i;
            MaterialCardView materialCardView = dVar.f4189a;
            Drawable drawableC = materialCardView.isClickable() ? dVar.c() : dVar.f4192d;
            dVar.f4197i = drawableC;
            if (drawable != drawableC) {
                if (Build.VERSION.SDK_INT < 23 || !(materialCardView.getForeground() instanceof InsetDrawable)) {
                    materialCardView.setForeground(dVar.d(drawableC));
                } else {
                    ((InsetDrawable) materialCardView.getForeground()).setDrawable(drawableC);
                }
            }
        }
    }

    public void setDragged(boolean z) {
        if (this.C != z) {
            this.C = z;
            refreshDrawableState();
            b();
            invalidate();
        }
    }

    @Override // n.a
    public void setMaxCardElevation(float f9) {
        super.setMaxCardElevation(f9);
        this.z.k();
    }

    public void setOnCheckedChangeListener(e5.a aVar) {
    }

    @Override // n.a
    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        d dVar = this.z;
        dVar.k();
        dVar.j();
    }

    public void setProgress(float f9) {
        d dVar = this.z;
        dVar.f4191c.n(f9);
        g gVar = dVar.f4192d;
        if (gVar != null) {
            gVar.n(f9);
        }
        g gVar2 = dVar.f4205q;
        if (gVar2 != null) {
            gVar2.n(f9);
        }
    }

    @Override // n.a
    public void setRadius(float f9) {
        super.setRadius(f9);
        d dVar = this.z;
        j jVarE = dVar.f4201m.e();
        jVarE.f8539e = new s5.a(f9);
        jVarE.f8540f = new s5.a(f9);
        jVarE.f8541g = new s5.a(f9);
        jVarE.f8542h = new s5.a(f9);
        dVar.h(jVarE.a());
        dVar.f4197i.invalidateSelf();
        if (dVar.i() || (dVar.f4189a.getPreventCornerOverlap() && !dVar.f4191c.k())) {
            dVar.j();
        }
        if (dVar.i()) {
            dVar.k();
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        d dVar = this.z;
        dVar.f4199k = colorStateList;
        int[] iArr = q5.d.f7451a;
        RippleDrawable rippleDrawable = dVar.f4203o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateList);
        }
    }

    public void setRippleColorResource(int i9) {
        ColorStateList colorStateListC = i2.h.c(getContext(), i9);
        d dVar = this.z;
        dVar.f4199k = colorStateListC;
        int[] iArr = q5.d.f7451a;
        RippleDrawable rippleDrawable = dVar.f4203o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateListC);
        }
    }

    @Override // s5.v
    public void setShapeAppearanceModel(s5.k kVar) {
        setClipToOutline(kVar.d(getBoundsAsRectF()));
        this.z.h(kVar);
    }

    public void setStrokeColor(int i9) {
        setStrokeColor(ColorStateList.valueOf(i9));
    }

    public void setStrokeWidth(int i9) {
        d dVar = this.z;
        if (i9 != dVar.f4196h) {
            dVar.f4196h = i9;
            g gVar = dVar.f4192d;
            ColorStateList colorStateList = dVar.f4202n;
            gVar.f8527s.f8516k = i9;
            gVar.invalidateSelf();
            f fVar = gVar.f8527s;
            if (fVar.f8509d != colorStateList) {
                fVar.f8509d = colorStateList;
                gVar.onStateChange(gVar.getState());
            }
        }
        invalidate();
    }

    @Override // n.a
    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        d dVar = this.z;
        dVar.k();
        dVar.j();
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        d dVar = this.z;
        if (dVar != null && dVar.f4207s && isEnabled()) {
            this.B = !this.B;
            refreshDrawableState();
            b();
            dVar.f(this.B, true);
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        d dVar = this.z;
        if (dVar.f4202n != colorStateList) {
            dVar.f4202n = colorStateList;
            g gVar = dVar.f4192d;
            gVar.f8527s.f8516k = dVar.f4196h;
            gVar.invalidateSelf();
            f fVar = gVar.f8527s;
            if (fVar.f8509d != colorStateList) {
                fVar.f8509d = colorStateList;
                gVar.onStateChange(gVar.getState());
            }
        }
        invalidate();
    }

    @Override // n.a
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.z.f4191c.m(colorStateList);
    }
}

package com.google.android.material.materialswitch;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import com.nezukosamp.game.R;
import d.e;
import j.q3;
import j7.h;
import l2.b;
import m5.k;
import v4.d;
import w4.c6;
import w5.a;

/* JADX INFO: loaded from: classes.dex */
public class MaterialSwitch extends q3 {
    public static final int[] A0 = {R.attr.state_with_icon};

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public Drawable f3404o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public Drawable f3405p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public Drawable f3406q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public Drawable f3407r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public ColorStateList f3408s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public ColorStateList f3409t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public PorterDuff.Mode f3410u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public ColorStateList f3411v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public ColorStateList f3412w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public PorterDuff.Mode f3413x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int[] f3414y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int[] f3415z0;

    public MaterialSwitch(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, R.attr.materialSwitchStyle, R.style.Widget_Material3_CompoundButton_MaterialSwitch), attributeSet);
        Context context2 = getContext();
        this.f3404o0 = super.getThumbDrawable();
        this.f3408s0 = super.getThumbTintList();
        super.setThumbTintList(null);
        this.f3406q0 = super.getTrackDrawable();
        this.f3411v0 = super.getTrackTintList();
        super.setTrackTintList(null);
        int[] iArr = y4.a.f10839u;
        k.a(context2, attributeSet, R.attr.materialSwitchStyle, R.style.Widget_Material3_CompoundButton_MaterialSwitch);
        k.b(context2, attributeSet, iArr, R.attr.materialSwitchStyle, R.style.Widget_Material3_CompoundButton_MaterialSwitch, new int[0]);
        e eVar = new e(context2, context2.obtainStyledAttributes(attributeSet, iArr, R.attr.materialSwitchStyle, R.style.Widget_Material3_CompoundButton_MaterialSwitch));
        this.f3405p0 = eVar.m(0);
        this.f3409t0 = eVar.j(1);
        int iQ = eVar.q(2, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f3410u0 = d.Z(iQ, mode);
        this.f3407r0 = eVar.m(3);
        this.f3412w0 = eVar.j(4);
        this.f3413x0 = d.Z(eVar.q(5, -1), mode);
        eVar.z();
        setEnforceSwitchWidth(false);
        e();
        f();
    }

    public static void g(Drawable drawable, ColorStateList colorStateList, int[] iArr, int[] iArr2, float f9) {
        if (drawable == null || colorStateList == null) {
            return;
        }
        b.g(drawable, k2.a.b(f9, colorStateList.getColorForState(iArr, 0), colorStateList.getColorForState(iArr2, 0)));
    }

    public final void e() {
        this.f3404o0 = c6.j(this.f3404o0, this.f3408s0, getThumbTintMode(), false);
        this.f3405p0 = c6.j(this.f3405p0, this.f3409t0, this.f3410u0, false);
        h();
        super.setThumbDrawable(c6.e(this.f3404o0, this.f3405p0));
        refreshDrawableState();
    }

    public final void f() {
        this.f3406q0 = c6.j(this.f3406q0, this.f3411v0, getTrackTintMode(), false);
        this.f3407r0 = c6.j(this.f3407r0, this.f3412w0, this.f3413x0, false);
        h();
        Drawable layerDrawable = this.f3406q0;
        if (layerDrawable != null && this.f3407r0 != null) {
            layerDrawable = new LayerDrawable(new Drawable[]{this.f3406q0, this.f3407r0});
        } else if (layerDrawable == null) {
            layerDrawable = this.f3407r0;
        }
        if (layerDrawable != null) {
            setSwitchMinWidth(layerDrawable.getIntrinsicWidth());
        }
        super.setTrackDrawable(layerDrawable);
    }

    @Override // j.q3
    public Drawable getThumbDrawable() {
        return this.f3404o0;
    }

    public Drawable getThumbIconDrawable() {
        return this.f3405p0;
    }

    public ColorStateList getThumbIconTintList() {
        return this.f3409t0;
    }

    public PorterDuff.Mode getThumbIconTintMode() {
        return this.f3410u0;
    }

    @Override // j.q3
    public ColorStateList getThumbTintList() {
        return this.f3408s0;
    }

    public Drawable getTrackDecorationDrawable() {
        return this.f3407r0;
    }

    public ColorStateList getTrackDecorationTintList() {
        return this.f3412w0;
    }

    public PorterDuff.Mode getTrackDecorationTintMode() {
        return this.f3413x0;
    }

    @Override // j.q3
    public Drawable getTrackDrawable() {
        return this.f3406q0;
    }

    @Override // j.q3
    public ColorStateList getTrackTintList() {
        return this.f3411v0;
    }

    public final void h() {
        if (this.f3408s0 == null && this.f3409t0 == null && this.f3411v0 == null && this.f3412w0 == null) {
            return;
        }
        float thumbPosition = getThumbPosition();
        ColorStateList colorStateList = this.f3408s0;
        if (colorStateList != null) {
            g(this.f3404o0, colorStateList, this.f3414y0, this.f3415z0, thumbPosition);
        }
        ColorStateList colorStateList2 = this.f3409t0;
        if (colorStateList2 != null) {
            g(this.f3405p0, colorStateList2, this.f3414y0, this.f3415z0, thumbPosition);
        }
        ColorStateList colorStateList3 = this.f3411v0;
        if (colorStateList3 != null) {
            g(this.f3406q0, colorStateList3, this.f3414y0, this.f3415z0, thumbPosition);
        }
        ColorStateList colorStateList4 = this.f3412w0;
        if (colorStateList4 != null) {
            g(this.f3407r0, colorStateList4, this.f3414y0, this.f3415z0, thumbPosition);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        h();
        super.invalidate();
    }

    @Override // j.q3, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i9) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i9 + 1);
        if (this.f3405p0 != null) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, A0);
        }
        int[] iArr = new int[iArrOnCreateDrawableState.length];
        int i10 = 0;
        for (int i11 : iArrOnCreateDrawableState) {
            if (i11 != 16842912) {
                iArr[i10] = i11;
                i10++;
            }
        }
        this.f3414y0 = iArr;
        this.f3415z0 = c6.k(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    @Override // j.q3
    public void setThumbDrawable(Drawable drawable) {
        this.f3404o0 = drawable;
        e();
    }

    public void setThumbIconDrawable(Drawable drawable) {
        this.f3405p0 = drawable;
        e();
    }

    public void setThumbIconResource(int i9) {
        setThumbIconDrawable(h.n(getContext(), i9));
    }

    public void setThumbIconTintList(ColorStateList colorStateList) {
        this.f3409t0 = colorStateList;
        e();
    }

    public void setThumbIconTintMode(PorterDuff.Mode mode) {
        this.f3410u0 = mode;
        e();
    }

    @Override // j.q3
    public void setThumbTintList(ColorStateList colorStateList) {
        this.f3408s0 = colorStateList;
        e();
    }

    @Override // j.q3
    public void setThumbTintMode(PorterDuff.Mode mode) {
        super.setThumbTintMode(mode);
        e();
    }

    public void setTrackDecorationDrawable(Drawable drawable) {
        this.f3407r0 = drawable;
        f();
    }

    public void setTrackDecorationResource(int i9) {
        setTrackDecorationDrawable(h.n(getContext(), i9));
    }

    public void setTrackDecorationTintList(ColorStateList colorStateList) {
        this.f3412w0 = colorStateList;
        f();
    }

    public void setTrackDecorationTintMode(PorterDuff.Mode mode) {
        this.f3413x0 = mode;
        f();
    }

    @Override // j.q3
    public void setTrackDrawable(Drawable drawable) {
        this.f3406q0 = drawable;
        f();
    }

    @Override // j.q3
    public void setTrackTintList(ColorStateList colorStateList) {
        this.f3411v0 = colorStateList;
        f();
    }

    @Override // j.q3
    public void setTrackTintMode(PorterDuff.Mode mode) {
        super.setTrackTintMode(mode);
        f();
    }
}

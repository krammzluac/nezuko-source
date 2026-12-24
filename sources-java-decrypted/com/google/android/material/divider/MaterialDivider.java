package com.google.android.material.divider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.nezukosamp.game.R;
import i2.h;
import java.util.WeakHashMap;
import m5.k;
import r2.i0;
import r2.y0;
import s5.g;
import w4.c6;
import w5.a;

/* JADX INFO: loaded from: classes.dex */
public class MaterialDivider extends View {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final g f3388s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3389t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3390u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f3391v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f3392w;

    public MaterialDivider(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, R.attr.materialDividerStyle, R.style.Widget_MaterialComponents_MaterialDivider), attributeSet, R.attr.materialDividerStyle);
        Context context2 = getContext();
        this.f3388s = new g();
        TypedArray typedArrayE = k.e(context2, attributeSet, y4.a.f10836r, R.attr.materialDividerStyle, R.style.Widget_MaterialComponents_MaterialDivider, new int[0]);
        this.f3389t = typedArrayE.getDimensionPixelSize(3, getResources().getDimensionPixelSize(R.dimen.material_divider_thickness));
        this.f3391v = typedArrayE.getDimensionPixelOffset(2, 0);
        this.f3392w = typedArrayE.getDimensionPixelOffset(1, 0);
        setDividerColor(c6.l(context2, typedArrayE, 0).getDefaultColor());
        typedArrayE.recycle();
    }

    public int getDividerColor() {
        return this.f3390u;
    }

    public int getDividerInsetEnd() {
        return this.f3392w;
    }

    public int getDividerInsetStart() {
        return this.f3391v;
    }

    public int getDividerThickness() {
        return this.f3389t;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        int i9;
        super.onDraw(canvas);
        WeakHashMap weakHashMap = y0.f7923a;
        boolean z = i0.d(this) == 1;
        int i10 = z ? this.f3392w : this.f3391v;
        if (z) {
            width = getWidth();
            i9 = this.f3391v;
        } else {
            width = getWidth();
            i9 = this.f3392w;
        }
        int i11 = width - i9;
        g gVar = this.f3388s;
        gVar.setBounds(i10, 0, i11, getBottom() - getTop());
        gVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        int mode = View.MeasureSpec.getMode(i10);
        int measuredHeight = getMeasuredHeight();
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i11 = this.f3389t;
            if (i11 > 0 && measuredHeight != i11) {
                measuredHeight = i11;
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
    }

    public void setDividerColor(int i9) {
        if (this.f3390u != i9) {
            this.f3390u = i9;
            this.f3388s.m(ColorStateList.valueOf(i9));
            invalidate();
        }
    }

    public void setDividerColorResource(int i9) {
        setDividerColor(h.b(getContext(), i9));
    }

    public void setDividerInsetEnd(int i9) {
        this.f3392w = i9;
    }

    public void setDividerInsetEndResource(int i9) {
        setDividerInsetEnd(getContext().getResources().getDimensionPixelOffset(i9));
    }

    public void setDividerInsetStart(int i9) {
        this.f3391v = i9;
    }

    public void setDividerInsetStartResource(int i9) {
        setDividerInsetStart(getContext().getResources().getDimensionPixelOffset(i9));
    }

    public void setDividerThickness(int i9) {
        if (this.f3389t != i9) {
            this.f3389t = i9;
            requestLayout();
        }
    }

    public void setDividerThicknessResource(int i9) {
        setDividerThickness(getContext().getResources().getDimensionPixelSize(i9));
    }
}

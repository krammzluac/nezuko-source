package com.google.android.material.imageview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.nezukosamp.game.R;
import i2.h;
import j.c0;
import s5.g;
import s5.k;
import s5.l;
import s5.m;
import s5.v;
import w4.c6;
import w5.a;

/* JADX INFO: loaded from: classes.dex */
public class ShapeableImageView extends c0 implements v {
    public final Path A;
    public ColorStateList B;
    public g C;
    public k D;
    public float E;
    public final Path F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public boolean M;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final m f3393v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final RectF f3394w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final RectF f3395x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Paint f3396y;
    public final Paint z;

    public ShapeableImageView(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, 0, R.style.Widget_MaterialComponents_ShapeableImageView), attributeSet, 0);
        this.f3393v = l.f8559a;
        this.A = new Path();
        this.M = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.z = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f3394w = new RectF();
        this.f3395x = new RectF();
        this.F = new Path();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, y4.a.B, 0, R.style.Widget_MaterialComponents_ShapeableImageView);
        setLayerType(2, null);
        this.B = c6.l(context2, typedArrayObtainStyledAttributes, 9);
        this.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.G = dimensionPixelSize;
        this.H = dimensionPixelSize;
        this.I = dimensionPixelSize;
        this.J = dimensionPixelSize;
        this.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize);
        this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, dimensionPixelSize);
        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize);
        this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, dimensionPixelSize);
        this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, Integer.MIN_VALUE);
        this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, Integer.MIN_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.f3396y = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.D = k.b(context2, attributeSet, 0, R.style.Widget_MaterialComponents_ShapeableImageView).a();
        setOutlineProvider(new l5.a(this));
    }

    public final boolean c() {
        return getLayoutDirection() == 1;
    }

    public final void d(int i9, int i10) {
        RectF rectF = this.f3394w;
        rectF.set(getPaddingLeft(), getPaddingTop(), i9 - getPaddingRight(), i10 - getPaddingBottom());
        m mVar = this.f3393v;
        k kVar = this.D;
        Path path = this.A;
        mVar.a(kVar, 1.0f, rectF, null, path);
        Path path2 = this.F;
        path2.rewind();
        path2.addPath(path);
        RectF rectF2 = this.f3395x;
        rectF2.set(0.0f, 0.0f, i9, i10);
        path2.addRect(rectF2, Path.Direction.CCW);
    }

    public int getContentPaddingBottom() {
        return this.J;
    }

    public final int getContentPaddingEnd() {
        int i9 = this.L;
        if (i9 != Integer.MIN_VALUE) {
            return i9;
        }
        return c() ? this.G : this.I;
    }

    public int getContentPaddingLeft() {
        int i9;
        int i10;
        if (this.K != Integer.MIN_VALUE || this.L != Integer.MIN_VALUE) {
            if (c() && (i10 = this.L) != Integer.MIN_VALUE) {
                return i10;
            }
            if (!c() && (i9 = this.K) != Integer.MIN_VALUE) {
                return i9;
            }
        }
        return this.G;
    }

    public int getContentPaddingRight() {
        int i9;
        int i10;
        if (this.K != Integer.MIN_VALUE || this.L != Integer.MIN_VALUE) {
            if (c() && (i10 = this.K) != Integer.MIN_VALUE) {
                return i10;
            }
            if (!c() && (i9 = this.L) != Integer.MIN_VALUE) {
                return i9;
            }
        }
        return this.I;
    }

    public final int getContentPaddingStart() {
        int i9 = this.K;
        if (i9 != Integer.MIN_VALUE) {
            return i9;
        }
        return c() ? this.I : this.G;
    }

    public int getContentPaddingTop() {
        return this.H;
    }

    @Override // android.view.View
    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    @Override // android.view.View
    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    @Override // android.view.View
    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    @Override // android.view.View
    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    @Override // android.view.View
    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    @Override // android.view.View
    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    public k getShapeAppearanceModel() {
        return this.D;
    }

    public ColorStateList getStrokeColor() {
        return this.B;
    }

    public float getStrokeWidth() {
        return this.E;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.F, this.z);
        if (this.B == null) {
            return;
        }
        Paint paint = this.f3396y;
        paint.setStrokeWidth(this.E);
        int colorForState = this.B.getColorForState(getDrawableState(), this.B.getDefaultColor());
        if (this.E <= 0.0f || colorForState == 0) {
            return;
        }
        paint.setColor(colorForState);
        canvas.drawPath(this.A, paint);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        if (!this.M && isLayoutDirectionResolved()) {
            this.M = true;
            if (!isPaddingRelative() && this.K == Integer.MIN_VALUE && this.L == Integer.MIN_VALUE) {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            } else {
                setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        d(i9, i10);
    }

    @Override // android.view.View
    public final void setPadding(int i9, int i10, int i11, int i12) {
        super.setPadding(getContentPaddingLeft() + i9, getContentPaddingTop() + i10, getContentPaddingRight() + i11, getContentPaddingBottom() + i12);
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i9, int i10, int i11, int i12) {
        super.setPaddingRelative(getContentPaddingStart() + i9, getContentPaddingTop() + i10, getContentPaddingEnd() + i11, getContentPaddingBottom() + i12);
    }

    @Override // s5.v
    public void setShapeAppearanceModel(k kVar) {
        this.D = kVar;
        g gVar = this.C;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(kVar);
        }
        d(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.B = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(int i9) {
        setStrokeColor(h.c(getContext(), i9));
    }

    public void setStrokeWidth(float f9) {
        if (this.E != f9) {
            this.E = f9;
            invalidate();
        }
    }

    public void setStrokeWidthResource(int i9) {
        setStrokeWidth(getResources().getDimensionPixelSize(i9));
    }
}

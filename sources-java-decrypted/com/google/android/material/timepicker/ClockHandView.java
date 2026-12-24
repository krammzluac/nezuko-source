package com.google.android.material.timepicker;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.nezukosamp.game.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import r2.h0;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
class ClockHandView extends View {
    public float A;
    public boolean B;
    public double C;
    public int D;
    public int E;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ValueAnimator f3486s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3487t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList f3488u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f3489v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final float f3490w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Paint f3491x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RectF f3492y;
    public final int z;

    public ClockHandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        this.f3486s = new ValueAnimator();
        this.f3488u = new ArrayList();
        Paint paint = new Paint();
        this.f3491x = paint;
        this.f3492y = new RectF();
        this.E = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, y4.a.f10824f, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        i8.d.V(context, R.attr.motionDurationLong2, 200);
        i8.d.W(context, R.attr.motionEasingEmphasizedInterpolator, z4.a.f11080b);
        this.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f3489v = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        Resources resources = getResources();
        this.z = resources.getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.f3490w = resources.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        b(0.0f);
        ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap weakHashMap = y0.f7923a;
        h0.s(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int a(int i9) {
        return i9 == 2 ? Math.round(this.D * 0.66f) : this.D;
    }

    public final void b(float f9) {
        ValueAnimator valueAnimator = this.f3486s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        c(f9);
    }

    public final void c(float f9) {
        float f10 = f9 % 360.0f;
        this.A = f10;
        this.C = Math.toRadians(f10 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fA = a(this.E);
        float fCos = (((float) Math.cos(this.C)) * fA) + width;
        float fSin = (fA * ((float) Math.sin(this.C))) + height;
        float f11 = this.f3489v;
        this.f3492y.set(fCos - f11, fSin - f11, fCos + f11, fSin + f11);
        Iterator it = this.f3488u.iterator();
        while (it.hasNext()) {
            ClockFaceView clockFaceView = (ClockFaceView) ((d) it.next());
            if (Math.abs(clockFaceView.f3484d0 - f10) > 0.001f) {
                clockFaceView.f3484d0 = f10;
                clockFaceView.n();
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int iA = a(this.E);
        float f9 = width;
        float f10 = iA;
        float fCos = (((float) Math.cos(this.C)) * f10) + f9;
        float f11 = height;
        float fSin = (f10 * ((float) Math.sin(this.C))) + f11;
        Paint paint = this.f3491x;
        paint.setStrokeWidth(0.0f);
        int i9 = this.f3489v;
        canvas.drawCircle(fCos, fSin, i9, paint);
        double dSin = Math.sin(this.C);
        double d9 = iA - i9;
        paint.setStrokeWidth(this.z);
        canvas.drawLine(f9, f11, width + ((int) (Math.cos(this.C) * d9)), height + ((int) (d9 * dSin)), paint);
        canvas.drawCircle(f9, f11, this.f3490w, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        super.onLayout(z, i9, i10, i11, i12);
        if (this.f3486s.isRunning()) {
            return;
        }
        b(this.A);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z8;
        int actionMasked = motionEvent.getActionMasked();
        float x8 = motionEvent.getX();
        float y8 = motionEvent.getY();
        boolean z9 = false;
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 2) {
                z = this.B;
                if (this.f3487t) {
                    this.E = ((float) Math.hypot((double) (x8 - ((float) (getWidth() / 2))), (double) (y8 - ((float) (getHeight() / 2))))) <= ((float) a(2)) + TypedValue.applyDimension(1, (float) 12, getContext().getResources().getDisplayMetrics()) ? 2 : 1;
                }
            } else {
                z = false;
            }
            z8 = false;
        } else {
            this.B = false;
            z = false;
            z8 = true;
        }
        boolean z10 = this.B;
        int degrees = (int) Math.toDegrees(Math.atan2(y8 - (getHeight() / 2), x8 - (getWidth() / 2)));
        int i9 = degrees + 90;
        if (i9 < 0) {
            i9 = degrees + 450;
        }
        float f9 = i9;
        boolean z11 = this.A != f9;
        if (z8 && z11) {
            z9 = true;
        } else if (z11 || z) {
            b(f9);
            z9 = true;
        }
        this.B = z10 | z9;
        return true;
    }
}

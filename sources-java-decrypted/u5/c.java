package u5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.nezukosamp.game.R;
import java.util.WeakHashMap;
import r2.h0;
import r2.l0;
import r2.n0;
import r2.y0;
import s4.h;
import s5.g;
import s5.k;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends FrameLayout {
    public static final b A = new b();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final k f8975s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f8976t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f8977u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final float f8978v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f8979w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f8980x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ColorStateList f8981y;
    public PorterDuff.Mode z;

    public c(Context context, AttributeSet attributeSet) {
        Drawable drawable;
        Drawable drawableS0;
        super(w5.a.a(context, attributeSet, 0, 0), attributeSet);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, y4.a.D);
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
            WeakHashMap weakHashMap = y0.f7923a;
            n0.s(this, dimensionPixelSize);
        }
        this.f8976t = typedArrayObtainStyledAttributes.getInt(2, 0);
        if (typedArrayObtainStyledAttributes.hasValue(8) || typedArrayObtainStyledAttributes.hasValue(9)) {
            this.f8975s = k.b(context2, attributeSet, 0, 0).a();
        }
        this.f8977u = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
        setBackgroundTintList(c6.l(context2, typedArrayObtainStyledAttributes, 4));
        setBackgroundTintMode(v4.d.Z(typedArrayObtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
        this.f8978v = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        this.f8979w = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        this.f8980x = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
        typedArrayObtainStyledAttributes.recycle();
        setOnTouchListener(A);
        setFocusable(true);
        if (getBackground() == null) {
            int iJ = i8.d.J(getBackgroundOverlayColorAlpha(), i8.d.A(this, R.attr.colorSurface), i8.d.A(this, R.attr.colorOnSurface));
            k kVar = this.f8975s;
            if (kVar != null) {
                int i9 = d.f8982a;
                g gVar = new g(kVar);
                gVar.m(ColorStateList.valueOf(iJ));
                drawable = gVar;
            } else {
                Resources resources = getResources();
                int i10 = d.f8982a;
                float dimension = resources.getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(dimension);
                gradientDrawable.setColor(iJ);
                drawable = gradientDrawable;
            }
            if (this.f8981y != null) {
                drawableS0 = h.s0(drawable);
                l2.b.h(drawableS0, this.f8981y);
            } else {
                drawableS0 = h.s0(drawable);
            }
            WeakHashMap weakHashMap2 = y0.f7923a;
            h0.q(this, drawableS0);
        }
    }

    private void setBaseTransientBottomBar(d dVar) {
    }

    public float getActionTextColorAlpha() {
        return this.f8978v;
    }

    public int getAnimationMode() {
        return this.f8976t;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.f8977u;
    }

    public int getMaxInlineActionWidth() {
        return this.f8980x;
    }

    public int getMaxWidth() {
        return this.f8979w;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        WeakHashMap weakHashMap = y0.f7923a;
        l0.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        super.onLayout(z, i9, i10, i11, i12);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        int i11 = this.f8979w;
        if (i11 <= 0 || getMeasuredWidth() <= i11) {
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i11, 1073741824), i10);
    }

    public void setAnimationMode(int i9) {
        this.f8976t = i9;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.f8981y != null) {
            drawable = h.s0(drawable.mutate());
            l2.b.h(drawable, this.f8981y);
            l2.b.i(drawable, this.z);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f8981y = colorStateList;
        if (getBackground() != null) {
            Drawable drawableS0 = h.s0(getBackground().mutate());
            l2.b.h(drawableS0, colorStateList);
            l2.b.i(drawableS0, this.z);
            if (drawableS0 != getBackground()) {
                super.setBackgroundDrawable(drawableS0);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.z = mode;
        if (getBackground() != null) {
            Drawable drawableS0 = h.s0(getBackground().mutate());
            l2.b.i(drawableS0, mode);
            if (drawableS0 != getBackground()) {
                super.setBackgroundDrawable(drawableS0);
            }
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : A);
        super.setOnClickListener(onClickListener);
    }
}

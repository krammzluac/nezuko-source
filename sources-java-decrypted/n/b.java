package n;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f6609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f6610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f6611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f6612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f6613e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f6616h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuffColorFilter f6617i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f6618j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6614f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6615g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PorterDuff.Mode f6619k = PorterDuff.Mode.SRC_IN;

    public b(float f9, ColorStateList colorStateList) {
        this.f6609a = f9;
        Paint paint = new Paint(5);
        this.f6610b = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f6616h = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.f6616h.getDefaultColor()));
        this.f6611c = new RectF();
        this.f6612d = new Rect();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public final void b(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        RectF rectF = this.f6611c;
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
        Rect rect2 = this.f6612d;
        rect2.set(rect);
        if (this.f6614f) {
            rect2.inset((int) Math.ceil(c.a(this.f6613e, this.f6609a, this.f6615g)), (int) Math.ceil(c.b(this.f6613e, this.f6609a, this.f6615g)));
            rectF.set(rect2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z;
        Paint paint = this.f6610b;
        if (this.f6617i == null || paint.getColorFilter() != null) {
            z = false;
        } else {
            paint.setColorFilter(this.f6617i);
            z = true;
        }
        RectF rectF = this.f6611c;
        float f9 = this.f6609a;
        canvas.drawRoundRect(rectF, f9, f9, paint);
        if (z) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.f6612d, this.f6609a);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f6618j;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f6616h) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        b(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f6616h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f6610b;
        boolean z = colorForState != paint.getColor();
        if (z) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f6618j;
        if (colorStateList2 == null || (mode = this.f6619k) == null) {
            return z;
        }
        this.f6617i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
        this.f6610b.setAlpha(i9);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f6610b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f6618j = colorStateList;
        this.f6617i = a(colorStateList, this.f6619k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f6619k = mode;
        this.f6617i = a(this.f6618j, mode);
        invalidateSelf();
    }
}
